package X;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.gamecp.download.exception.MonitorException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.util.SecurityUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.11Vx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19555011Vx implements C11UJ {
    public static final String LIZ = C19555011Vx.class.getSimpleName();

    @Override // X.C11UJ
    public final void LIZ() {
        LJ(true, true, "parseComplianceData empty LogExtra");
    }

    public static boolean LIZJ() {
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        if (c11pa == null || c11pa.getTTDownloaderAdSettings().optInt("enable_monitor", 1) != 1) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Throwable th) {
        if (!SecurityUtils.isDebug(C11XO.LIZ())) {
        } else {
            throw new MonitorException(th);
        }
    }

    public static void LIZLLL(final String str) {
        String str2;
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        final InterfaceC19564511Zo interfaceC19564511Zo = (InterfaceC19564511Zo) C19565611Zz.LIZIZ(InterfaceC19564511Zo.class);
        InterfaceC19555211Vz interfaceC19555211Vz = (InterfaceC19555211Vz) C19565611Zz.LIZIZ(InterfaceC19555211Vz.class);
        if (interfaceC19555211Vz != null && interfaceC19555211Vz.getAppUserInfo() != null) {
            str2 = interfaceC19555211Vz.getAppUserInfo().LIZJ;
        } else {
            str2 = "";
        }
        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        if (c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("enable_monitor_toast", 1) == 1 && "local_test".equals(str2)) {
            C19550011Tz.LJIIIIZZ().LIZ.post(new Runnable() { // from class: X.11Vo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC19564511Zo interfaceC19564511Zo2 = interfaceC19564511Zo;
                    if (interfaceC19564511Zo2 != null) {
                        interfaceC19564511Zo2.LIZ(6, C11XO.LIZ(), null, str, 0);
                    }
                }
            });
        }
    }

    public static void LJFF(String str) {
        String stackTraceString;
        if (!LIZJ()) {
            LIZIZ(new RuntimeException(str));
            LIZLLL(str);
            JSONObject jSONObject = new JSONObject();
            C11ZL.LJJIIJ(jSONObject, "msg", str);
            try {
                stackTraceString = Log.getStackTraceString(new Throwable());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.exc8.TTDownloaderMonitor", "printStackTrace", "java/lang/Exception", ProfileManager.VERSION);
                stackTraceString = null;
            }
            C11ZL.LJJIIJ(jSONObject, "stack", stackTraceString);
            C11W1 c11w1 = C11W1.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("检测到路径异常:");
            sb.append(jSONObject);
            c11w1.LIZLLL("monitorPathError", StringBuilderCache.release(sb));
            if (C11XO.LJIIIIZZ == null) {
                C11XO.LJIIIIZZ = new C19555111Vy();
            }
            C11XO.LJIIIIZZ.LIZ(3, jSONObject);
        }
    }

    @Override // X.C11UJ
    public final void monitorException(Throwable th, String str) {
        monitorException(true, true, th, str);
    }

    public static void LJ(boolean z, boolean z2, String str) {
        String stackTraceString;
        if (LIZJ()) {
            return;
        }
        if (z) {
            LIZIZ(new RuntimeException(str));
        }
        if (z2) {
            LIZLLL(str);
        }
        JSONObject jSONObject = new JSONObject();
        C11ZL.LJJIIJ(jSONObject, "msg", str);
        try {
            stackTraceString = Log.getStackTraceString(new Throwable());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.exc8.TTDownloaderMonitor", "printStackTrace", "java/lang/Exception", ProfileManager.VERSION);
            stackTraceString = null;
        }
        C11ZL.LJJIIJ(jSONObject, "stack", stackTraceString);
        C11W1 c11w1 = C11W1.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("检测到数据异常:");
        sb.append(jSONObject);
        c11w1.LIZLLL("monitorDataError", StringBuilderCache.release(sb));
        if (C11XO.LJIIIIZZ == null) {
            C11XO.LJIIIIZZ = new C19555111Vy();
        }
        C11XO.LJIIIIZZ.LIZ(2, jSONObject);
    }

    @Override // X.C11UJ
    public final void monitorException(boolean z, boolean z2, Throwable th, String str) {
        if (LIZJ()) {
            return;
        }
        if (th == null) {
            th = new Throwable();
        }
        if (z) {
            LIZIZ(th);
        }
        if (z2) {
            LIZLLL(str);
        }
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            str = th.getMessage();
        }
        C11ZL.LJJIIJ(jSONObject, "msg", str);
        C11ZL.LJJIIJ(jSONObject, "stack", Log.getStackTraceString(th));
        C11W1 c11w1 = C11W1.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("检测到异常:");
        sb.append(jSONObject);
        c11w1.LIZLLL("monitorException", StringBuilderCache.release(sb));
        if (C11XO.LJIIIIZZ == null) {
            C11XO.LJIIIIZZ = new C19555111Vy();
        }
        C11XO.LJIIIIZZ.LIZ(1, jSONObject);
    }
}
