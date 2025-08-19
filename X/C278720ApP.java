package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseFeedMonitor;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.0ApP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278720ApP {
    public final C278750ApS LIZ;
    public Context LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final C279370AqS LJ = new C279370AqS(BaseFeedMonitor.Scene.SERVICE_SCENE_ROOM_DRAW_SCHEMA);

    public C278720ApP() {
        if (C278750ApS.LIZLLL == null) {
            synchronized (C278750ApS.class) {
                if (C278750ApS.LIZLLL == null) {
                    C278750ApS.LIZLLL = new C278750ApS();
                }
            }
        }
        this.LIZ = C278750ApS.LIZLLL;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static void LIZJ(Map map) {
        InterfaceC912590ZkM featureManager;
        if (ServiceManager.getService(IFeatureService.class) != null && (featureManager = ((IFeatureService) ServiceManager.getService(IFeatureService.class)).getFeatureManager()) != null) {
            LongSparseArray longSparseArray = (LongSparseArray) featureManager.getFeature("live_room_type", new LongSparseArray());
            LongSparseArray longSparseArray2 = (LongSparseArray) featureManager.getFeature("room_tag_array_level1", new LongSparseArray());
            LongSparseArray longSparseArray3 = (LongSparseArray) featureManager.getFeature("room_tag_array_level2", new LongSparseArray());
            LongSparseArray longSparseArray4 = (LongSparseArray) featureManager.getFeature("room_tag_array_level3", new LongSparseArray());
            for (Map.Entry entry : map.entrySet()) {
                ArrayList arrayList = new ArrayList();
                if (((C361801Lx) entry.getValue()).LIZ() != null) {
                    for (C01M0 c01m0 : ((C361801Lx) entry.getValue()).LIZ()) {
                        arrayList.add(Long.valueOf(c01m0.LIZJ()));
                        String strValueOf = String.valueOf(c01m0.LIZ());
                        strValueOf.getClass();
                        switch (strValueOf.hashCode()) {
                            case 49:
                                if (strValueOf.equals(ProfileManager.VERSION)) {
                                    longSparseArray2.put(((Long) entry.getKey()).longValue(), Long.valueOf(c01m0.LIZJ()));
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                if (strValueOf.equals("2")) {
                                    longSparseArray3.put(((Long) entry.getKey()).longValue(), Long.valueOf(c01m0.LIZJ()));
                                    break;
                                } else {
                                    break;
                                }
                            case 51:
                                if (strValueOf.equals("3")) {
                                    longSparseArray4.put(((Long) entry.getKey()).longValue(), Long.valueOf(c01m0.LIZJ()));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                }
                longSparseArray.put(((Long) entry.getKey()).longValue(), TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList));
            }
            FeatureType featureType = FeatureType.MONITOR;
            featureManager.LJIILL("live_room_type", longSparseArray, featureType);
            featureManager.LJIILL("room_tag_array_level1", longSparseArray2, featureType);
            featureManager.LJIILL("room_tag_array_level2", longSparseArray3, featureType);
            featureManager.LJIILL("room_tag_array_level3", longSparseArray4, featureType);
        }
    }

    public static void LIZIZ(long j, long j2) {
        if (C278730ApQ.LIZ.getValue().intValue() == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("live.intent.extra.LOADING_SHOW", j);
            bundle.putLong("live.intent.extra.ROOM_ID", j2);
            ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ().startLive(C1606010rmm.LIZIZ.appContext().context(), j2, bundle);
        }
    }

    public static Bundle LIZ(FeedItem feedItem, FeedExtra feedExtra) {
        C0B2E c0b2e;
        String str = null;
        if (feedItem == null || (c0b2e = feedItem.item) == null || !(c0b2e instanceof Room)) {
            return null;
        }
        Bundle bundleLIZJ = ArgumentsBuilder.LIZJ((Room) c0b2e);
        if (feedExtra != null) {
            try {
                bundleLIZJ.putString("live.intent.extra.LOG_PB", String.valueOf(feedExtra.LIZ()));
                bundleLIZJ.putString("log_pb", String.valueOf(feedExtra.LIZ()));
                if (TextUtils.isEmpty(feedExtra.i) && !TextUtils.isEmpty(String.valueOf(feedExtra.LIZ()))) {
                    feedExtra.i = JSONObjectProtectorUtils.getString(FastJSONObject.LIZIZ(feedExtra.LIZ()), "impr_id");
                }
                bundleLIZJ.putString("live.intent.extra.REQUEST_ID", feedExtra.i);
                bundleLIZJ.putString("request_id", feedExtra.i);
                if (feedItem.isRecommendCard) {
                    str = "pop_card";
                }
                bundleLIZJ.putString("enter_from_merge_recommend", str);
                if (!TextUtils.isEmpty(feedItem.liveReason)) {
                    bundleLIZJ.putString("live_reason", feedItem.liveReason);
                }
                bundleLIZJ.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", feedItem.isPseudoLiving);
                return bundleLIZJ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ent8.new51", "rotbun", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("NewFeedStyleEntranceUtils", e);
            }
        }
        return bundleLIZJ;
    }
}
