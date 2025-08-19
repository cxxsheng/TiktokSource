package X;

import Y.ACallableS409S0100000_22;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* renamed from: X.0ZbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906910ZbC implements InterfaceC908060Zd3 {
    public boolean LIZ;
    public float LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    @Override // X.InterfaceC908060Zd3
    public final void resetMark() {
        this.LIZ = false;
        this.LIZIZ = 0.0f;
    }

    @Override // X.InterfaceC908060Zd3
    public final void markStart() {
        this.LIZ = true;
        this.LIZJ = C0ZP9.LIZLLL();
        this.LIZLLL = C0ZP9.LJ();
        C906950ZbG.LJI().LIZ(new ACallableS409S0100000_22(this, 4));
    }

    @Override // X.InterfaceC908060Zd3
    public final void LIZ(final JSONObject jSONObject) {
        C906950ZbG c906950ZbGLJI = C906950ZbG.LJI();
        final int i = this.LIZJ;
        final int i2 = this.LIZLLL;
        final float f = this.LIZIZ;
        c906950ZbGLJI.LIZ(new Callable(i, i2, f, jSONObject) { // from class: X.0ZbY
            public final float a;
            public final JSONObject b;
            public final int c;
            public final int d;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    LIZ();
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.pl.liv582", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0090  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x00af  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00e9  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x010c  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x0142  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 330
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC907130ZbY.LIZ():void");
            }

            {
                this.c = i;
                this.d = i2;
                this.a = f;
                this.b = jSONObject;
            }
        });
    }

    @Override // X.InterfaceC908060Zd3
    public final void LIZIZ(final String str, final JSONObject jSONObject) {
        C906950ZbG c906950ZbGLJI = C906950ZbG.LJI();
        final int i = this.LIZJ;
        final int i2 = this.LIZLLL;
        final float f = this.LIZIZ;
        c906950ZbGLJI.LIZ(new Callable(i, i2, f, jSONObject, str) { // from class: X.0ZbX
            public final float a;
            public final JSONObject b;
            public final String c;
            public final int d;
            public final int e;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    LIZ();
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.pl.liv293", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:52:0x00eb A[Catch: Exception -> 0x01ff, TryCatch #0 {Exception -> 0x01ff, blocks: (B:6:0x0011, B:8:0x0028, B:13:0x0035, B:15:0x003b, B:18:0x0049, B:20:0x004f, B:22:0x0055, B:24:0x005b, B:26:0x0061, B:28:0x0067, B:32:0x0070, B:34:0x0076, B:36:0x007c, B:38:0x0086, B:40:0x0094, B:41:0x00a0, B:43:0x00a6, B:45:0x00b4, B:46:0x00c0, B:52:0x00eb, B:53:0x00f2, B:58:0x0111, B:62:0x011e, B:65:0x012c, B:57:0x00fd, B:66:0x012f, B:70:0x0174, B:72:0x0186, B:74:0x01a9, B:76:0x01c1, B:78:0x01c8, B:80:0x01ce, B:82:0x01db, B:84:0x01e1, B:85:0x01f1, B:87:0x01f7, B:73:0x01a0), top: B:92:0x0011 }] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x00fa  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x00fd A[Catch: Exception -> 0x01ff, TRY_ENTER, TryCatch #0 {Exception -> 0x01ff, blocks: (B:6:0x0011, B:8:0x0028, B:13:0x0035, B:15:0x003b, B:18:0x0049, B:20:0x004f, B:22:0x0055, B:24:0x005b, B:26:0x0061, B:28:0x0067, B:32:0x0070, B:34:0x0076, B:36:0x007c, B:38:0x0086, B:40:0x0094, B:41:0x00a0, B:43:0x00a6, B:45:0x00b4, B:46:0x00c0, B:52:0x00eb, B:53:0x00f2, B:58:0x0111, B:62:0x011e, B:65:0x012c, B:57:0x00fd, B:66:0x012f, B:70:0x0174, B:72:0x0186, B:74:0x01a9, B:76:0x01c1, B:78:0x01c8, B:80:0x01ce, B:82:0x01db, B:84:0x01e1, B:85:0x01f1, B:87:0x01f7, B:73:0x01a0), top: B:92:0x0011 }] */
            /* JADX WARN: Removed duplicated region for block: B:61:0x011d  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x012b  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0174 A[Catch: Exception -> 0x01ff, TRY_ENTER, TryCatch #0 {Exception -> 0x01ff, blocks: (B:6:0x0011, B:8:0x0028, B:13:0x0035, B:15:0x003b, B:18:0x0049, B:20:0x004f, B:22:0x0055, B:24:0x005b, B:26:0x0061, B:28:0x0067, B:32:0x0070, B:34:0x0076, B:36:0x007c, B:38:0x0086, B:40:0x0094, B:41:0x00a0, B:43:0x00a6, B:45:0x00b4, B:46:0x00c0, B:52:0x00eb, B:53:0x00f2, B:58:0x0111, B:62:0x011e, B:65:0x012c, B:57:0x00fd, B:66:0x012f, B:70:0x0174, B:72:0x0186, B:74:0x01a9, B:76:0x01c1, B:78:0x01c8, B:80:0x01ce, B:82:0x01db, B:84:0x01e1, B:85:0x01f1, B:87:0x01f7, B:73:0x01a0), top: B:92:0x0011 }] */
            /* JADX WARN: Removed duplicated region for block: B:73:0x01a0 A[Catch: Exception -> 0x01ff, TryCatch #0 {Exception -> 0x01ff, blocks: (B:6:0x0011, B:8:0x0028, B:13:0x0035, B:15:0x003b, B:18:0x0049, B:20:0x004f, B:22:0x0055, B:24:0x005b, B:26:0x0061, B:28:0x0067, B:32:0x0070, B:34:0x0076, B:36:0x007c, B:38:0x0086, B:40:0x0094, B:41:0x00a0, B:43:0x00a6, B:45:0x00b4, B:46:0x00c0, B:52:0x00eb, B:53:0x00f2, B:58:0x0111, B:62:0x011e, B:65:0x012c, B:57:0x00fd, B:66:0x012f, B:70:0x0174, B:72:0x0186, B:74:0x01a9, B:76:0x01c1, B:78:0x01c8, B:80:0x01ce, B:82:0x01db, B:84:0x01e1, B:85:0x01f1, B:87:0x01f7, B:73:0x01a0), top: B:92:0x0011 }] */
            /* JADX WARN: Removed duplicated region for block: B:76:0x01c1 A[Catch: Exception -> 0x01ff, TryCatch #0 {Exception -> 0x01ff, blocks: (B:6:0x0011, B:8:0x0028, B:13:0x0035, B:15:0x003b, B:18:0x0049, B:20:0x004f, B:22:0x0055, B:24:0x005b, B:26:0x0061, B:28:0x0067, B:32:0x0070, B:34:0x0076, B:36:0x007c, B:38:0x0086, B:40:0x0094, B:41:0x00a0, B:43:0x00a6, B:45:0x00b4, B:46:0x00c0, B:52:0x00eb, B:53:0x00f2, B:58:0x0111, B:62:0x011e, B:65:0x012c, B:57:0x00fd, B:66:0x012f, B:70:0x0174, B:72:0x0186, B:74:0x01a9, B:76:0x01c1, B:78:0x01c8, B:80:0x01ce, B:82:0x01db, B:84:0x01e1, B:85:0x01f1, B:87:0x01f7, B:73:0x01a0), top: B:92:0x0011 }] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 547
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC907120ZbX.LIZ():void");
            }

            {
                this.d = i;
                this.e = i2;
                this.a = f;
                this.b = jSONObject;
                this.c = str;
                if (str == null) {
                    this.c = "live_client_monitor_log";
                }
            }
        });
    }
}
