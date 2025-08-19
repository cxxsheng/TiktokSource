package X;

import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.bean.LiveRoomAvoidItem;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0epW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107990epW {
    public static volatile boolean LIZ;
    public static volatile String LIZIZ;
    public static final BehaviorSubject<HashSet<String>> LIZJ;
    public static final TransmitHandler LIZLLL;

    public static void LIZIZ() {
        if (LIZ) {
            return;
        }
        LIZ = true;
        Task.callInBackground(new Callable() { // from class: X.0epY
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (C1107990epW.LIZIZ == null) {
                    boolean z = C1107990epW.LIZ;
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("avoid_live_room_list", 1);
                    Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync, "getRepoSync(...)");
                    C1107990epW.LIZIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getString("key_live_room_list", "");
                    C1107990epW.LIZ();
                }
                return Unit.INSTANCE;
            }
        });
    }

    static {
        BehaviorSubject<HashSet<String>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        LIZJ = behaviorSubjectCreate;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveRoomAvoidService_<clinit>_mainHandler");
        LIZLLL = transmitHandler;
    }

    public static void LIZ() {
        long jCurrentTimeMillis;
        long endTime;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeAvoidHashSet: ");
        sb.append(LIZIZ);
        campaignLogger.i("LiveRoomAvoidService", StringBuilderCache.release(sb));
        try {
            List<LiveRoomAvoidItem> list = null;
            QmiHandler.removeCallbacksAndMessages2(LIZLLL, null);
            String jsonStr = LIZIZ;
            try {
                Intrinsics.checkNotNull(jsonStr);
                Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
                Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), jsonStr, new TypeToken<List<? extends LiveRoomAvoidItem>>() { // from class: X.01Rc
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                list = (List) objFromJson;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ta.se.LiveRoomAvoidService", "changeAvoidHashSet", "java/lang/Throwable", ProfileManager.VERSION);
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fromJsonToList: error:");
                sb2.append(th);
                campaignLogger2.e("LiveRoomAvoidService", StringBuilderCache.release(sb2));
            }
            HashSet<String> hashSet = new HashSet<>();
            long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
            if (serverTime <= 0) {
                jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            } else {
                jCurrentTimeMillis = serverTime;
            }
            if (list != null) {
                endTime = Long.MAX_VALUE;
                for (LiveRoomAvoidItem liveRoomAvoidItem : list) {
                    if (liveRoomAvoidItem.getStartTime() <= jCurrentTimeMillis && liveRoomAvoidItem.getEndTime() > jCurrentTimeMillis) {
                        String itemKey = liveRoomAvoidItem.getItemKey();
                        if (itemKey == null) {
                            itemKey = "";
                        }
                        if (!TextUtils.isEmpty(itemKey)) {
                            hashSet.add(itemKey);
                        }
                    }
                    if (liveRoomAvoidItem.getStartTime() > jCurrentTimeMillis && liveRoomAvoidItem.getStartTime() < endTime) {
                        endTime = liveRoomAvoidItem.getStartTime();
                    }
                    if (liveRoomAvoidItem.getEndTime() > jCurrentTimeMillis && liveRoomAvoidItem.getEndTime() < endTime) {
                        endTime = liveRoomAvoidItem.getEndTime();
                    }
                }
            } else {
                endTime = Long.MAX_VALUE;
            }
            LIZJ.onNext(hashSet);
            CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("changeAvoidHashSet: size");
            sb3.append(hashSet.size());
            sb3.append(" serviceTime:");
            sb3.append(serverTime);
            sb3.append(" judgeTime:");
            sb3.append(jCurrentTimeMillis);
            sb3.append(" minRefreshTime:");
            sb3.append(endTime);
            campaignLogger3.i("LiveRoomAvoidService", StringBuilderCache.release(sb3));
            if (endTime != Long.MAX_VALUE && endTime > jCurrentTimeMillis) {
                LIZLLL.postDelayed(new Runnable() { // from class: X.0epa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task.callInBackground(new Callable() { // from class: X.0epZ
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                C1107990epW.LIZ();
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }, (endTime - jCurrentTimeMillis) * 1000);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.cam.coi.ta.se.LiveRoomAvoidService", "changeAvoidHashSet", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("changeAvoidHashSet: error:");
            sb4.append(th2);
            campaignLogger4.i("LiveRoomAvoidService", StringBuilderCache.release(sb4));
        }
    }

    public static boolean LIZJ(String roomKey) {
        HashSet<String> value;
        Intrinsics.checkNotNullParameter(roomKey, "roomKey");
        LIZIZ();
        if (TextUtils.isEmpty(roomKey) || (value = LIZJ.getValue()) == null) {
            return false;
        }
        return value.contains(roomKey);
    }

    public static void LIZLLL(String str) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAvoidLiveRoomInfo: ");
        sb.append(str);
        campaignLogger.i("LiveRoomAvoidService", StringBuilderCache.release(sb));
        if (str == null) {
            return;
        }
        LIZIZ();
        if (Intrinsics.areEqual(str, LIZIZ)) {
            return;
        }
        LIZIZ = str;
        Task.callInBackground(new Callable() { // from class: X.0epX
            @Override // java.util.concurrent.Callable
            public final Object call() {
                boolean z = C1107990epW.LIZ;
                String str2 = C1107990epW.LIZIZ;
                try {
                    if (TextUtils.isEmpty(str2)) {
                        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("avoid_live_room_list", 1);
                        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync, "getRepoSync(...)");
                        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.erase("key_live_room_list");
                    } else {
                        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("avoid_live_room_list", 1);
                        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync2, "getRepoSync(...)");
                        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync2.storeString("key_live_room_list", str2);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ta.se.LiveRoomAvoidService", "changeNewInfoToRepo", "java/lang/Throwable", ProfileManager.VERSION);
                }
                C1107990epW.LIZ();
                return Unit.INSTANCE;
            }
        });
    }
}
