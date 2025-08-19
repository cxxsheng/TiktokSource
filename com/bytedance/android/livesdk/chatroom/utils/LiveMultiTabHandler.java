package com.bytedance.android.livesdk.chatroom.utils;

import X.C04OJ;
import X.C2359291HGy;
import X.C2388441IVb;
import X.C273850AhY;
import X.C274780Aj3;
import X.C914380ZnF;
import X.C920270Zwk;
import X.InterfaceC1162204Zt;
import X.InterfaceC1619006Fl;
import X.InterfaceC2278981E2b;
import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.backroom.LiveBackRoomStackManager;
import com.bytedance.android.livesdk.floatview.NewVideoInnerFloatManager;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.live.StackContext;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.model.LiveMoreEntranceFloatWindowModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.experiment.LiveInnerFeedMoreLeftEntranceExperiment;
import com.ss.android.ugc.aweme.live.experiment.LiveInnerFeedMoreLeftEntranceExperimentEnhanced;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveMultiTabHandler implements InterfaceC2278981E2b {
    public static final LiveMultiTabHandler LIZ = new LiveMultiTabHandler();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(131));

    @JvmStatic
    public static final boolean LJIIIZ() {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && iHostBusiness.getLiveMultiTabDepend() != null) {
            return LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LJII();
        }
        return false;
    }

    public static boolean LJIIJ() {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && iHostBusiness.getLiveMultiTabDepend() != null) {
            return LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LIZJ();
        }
        return false;
    }

    public static String LJIIJJI() {
        Map<String, String> map;
        String str;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter == null || (map = filter.getMap()) == null || (str = map.get("enter_from_merge")) == null) {
            return "";
        }
        return str;
    }

    public static boolean LJIILIIL() {
        String value;
        FloatWindowBusinessLine businessLine;
        C2388441IVb c2388441IVb = NewVideoInnerFloatManager.LJIILJJIL;
        InnerContextEntity.InnerFloatExtra innerFloatExtra = C04OJ.LIZ().LJIIIIZZ;
        if (innerFloatExtra != null && (businessLine = innerFloatExtra.getBusinessLine()) != null) {
            value = businessLine.getValue();
        } else {
            value = null;
        }
        return Intrinsics.areEqual(value, "MoreAnchor");
    }

    @Override // X.InterfaceC2278981E2b
    public final int LIZ() {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && iHostBusiness.getLiveMultiTabDepend() != null) {
            return LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LJIIIIZZ();
        }
        return 1;
    }

    @Override // X.InterfaceC2278981E2b
    public final boolean LIZLLL() {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && iHostBusiness.getLiveMultiTabDepend() != null) {
            return LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LJFF();
        }
        return false;
    }

    @Override // X.InterfaceC2278981E2b
    public final boolean LJ() {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && iHostBusiness.getLiveMultiTabDepend() != null) {
            return LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LJIIIIZZ();
        }
        return false;
    }

    @Override // X.InterfaceC2278981E2b
    public final long LJFF() {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && iHostBusiness.getLiveMultiTabDepend() != null) {
            return LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LJII();
        }
        return -1L;
    }

    @Override // X.InterfaceC2278981E2b
    public final long LJI() {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && iHostBusiness.getLiveMultiTabDepend() != null) {
            return LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LIZJ();
        }
        return -1L;
    }

    @Override // X.InterfaceC2278981E2b
    public final String LJII() {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && iHostBusiness.getLiveMultiTabDepend() != null) {
            return LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LJIIIZ();
        }
        return null;
    }

    @Override // X.InterfaceC2278981E2b
    public final boolean LJIIIIZZ() {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && iHostBusiness.getLiveMultiTabDepend() != null) {
            return LiveInnerFeedMoreLeftEntranceExperimentEnhanced.LIZ().LJIIIZ();
        }
        return false;
    }

    public static boolean LJIIL(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (!Intrinsics.areEqual(activity.getClass().getCanonicalName(), "com.ss.android.ugc.aweme.live.LivePlayActivity") && !Intrinsics.areEqual(activity.getClass().getCanonicalName(), "com.ss.android.ugc.aweme.live.LivePlayActivityV2")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LJIILLIIL(Bundle bundle) {
        LiveMoreEntranceFloatWindowModel liveMoreEntranceFloatWindowModel;
        Bundle enterLiveExtra;
        if (((Boolean) LIZIZ.getValue()).booleanValue() && (liveMoreEntranceFloatWindowModel = C914380ZnF.LIZ) != null && liveMoreEntranceFloatWindowModel.LJ == null) {
            long[] longArray = null;
            if (1 != 0) {
                if (bundle != null && (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle)) != null) {
                    longArray = enterLiveExtra.getLongArray("live.intent.extra.ENTER_ROOM_IDS");
                }
                liveMoreEntranceFloatWindowModel.LJ = longArray;
            }
        }
    }

    @Override // X.InterfaceC2278981E2b
    public final boolean LIZIZ(RoomContext roomContext) {
        InterfaceC1619006Fl liveMultiTabDepend;
        boolean z;
        InterfaceC1162204Zt<Room> room;
        Room value;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        Long lValueOf = null;
        if (iHostBusiness != null) {
            liveMultiTabDepend = iHostBusiness.getLiveMultiTabDepend();
        } else {
            liveMultiTabDepend = null;
        }
        boolean z2 = false;
        if (liveMultiTabDepend != null) {
            if (roomContext != null && (roomContext.LLFZ() || roomContext.isMediaRoom())) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canShowLeftMoreEntrance interceptRoomType ");
                if (roomContext != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
                    lValueOf = Long.valueOf(value.getId());
                }
                sb.append(lValueOf);
                ALogger.i("LiveMultiTabHandler", StringBuilderCache.release(sb));
                return false;
            }
            boolean zLIZ = LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LIZ();
            boolean zLJLIL = LiveOuterService.LLLLLLIL().LJLIL();
            if (zLIZ && zLJLIL) {
                z2 = true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canShowLeftMoreEntrance serverSwitch:");
            sb2.append(zLIZ);
            sb2.append(", hasTab:");
            sb2.append(zLJLIL);
            ALogger.i("LiveMultiTabHandler", StringBuilderCache.release(sb2));
        }
        return z2;
    }

    @JvmStatic
    public static final void LJIIZILJ(C273850AhY c273850AhY, Bundle bundle) {
        LiveMoreEntranceFloatWindowModel liveMoreEntranceFloatWindowModel;
        if (c273850AhY != null) {
            boolean z = c273850AhY.LIZIZ;
            long[] longArray = null;
            if (z && (liveMoreEntranceFloatWindowModel = C914380ZnF.LIZ) != null && liveMoreEntranceFloatWindowModel.LJ == null) {
                if (bundle != null) {
                    longArray = bundle.getLongArray("live.intent.extra.ENTER_ROOM_IDS");
                }
                liveMoreEntranceFloatWindowModel.LJ = longArray;
            }
        }
    }

    public static void LJIILJJIL(Activity activity, Bundle nextBundle) {
        C920270Zwk c920270Zwk;
        Intrinsics.checkNotNullParameter(nextBundle, "nextBundle");
        if (LJIIJ()) {
            if (LJIIL(activity) && (c920270Zwk = C914380ZnF.LIZIZ) != null && c920270Zwk.LIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryPushBackRoomInfo activity:");
                sb.append(activity);
                ALogger.i("LiveMultiTabHandler", StringBuilderCache.release(sb));
                LiveBackRoomStackManager.LIZLLL(activity).LIZJ(c920270Zwk.LIZ, nextBundle, c920270Zwk.LIZIZ);
            }
            C914380ZnF.LIZIZ = null;
        }
    }

    public static void LJIILL(Bundle bundle, StackContext context, Activity activity) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJIIJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveBackRoomInfo activity:");
            sb.append(activity);
            ALogger.i("LiveMultiTabHandler", StringBuilderCache.release(sb));
            if (LJIIL(activity)) {
                SystemClock.elapsedRealtime();
                C914380ZnF.LIZIZ = new C920270Zwk(bundle, context);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0208  */
    @Override // X.InterfaceC2278981E2b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.ies.sdk.widgets.DataCenter r23, android.app.Activity r24, com.bytedance.android.livesdkapi.depend.model.live.Room r25, X.C950490ajU r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 771
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.utils.LiveMultiTabHandler.LIZJ(com.bytedance.ies.sdk.widgets.DataCenter, android.app.Activity, com.bytedance.android.livesdkapi.depend.model.live.Room, X.0ajU, boolean):void");
    }
}
