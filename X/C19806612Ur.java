package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.bdinstall.oaid.Oaid;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19806612Ur {
    public final Context LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public Intent LIZLLL;

    public final C19806712Us LIZIZ() {
        String string;
        Context context = this.LIZ;
        C19806712Us c19806712Us = new C19806712Us(context);
        c19806712Us.LIZJ = this.LIZLLL;
        c19806712Us.LIZLLL = this.LIZIZ;
        try {
            Uri.Builder builderBuildUpon = Uri.parse(this.LIZJ).buildUpon();
            builderBuildUpon.appendQueryParameter("zlink_as_api", ProfileManager.VERSION);
            Intrinsics.checkNotNull(builderBuildUpon);
            try {
                String oaidId = Oaid.instance(context).getOaidId();
                if (oaidId == null) {
                    oaidId = "";
                }
                builderBuildUpon.appendQueryParameter("oaid", oaidId);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use24.use25", "apoap", "java/lang/Throwable", ProfileManager.VERSION);
            }
            LIZ(c19806712Us.LIZ, builderBuildUpon);
            string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNull(string);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.use24.use25", "bu", "java/lang/Throwable", ProfileManager.VERSION);
            string = this.LIZJ;
        }
        c19806712Us.LIZIZ = string;
        return c19806712Us;
    }

    public C19806612Ur(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = "com.luna.music";
        this.LIZJ = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r4, android.net.Uri.Builder r5) {
        /*
            java.lang.String r3 = "imei"
            java.lang.String r0 = "phone"
            java.lang.Object r2 = r4.getSystemService(r0)     // Catch: java.lang.Throwable -> L25
            boolean r0 = r2 instanceof android.telephony.TelephonyManager     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L1f
            android.telephony.TelephonyManager r2 = (android.telephony.TelephonyManager) r2     // Catch: java.lang.Throwable -> L25
            if (r2 == 0) goto L1f
            com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion r1 = com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry.Companion     // Catch: java.lang.Throwable -> L25
            com.bytedance.android.ug.UGPermissionsCert r0 = com.bytedance.android.ug.UGPermissionsCert.LIZ     // Catch: java.lang.Throwable -> L25
            r0.getClass()     // Catch: java.lang.Throwable -> L25
            com.bytedance.bpea.cert.token.TokenCert r0 = com.bytedance.android.ug.UGPermissionsCert.LIZLLL     // Catch: java.lang.Throwable -> L25
            java.lang.String r0 = r1.getImei(r2, r0)     // Catch: java.lang.Throwable -> L25
            if (r0 != 0) goto L21
        L1f:
            java.lang.String r0 = ""
        L21:
            r5.appendQueryParameter(r3, r0)     // Catch: java.lang.Throwable -> L25
            return
        L25:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.use24.use25"
            java.lang.String r2 = "apimep"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19806612Ur.LIZ(android.content.Context, android.net.Uri$Builder):void");
    }
}
