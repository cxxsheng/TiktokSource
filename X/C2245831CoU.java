package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushInLiveExperiment;
import com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.utils.ProcessUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CoU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245831CoU {
    public static boolean LIZLLL() {
        String str;
        AbstractC2246591Cpi abstractC2246591CpiLIZJ = NotificationManager.LIZJ();
        if (abstractC2246591CpiLIZJ != null) {
            str = abstractC2246591CpiLIZJ.a;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, "shake_a_shake") && NotificationManager.LIZLLL(true)) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        IIMXRtcProxy xrtcProxy;
        IIMMainProxy proxy;
        IIMXRtcProxy xrtcProxy2;
        IIMMainProxy proxy2 = C1754270vdu.LIZ().getProxy();
        if (proxy2 != null && (xrtcProxy = proxy2.getXrtcProxy()) != null && xrtcProxy.LJIIJJI() && (proxy = C1754270vdu.LIZ().getProxy()) != null && (xrtcProxy2 = proxy.getXrtcProxy()) != null && !xrtcProxy2.LIZ()) {
            return true;
        }
        return false;
    }

    public static CheckResult LIZ() {
        boolean z;
        ProcessUtil processUtil = ProcessUtil.INSTANCE;
        if (!processUtil.isMainProcess()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("push notice in invalid process, process name ");
            sb.append(processUtil.getCurrentProcessName());
            IMLog.i("InnerNoticePushManager", StringBuilderCache.release(sb));
            return new CheckResult(false, "main_process");
        }
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            return new CheckResult(false, "error");
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (C2246801Cq3.LJI()) {
            return new CheckResult(false, "anti_addiction");
        }
        if (((Number) ImPushInLiveExperiment.LIZ.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (C2246801Cq3.LJIJ(activityLJ, z)) {
            return new CheckResult(false, "live_playing");
        }
        if (C2246801Cq3.LJII()) {
            return new CheckResult(false, "change_picture");
        }
        if (C2246801Cq3.LJIILLIIL()) {
            return new CheckResult(false, "red_pack");
        }
        if (!C1865790yXm.LIZ.LIZ(false)) {
            return new CheckResult(false, "publish_notice_proxy");
        }
        if (C1865790yXm.LJIIL()) {
            return new CheckResult(false, "publish_page");
        }
        if (LIZJ()) {
            return new CheckResult(false, "chat_calling");
        }
        Activity activityLJ2 = C1740710vI2.LJ();
        if (activityLJ2 != null && com.ss.android.ugc.aweme.im.NotificationManager.LIZ().isInRedPacket(activityLJ2)) {
            return new CheckResult(false, "red_pack");
        }
        if (LIZLLL()) {
            return new CheckResult(false, "shake_a_shake");
        }
        return new CheckResult(true, "");
    }

    public static boolean LIZIZ(NoticePushMessage message) {
        boolean z;
        InterfaceC1866240yYV publishNoticeProxy;
        Intrinsics.checkNotNullParameter(message, "message");
        ProcessUtil processUtil = ProcessUtil.INSTANCE;
        if (!processUtil.isMainProcess()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("push notice in invalid process, process name ");
            sb.append(processUtil.getCurrentProcessName());
            IMLog.i("IMNotificationManager", StringBuilderCache.release(sb));
            return false;
        }
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            return false;
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (((Number) ImPushInLiveExperiment.LIZ.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (C2246801Cq3.LJIJ(activityLJ, z) || C2246801Cq3.LJII() || C2246801Cq3.LJIILLIIL() || C2246801Cq3.LJI() || LIZLLL()) {
            return false;
        }
        if (!Intrinsics.areEqual(message.getInAppPushType(), "6") && !Intrinsics.areEqual(message.getInAppPushType(), GeckoXAdapter.DEFAULT_BUCKET_ID)) {
            if (TextUtils.equals(activityLJ.getLocalClassName(), "socialnotice.view.activity.NotificationDetailActivity") || !C1865790yXm.LIZ.LIZ(false) || TextUtils.equals(activityLJ.getLocalClassName(), "socialnotice.fans.FansDetailActivity")) {
                return false;
            }
        } else {
            IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
            if (proxy != null && (publishNoticeProxy = proxy.getPublishNoticeProxy()) != null && !((C2245961Coh) publishNoticeProxy).LIZIZ()) {
                return false;
            }
        }
        if (C1865790yXm.LJIIL() || LIZJ()) {
            return false;
        }
        Activity activityLJ2 = C1740710vI2.LJ();
        if (activityLJ2 != null && com.ss.android.ugc.aweme.im.NotificationManager.LIZ().isInRedPacket(activityLJ2)) {
            return false;
        }
        return true;
    }

    public static boolean LJ(NoticePushMessage message) {
        InterfaceC1866240yYV publishNoticeProxy;
        Intrinsics.checkNotNullParameter(message, "message");
        ProcessUtil processUtil = ProcessUtil.INSTANCE;
        if (!processUtil.isMainProcess()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("push notice in invalid process, process name ");
            sb.append(processUtil.getCurrentProcessName());
            IMLog.i("InnerNoticePushManager", StringBuilderCache.release(sb));
            return false;
        }
        if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getExperimentService().LJJJ() == null || !com.ss.android.ugc.aweme.im.NotificationManager.LIZ().LIZLLL() || !IMProxy.get().getExperimentService().LJJJJZ()) {
            return false;
        }
        if (!Intrinsics.areEqual(message.getInAppPushType(), "6") && !Intrinsics.areEqual(message.getInAppPushType(), GeckoXAdapter.DEFAULT_BUCKET_ID)) {
            if (!C1865790yXm.LIZ.LIZ(false)) {
                return false;
            }
        } else {
            IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
            if (proxy != null && (publishNoticeProxy = proxy.getPublishNoticeProxy()) != null && !((C2245961Coh) publishNoticeProxy).LIZIZ()) {
                return false;
            }
        }
        if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).isImReduction()) {
            return false;
        }
        return true;
    }
}
