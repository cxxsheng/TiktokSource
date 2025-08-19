package X;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aaH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944780aaH {
    public static final HashMap<String, String> LIZ = new HashMap<>();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean();
    public static final boolean LIZJ = C912920Zkt.LJIIIIZZ.LIZ().booleanValue();
    public static TransmitHandler LIZLLL;

    public static void LIZ() {
        User curUser;
        String uid;
        try {
            if (!LIZJ) {
                return;
            }
            ApmAgent.addPerfTag("live_stream_scene", "start_page");
            if (!LIZIZ.getAndSet(true)) {
                Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0aaI
                    @Override // com.bytedance.crash.ICrashCallback
                    public final void onCrash(CrashType crashType, String str, Thread thread) {
                        Intrinsics.checkNotNullParameter(crashType, "<unused var>");
                        try {
                            HashMap<String, String> map = C944780aaH.LIZ;
                            if (!map.isEmpty()) {
                                Npth.addTags(map);
                                map.clear();
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.StreamerAPMMonitor$registerCrashCallback$1", "ocra", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }, CrashType.ALL);
            }
            HashMap<String, String> map = LIZ;
            map.clear();
            map.put("live_in_start_page", ProfileManager.VERSION);
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null && (uid = curUser.getUid()) != null) {
                map.put("live_anchor_id", uid);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.str24", "enstpag", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ() {
        try {
            ApmAgent.removePerfTag("live_stream_scene", "start_page");
            HashMap<String, String> map = LIZ;
            if (map.isEmpty()) {
                return;
            }
            if (Npth.hasCrash()) {
                TransmitHandler transmitHandler = LIZLLL;
                if (transmitHandler != null && QmiHandler.hasMessages2(transmitHandler, 1)) {
                    return;
                }
                if (LIZLLL == null) {
                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0aaJ
                        @Override // android.os.Handler.Callback
                        public final boolean handleMessage(Message it) {
                            try {
                                StackCarrier.replay(it);
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (it.what == 1) {
                                    C944780aaH.LIZ.clear();
                                }
                                return true;
                            } finally {
                                StackCarrier.restore();
                            }
                        }
                    });
                    QmiHandler.setName2(transmitHandler2, "StreamerAPMMonitor_leaveStartPage_handler");
                    LIZLLL = transmitHandler2;
                }
                TransmitHandler transmitHandler3 = LIZLLL;
                if (transmitHandler3 != null) {
                    transmitHandler3.sendEmptyMessageDelayed(1, 1000L);
                    return;
                }
                return;
            }
            map.clear();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.str24", "lea1stpag", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZJ(boolean z) {
        String str;
        String str2;
        if (LIZJ) {
            HashMap<String, String> map = LIZ;
            map.put("live_in_start_page", "0");
            map.put("is_live_streaming", ProfileManager.VERSION);
            if (z) {
                str = "game";
            } else {
                str = "^game";
            }
            map.put("live_room_type", str);
            if (z) {
                str2 = "streaming_game";
            } else {
                str2 = "streaming";
            }
            ApmAgent.addPerfTag("live_stream_scene", str2);
        }
    }
}
