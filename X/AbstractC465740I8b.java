package X;

import O.O;
import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.UUID;

/* renamed from: X.0I8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC465740I8b implements C0I99 {
    public final Context LIZ;
    public final C465880I8p LIZIZ;
    public final C0HLX LIZJ;
    public final C445760HTf LIZLLL;
    public String LJ;
    public String LJFF;
    public volatile String LJI;
    public final String LJII;

    public void LIZLLL(C465880I8p c465880I8p, C445760HTf c445760HTf) {
    }

    @Override // X.C0I99
    public final String getDeviceId() {
        if (!TextUtils.isEmpty(this.LJI)) {
            return this.LJI;
        }
        this.LJI = this.LIZJ.LIZJ("", "");
        return this.LJI;
    }

    @Override // X.C0I99
    public String LIZJ() {
        if (!TextUtils.isEmpty(this.LJFF)) {
            return this.LJFF;
        }
        try {
            SharedPreferences sharedPreferencesLIZ = C466460IAv.LIZ(this.LIZ, this.LIZIZ.LJII);
            String string = sharedPreferencesLIZ.getString("clientudid", null);
            if (!C440250H8a.LJII(string)) {
                string = UUID.randomUUID().toString();
                SharedPreferences.Editor editorEdit = sharedPreferencesLIZ.edit();
                editorEdit.putString("clientudid", string);
                editorEdit.apply();
            }
            if (!TextUtils.isEmpty(string)) {
                new StringBuilder();
                string = O.C(string, this.LJII);
            }
            this.LJFF = string;
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.sto1.AbsDeviceParamsProvider", "getClientUDID", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008d A[PHI: r8
      0x008d: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v4 java.lang.String) binds: [B:16:0x004c, B:21:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0I99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getOpenUdid() {
        /*
            r9 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r0 = r9.LJ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lf
            java.lang.String r0 = r9.LJ
            return r0
        Lf:
            android.content.Context r0 = r9.LIZ
            r8 = 0
            android.content.ContentResolver r1 = r0.getContentResolver()     // Catch: java.lang.Exception -> L1d
            java.lang.String r0 = "android_id"
            java.lang.String r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(r1, r0)     // Catch: java.lang.Exception -> L1d
            goto L29
        L1d:
            r2 = move-exception
            java.lang.String r1 = "c.b.bdinstall.uti.har4"
            java.lang.String r0 = "getSecureAndroidId"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
            r3 = r8
        L29:
            android.content.Context r1 = r9.LIZ
            X.0I8p r0 = r9.LIZIZ
            X.0I9g r0 = r0.LJII
            android.content.SharedPreferences r5 = X.C466460IAv.LIZ(r1, r0)
            java.lang.String r4 = "openudid"
            java.lang.String r8 = r5.getString(r4, r8)
            boolean r0 = X.C440250H8a.LJII(r3)     // Catch: java.lang.Exception -> L8f
            if (r0 == 0) goto L48
            java.lang.String r0 = "9774d56d682e549c"
            boolean r0 = r0.equals(r3)     // Catch: java.lang.Exception -> L8f
            if (r0 == 0) goto L97
        L48:
            boolean r0 = X.C440250H8a.LJII(r8)     // Catch: java.lang.Exception -> L8f
            if (r0 != 0) goto L8d
            java.security.SecureRandom r2 = new java.security.SecureRandom     // Catch: java.lang.Exception -> L8f
            r2.<init>()     // Catch: java.lang.Exception -> L8f
            java.math.BigInteger r1 = new java.math.BigInteger     // Catch: java.lang.Exception -> L8f
            r0 = 80
            r1.<init>(r0, r2)     // Catch: java.lang.Exception -> L8f
            r0 = 16
            java.lang.String r8 = r1.toString(r0)     // Catch: java.lang.Exception -> L8f
            r0 = 0
            char r1 = r8.charAt(r0)     // Catch: java.lang.Exception -> L8f
            r0 = 45
            if (r1 != r0) goto L6e
            r0 = 1
            java.lang.String r8 = r8.substring(r0)     // Catch: java.lang.Exception -> L8f
        L6e:
            int r0 = r8.length()     // Catch: java.lang.Exception -> L8f
            int r2 = 13 - r0
            if (r2 <= 0) goto L8d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L8f
            r1.<init>()     // Catch: java.lang.Exception -> L8f
        L7b:
            if (r2 <= 0) goto L85
            r0 = 70
            r1.append(r0)     // Catch: java.lang.Exception -> L8f
            int r2 = r2 + (-1)
            goto L7b
        L85:
            r1.append(r8)     // Catch: java.lang.Exception -> L8f
            java.lang.String r3 = r1.toString()     // Catch: java.lang.Exception -> L8f
            goto L97
        L8d:
            r3 = r8
            goto L97
        L8f:
            r2 = move-exception
            java.lang.String r1 = "c.b.bdinstall.sto1.AbsDeviceParamsProvider"
            java.lang.String r0 = "getOpenUdid"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r6, r7)
        L97:
            android.content.SharedPreferences$Editor r0 = r5.edit()
            r0.putString(r4, r3)
            r0.apply()
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto Lb8
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r0 = r9.LJII
            r1.append(r0)
            java.lang.String r3 = r1.toString()
        Lb8:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto Lc0
            r9.LJ = r3
        Lc0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC465740I8b.getOpenUdid():java.lang.String");
    }

    @Override // X.C0I99
    public final void LIZ(String str) {
        if (C440250H8a.LIZIZ(str) && !C440250H8a.LJFF(str, this.LJI)) {
            this.LJI = this.LIZJ.LIZJ(str, this.LJI);
        }
    }

    @Override // X.C0I99
    public final void LIZIZ(final Account account) {
        final C445760HTf c445760HTf = this.LIZLLL;
        if (c445760HTf != null) {
            String strLIZ = this.LIZIZ.LJII.LIZ();
            if (account != null) {
                c445760HTf.LIZLLL = account;
                if (c445760HTf.LJ.size() > 0) {
                    C442550HGw.LIZJ(strLIZ).execute(new Runnable() { // from class: X.0HTg
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (c445760HTf.LJ.size() > 0) {
                                    C445760HTf c445760HTf2 = c445760HTf;
                                    if (c445760HTf2.LIZIZ != null) {
                                        for (Map.Entry<String, String> entry : c445760HTf2.LJ.entrySet()) {
                                            if (entry != null) {
                                                c445760HTf.LIZIZ.setUserData(account, entry.getKey(), entry.getValue());
                                            }
                                        }
                                        c445760HTf.LJ.clear();
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.bdinstall.sto1.AccountCache$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    });
                }
            }
        }
    }

    public AbstractC465740I8b(Context context, C465880I8p c465880I8p) {
        String str;
        if (c465880I8p.LIZJ) {
            str = "_local";
        } else {
            str = "";
        }
        this.LJII = str;
        Context applicationContext = context.getApplicationContext();
        this.LIZ = applicationContext;
        this.LIZIZ = c465880I8p;
        C0HLX c0hlx = new C0HLX(applicationContext, c465880I8p.LIZIZ, c465880I8p.LJII);
        this.LIZJ = c0hlx;
        if (!C466460IAv.LIZ(context, c465880I8p.LJII).getBoolean("is_migrate", false)) {
            C445760HTf c445760HTf = new C445760HTf(context, c465880I8p.LJFF, c465880I8p.LJII);
            this.LIZLLL = c445760HTf;
            c0hlx.LIZ = c445760HTf;
            if ((!C442370HGe.LJ() || context.getApplicationInfo().targetSdkVersion < 30) && c465880I8p.LJI) {
                LIZLLL(c465880I8p, c445760HTf);
            }
        }
        LIZIZ(c465880I8p.LJ);
    }
}
