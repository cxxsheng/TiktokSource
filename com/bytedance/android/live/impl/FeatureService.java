package com.bytedance.android.live.impl;

import X.C08EE;
import X.C1486130ofQ;
import X.C1606010rmm;
import X.C912770Zke;
import X.C912800Zkh;
import X.C917880Zst;
import X.C917900Zsv;
import X.C917940Zsz;
import X.C917950Zt0;
import X.C917960Zt1;
import X.InterfaceC911040Zhr;
import X.InterfaceC912590ZkM;
import android.os.Bundle;
import android.util.LongSparseArray;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.commonui.LIVE_FEATURE_CONFIG;
import com.bytedance.android.live.commonui.LIVE_POST_CLIENT_SEQUENCE_CONFIG;
import com.bytedance.android.live.commonui.LIVE_SHUFFLE_SEQUENCE_REPORT_CONFIG;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.feature.api.IFeedFeatureManager;
import com.bytedance.android.live.feature.config.LiveFeatureConfig;
import com.bytedance.android.live.impl.applogListener.FeatureApplogListener;
import com.bytedance.android.live.impl.logInterceptor.ShuffleSequenceInterceptor;
import com.bytedance.android.live.impl.logfilter.DeviceFeatureFilter;
import com.bytedance.android.live.impl.logfilter.RealtimeSequenceFilter;
import com.bytedance.android.live.impl.logfilter.SkipSequenceHelper;
import com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.live.impl.service.FeedFeatureManager;
import com.bytedance.android.live.impl.service.LivePortraitCenterService;
import com.bytedance.android.live.impl.service.RoomService;
import com.bytedance.android.live.impl.utils.LimitSizeQueue;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.strategy.AdStrategyFeatures;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomStats;
import com.bytedance.android.livesdkapi.model.LiveUnifyBoxConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS135S0110000_22;
import kotlin.jvm.internal.ALambdaS55S0010000_4;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class FeatureService implements IFeatureService {
    public Object byteLinkListener;
    public Object featureImListener;
    public volatile boolean serviceInited;
    public final LiveFeatureConfig liveFeatureConfig = LIVE_FEATURE_CONFIG.INSTANCE.getValue();
    public final Lazy unifyBoxConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(325));
    public final long startTime = System.currentTimeMillis();

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public boolean featureServiceHaveInit() {
        return this.serviceInited;
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public InterfaceC912590ZkM getFeatureManager() {
        return FeatureManager.LIZ;
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public IFeedFeatureManager getFeedFeatureManager() {
        return FeedFeatureManager.LIZ;
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public String getSkipSequenceJson() {
        return SkipSequenceHelper.LIZIZ();
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public WeakReference<IRoom> getWeakRoom() {
        WeakReference<IRoom> weakReference = RoomService.LIZ;
        return RoomService.LIZ;
    }

    private final LiveUnifyBoxConfig getUnifyBoxConfig() {
        return (LiveUnifyBoxConfig) this.unifyBoxConfig$delegate.getValue();
    }

    private final void addFeatureInterceptor() {
        IHostAction iHostActionAction;
        if (LIVE_FEATURE_CONFIG.INSTANCE.getValue().getFeatureInterceptorEnable()) {
            Integer num = C917960Zt1.LIZ;
            C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
            if (c1486130ofQ != null && (iHostActionAction = c1486130ofQ.action()) != null) {
                iHostActionAction.addLiveFeatureInterceptor(C917960Zt1.LJII);
            }
        }
    }

    private final void addFeatureLogLogicFeatureProvider() {
        C1486130ofQ c1486130ofQ;
        IHostAction iHostActionAction;
        if (LIVE_FEATURE_CONFIG.INSTANCE.getValue().getFeatureLogLogicFeatureProviderEnable() && (c1486130ofQ = C1606010rmm.LIZIZ) != null && (iHostActionAction = c1486130ofQ.action()) != null) {
            iHostActionAction.addLogLogicFeatureProviders(C917940Zsz.LIZ);
        }
    }

    private final void setupLivePortraitCenterService() {
        LIVE_FEATURE_CONFIG live_feature_config = LIVE_FEATURE_CONFIG.INSTANCE;
        if (live_feature_config.getValue().getPortraitCenterEnable() && live_feature_config.getValue().getPortraitCenterSetupEnable()) {
            LivePortraitCenterService.LIZIZ();
        }
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public InterfaceC911040Zhr getLivePortraitCenterService() {
        if (LIVE_FEATURE_CONFIG.INSTANCE.getValue().getPortraitCenterEnable()) {
            return LivePortraitCenterService.LIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public void onLiveRoomFragmentDestroy() {
        boolean z;
        C917950Zt0.LIZ--;
        FeatureManager featureManager = FeatureManager.LIZ;
        if (C917950Zt0.LIZ > 0) {
            z = true;
        } else {
            z = false;
        }
        featureManager.LJIILL("is_in_inner_live", Boolean.valueOf(z), FeatureType.MONITOR);
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public void onPreviewVHNotShow() {
        if (C917900Zsv.LIZ.getValue().LIZ()) {
            C917880Zst.b.getClass();
            C917880Zst.g = null;
        }
    }

    public FeatureService() {
        if (!ServiceManager.LJFF(IFeatureService.class)) {
            ServiceManager.registerService(IFeatureService.class, this);
        }
    }

    private final void addApplogListener() {
        C1486130ofQ c1486130ofQ;
        IHostAction iHostActionAction;
        LIVE_FEATURE_CONFIG live_feature_config = LIVE_FEATURE_CONFIG.INSTANCE;
        if (live_feature_config.getValue().getFeatureApplogListenerEnable()) {
            FeatureApplogListener featureApplogListener = FeatureApplogListener.a;
            if (live_feature_config.getValue().getFeatureApplogListenerEnable() && (c1486130ofQ = C1606010rmm.LIZIZ) != null && (iHostActionAction = c1486130ofQ.action()) != null) {
                iHostActionAction.addAppLogLiveListener(featureApplogListener, (Set) FeatureApplogListener.b.getValue());
            }
        }
    }

    private final void addFilter() {
        C912800Zkh.LIZ(C912770Zke.b);
        C912800Zkh.LIZ(UserFeatureInRoomFilter.b);
        C912800Zkh.LIZ(DeviceFeatureFilter.b);
        if (LIVE_POST_CLIENT_SEQUENCE_CONFIG.INSTANCE.getValue().isEnable()) {
            C912800Zkh.LIZ(RealtimeSequenceFilter.a);
        }
        if (C917900Zsv.LIZ.getValue().LIZ()) {
            C912800Zkh.LIZ(C917880Zst.b);
        }
    }

    public final void realInit() {
        FeatureManager featureManager = FeatureManager.LIZ;
        featureManager.getClass();
        FeatureManager.LJIJI();
        addFilter();
        addApplogListener();
        addFeatureLogLogicFeatureProvider();
        addFeatureInterceptor();
        setupLivePortraitCenterService();
        addShuffleSequenceInterceptor();
        featureManager.LJIILL("feature_service_init_duration", Long.valueOf(System.currentTimeMillis() - this.startTime), FeatureType.STATIC);
        boolean z = C08EE.LIZ;
        C08EE.LIZLLL("LFM-FeatureService", new ALambdaS853S0100000_22(this, 280));
    }

    private final void addShuffleSequenceInterceptor() {
        Integer value;
        Integer value2;
        IHostAction iHostActionAction;
        C1486130ofQ c1486130ofQ;
        IHostAction iHostActionAction2;
        if (LIVE_SHUFFLE_SEQUENCE_REPORT_CONFIG.INSTANCE.getValue().intValue() > 0) {
            ShuffleSequenceInterceptor shuffleSequenceInterceptor = ShuffleSequenceInterceptor.LIZ;
            shuffleSequenceInterceptor.getClass();
            Iterator<String> it = ShuffleSequenceInterceptor.LJI.iterator();
            while (it.hasNext()) {
                ShuffleSequenceInterceptor.LJIIIZ.add(it.next());
            }
            LIVE_SHUFFLE_SEQUENCE_REPORT_CONFIG live_shuffle_sequence_report_config = LIVE_SHUFFLE_SEQUENCE_REPORT_CONFIG.INSTANCE;
            Integer value3 = live_shuffle_sequence_report_config.getValue();
            if (((value3 != null && value3.intValue() == 1) || ((value = live_shuffle_sequence_report_config.getValue()) != null && value.intValue() == 2)) && (c1486130ofQ = C1606010rmm.LIZIZ) != null && (iHostActionAction2 = c1486130ofQ.action()) != null) {
                iHostActionAction2.addShuffleSequenceProvider(shuffleSequenceInterceptor);
            }
            Integer value4 = live_shuffle_sequence_report_config.getValue();
            if ((value4 == null || value4.intValue() != 1) && ((value2 = live_shuffle_sequence_report_config.getValue()) == null || value2.intValue() != 3)) {
                return;
            }
            for (String str : ShuffleSequenceInterceptor.LJIIIZ) {
                C1486130ofQ c1486130ofQ2 = C1606010rmm.LIZIZ;
                if (c1486130ofQ2 != null && (iHostActionAction = c1486130ofQ2.action()) != null) {
                    iHostActionAction.addSequenceItemProvider(str, shuffleSequenceInterceptor);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public void unifyHandleRoom(IRoom iRoom) {
        RoomService.LIZLLL(iRoom);
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public void setByteLinkListener(Object listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.byteLinkListener = listener;
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public void setFeatureImListener(Object listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.featureImListener = listener;
    }

    public final void addSendLogFilter(Function0<? extends ILiveLogger> function0) {
        boolean zAddSendLogFilter = function0.invoke().addSendLogFilter("LFM-FeatureService", C912800Zkh.a);
        boolean z = C08EE.LIZ;
        C08EE.LIZ("LFM-FeatureService", new ALambdaS55S0010000_4(zAddSendLogFilter, 3));
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public void handleRoom(IRoom iRoom) {
        if (!getUnifyBoxConfig().getHandleRoomMove() || !LiveUnifyBoxConfig.Companion.getUnifyServiceInit()) {
            RoomService.LIZLLL(iRoom);
        }
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public void onLiveRoomFragmentCreate(Bundle bundle) {
        boolean z;
        C917950Zt0.LIZ++;
        FeatureManager featureManager = FeatureManager.LIZ;
        if (C917950Zt0.LIZ > 0) {
            z = true;
        } else {
            z = false;
        }
        featureManager.LJIILL("is_in_inner_live", Boolean.valueOf(z), FeatureType.MONITOR);
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public void onPreviewVHShow(IRoom iRoom) {
        if (C917900Zsv.LIZ.getValue().LIZ()) {
            C917880Zst.b.getClass();
            C917880Zst.g = iRoom;
        }
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public String getRealtimeSequenceJson(int i, JSONObject jSONObject) {
        return RealtimeSequenceFilter.a.LIZJ(i, jSONObject);
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public void onDetailModelStopRoom(Bundle bundle, long j) {
        C917880Zst.b.getClass();
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public void init(boolean z, Function0<? extends ILiveLogger> liveLoggerSupplier) {
        Intrinsics.checkNotNullParameter(liveLoggerSupplier, "liveLoggerSupplier");
        initService(z, liveLoggerSupplier);
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public void onDetailModelStartRoom(Bundle bundle, long j) {
        C917880Zst.b.getClass();
        C917880Zst.f = j;
        C917880Zst.g = null;
        C917880Zst.d.add(new LimitSizeQueue<>(C917880Zst.c.LIZLLL()));
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public void onLivePlayActivityDestroy(Bundle bundle, long j) {
        if (C917900Zsv.LIZ.getValue().LIZ()) {
            C917880Zst.b.getClass();
            C917880Zst.e.clear();
            FeatureManager.LIZ.removeFeature("live_selected_position");
        }
    }

    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public void onLivePlayActivityCreate(Bundle bundle, long j) {
        if (C917900Zsv.LIZ.getValue().LIZ()) {
            C917880Zst.b.getClass();
            C917880Zst.f = j;
            C917880Zst.g = null;
            C917880Zst.d.add(new LimitSizeQueue<>(C917880Zst.c.LIZLLL()));
        }
    }

    private final void initService(boolean z, final Function0<? extends ILiveLogger> function0) {
        if (this.serviceInited) {
            return;
        }
        this.serviceInited = true;
        if (z) {
            addSendLogFilter(function0);
            realInit();
        } else {
            int initType = this.liveFeatureConfig.getInitType();
            if (initType != 0) {
                if (initType != 1) {
                    if (initType != 2) {
                        if (initType == 3) {
                            TTExecutors.getSerialThreadPool().submit(new Runnable() { // from class: X.0Zsw
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.addSendLogFilter(function0);
                                    this.a.realInit();
                                }
                            });
                        }
                    } else {
                        addSendLogFilter(function0);
                        realInit();
                    }
                } else {
                    GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0Zsy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.addSendLogFilter(function0);
                        }
                    }, 1000L);
                    realInit();
                }
            } else {
                GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0Zsx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.addSendLogFilter(function0);
                    }
                });
                realInit();
            }
        }
        boolean z2 = C08EE.LIZ;
        C08EE.LIZLLL("LFM-FeatureService", new ALambdaS135S0110000_22(z, this, 8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, org.json.JSONObject] */
    @Override // com.bytedance.android.live.feature.api.IFeatureService
    public void saveUnreadRoomFeature(IRoom room, int i) throws JSONException {
        int totalUser;
        long followStatus;
        List listEmptyList;
        long followerCount;
        int gender;
        IFollowInfo followInfo;
        IFollowInfo followInfo2;
        IFollowInfo followInfo3;
        Intrinsics.checkNotNullParameter(room, "room");
        if (C917900Zsv.LIZ.getValue().LIZ()) {
            C917880Zst.b.getClass();
            try {
                LongSparseArray longSparseArray = (LongSparseArray) FeatureManager.LIZ.getFeature("live_room_type", new LongSparseArray());
                ConcurrentHashMap concurrentHashMap = C917880Zst.e;
                Long lValueOf = Long.valueOf(room.getRoomId());
                ?? jSONObject = new JSONObject();
                jSONObject.put("room_id", room.getId());
                jSONObject.put("room_user_count", room.getUserCount());
                IRoomStats stats = room.getStats();
                ?? r14 = 0;
                if (stats != null) {
                    totalUser = stats.getTotalUser();
                } else {
                    totalUser = 0;
                }
                jSONObject.put("room_total_user_count", totalUser);
                IBaseUser owner = room.getOwner();
                long followingCount = 0;
                if (owner != null && (followInfo3 = owner.getFollowInfo()) != null) {
                    followStatus = followInfo3.getFollowStatus();
                } else {
                    followStatus = 0;
                }
                jSONObject.put("follow_status", followStatus);
                String str = (String) longSparseArray.get(room.getRoomId());
                if (str == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                jSONObject.putOpt("room_tags", new JSONArray((Collection) listEmptyList));
                jSONObject.put("live_room_type", C917880Zst.LJIIIIZZ(room));
                String itemExplicitInfo = room.getItemExplicitInfo();
                String str2 = "";
                if (itemExplicitInfo == null) {
                    itemExplicitInfo = "";
                }
                jSONObject.put("live_recommend_info", itemExplicitInfo);
                jSONObject.put("room_position", i);
                jSONObject.put("live_mode", room.getStreamType().ordinal());
                IBaseUser owner2 = room.getOwner();
                if (owner2 != null && (followInfo2 = owner2.getFollowInfo()) != null) {
                    followerCount = followInfo2.getFollowerCount();
                } else {
                    followerCount = 0;
                }
                jSONObject.put("anchor_fans_count", followerCount);
                IBaseUser owner3 = room.getOwner();
                if (owner3 != null && (followInfo = owner3.getFollowInfo()) != null) {
                    followingCount = followInfo.getFollowingCount();
                }
                jSONObject.put("anchor_follow_count", followingCount);
                IBaseUser owner4 = room.getOwner();
                if (owner4 != null) {
                    gender = owner4.getGender();
                } else {
                    gender = 0;
                }
                jSONObject.put("anchor_gender", gender);
                String anchorId = room.getAnchorId();
                if (anchorId != null) {
                    str2 = anchorId;
                }
                jSONObject.put("anchor_id", str2);
                AdStrategyFeatures adStrategyFeatures = room.getAdStrategyFeatures();
                if (adStrategyFeatures != null) {
                    boolean zIsAd = adStrategyFeatures.isAd();
                    TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
                    r14 = zIsAd;
                }
                jSONObject.put("live_is_ad", r14);
                concurrentHashMap.put(lValueOf, jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.im.log13.LiveTabGuideFeatureFilter", "saveUnreadRoomFeature", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("LiveTabGuideFeatureFilter", String.valueOf(e));
            }
        }
    }
}
