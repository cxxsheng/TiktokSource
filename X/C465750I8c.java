package X;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONArray;

/* renamed from: X.0I8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465750I8c extends AbstractC465740I8b {
    public volatile String LJIIIIZZ;
    public volatile String[] LJIIIZ;
    public volatile String LJIIJ;
    public volatile JSONArray LJIIJJI;

    @Override // X.C0I99
    public final void clearAll() {
        this.LIZJ.LJ(Arrays.asList("openudid", "clientudid", "serial_number", "sim_serial_number", "udid", "device_id", "install_id"));
    }

    @Override // X.AbstractC465740I8b, X.C0I99
    public final String LIZJ() {
        if (!TextUtils.isEmpty(this.LJFF)) {
            return this.LJFF;
        }
        try {
            SharedPreferences sharedPreferencesLIZ = C466460IAv.LIZ(this.LIZ, this.LIZIZ.LJII);
            String strLJII = null;
            String string = sharedPreferencesLIZ.getString("clientudid", null);
            if (!C440250H8a.LJII(string)) {
                string = UUID.randomUUID().toString();
                C445760HTf c445760HTf = this.LIZLLL;
                if (c445760HTf != null) {
                    strLJII = c445760HTf.LJII(null, string);
                }
                if (C440250H8a.LJII(strLJII)) {
                    string = strLJII;
                }
                SharedPreferences.Editor editorEdit = sharedPreferencesLIZ.edit();
                editorEdit.putString("clientudid", string);
                editorEdit.apply();
            } else {
                C445760HTf c445760HTf2 = this.LIZLLL;
                if (c445760HTf2 != null) {
                    c445760HTf2.LJII(string, null);
                }
            }
            if (!TextUtils.isEmpty(string)) {
                new StringBuilder();
                string = O.C(string, this.LJII);
            }
            this.LJFF = string;
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.sto1.CNDeviceParamsProvider", "getClientUDID", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    @Override // X.AbstractC465740I8b, X.C0I99
    public final String getOpenUdid() {
        String strLJIIIIZZ;
        if (!TextUtils.isEmpty(this.LJ)) {
            return this.LJ;
        }
        String strLJIIIIZZ2 = null;
        try {
            strLJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(this.LIZ.getContentResolver(), "android_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.uti.har4", "getSecureAndroidId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            strLJIIIIZZ = null;
        }
        SharedPreferences sharedPreferencesLIZ = C466460IAv.LIZ(this.LIZ, this.LIZIZ.LJII);
        String string = sharedPreferencesLIZ.getString("openudid", null);
        try {
            if (C440250H8a.LJII(strLJIIIIZZ) && !"9774d56d682e549c".equals(strLJIIIIZZ)) {
                if (C440250H8a.LJII(string)) {
                    strLJIIIIZZ = this.LIZJ.LJIIIIZZ(strLJIIIIZZ, string);
                } else {
                    strLJIIIIZZ = this.LIZJ.LJIIIIZZ(null, strLJIIIIZZ);
                }
            } else {
                if (!C440250H8a.LJII(string)) {
                    string = new BigInteger(80, new SecureRandom()).toString(16);
                    if (string.charAt(0) == '-') {
                        string = string.substring(1);
                    }
                    int length = 13 - string.length();
                    if (length > 0) {
                        StringBuilder sb = new StringBuilder();
                        while (length > 0) {
                            sb.append('F');
                            length--;
                        }
                        sb.append(string);
                        string = sb.toString();
                    }
                    C445760HTf c445760HTf = this.LIZLLL;
                    if (c445760HTf != null) {
                        strLJIIIIZZ2 = c445760HTf.LJIIIIZZ(null, string);
                    }
                    if (C440250H8a.LJII(strLJIIIIZZ2)) {
                        string = strLJIIIIZZ2;
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferencesLIZ.edit();
                    editorEdit.putString("openudid", string);
                    editorEdit.apply();
                } else {
                    C445760HTf c445760HTf2 = this.LIZLLL;
                    if (c445760HTf2 != null) {
                        c445760HTf2.LJIIIIZZ(string, null);
                    }
                }
                strLJIIIIZZ = string;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdinstall.sto1.CNDeviceParamsProvider", "getOpenUdid", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(strLJIIIIZZ)) {
            strLJIIIIZZ = strLJIIIIZZ + this.LJII;
        }
        if (!TextUtils.isEmpty(strLJIIIIZZ)) {
            this.LJ = strLJIIIIZZ;
        }
        return strLJIIIIZZ;
    }

    public C465750I8c(Context context, C465880I8p c465880I8p) {
        super(context, c465880I8p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.0I8b] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4, types: [X.0I8j] */
    @Override // X.AbstractC465740I8b
    public final void LIZLLL(C465880I8p c465880I8p, C445760HTf c445760HTf) {
        C0HLW c0hlw;
        AbstractC465740I8b abstractC465740I8b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZQLiNFJR+CWEI4px");
        sb.append(C443650HLc.LIZLLL());
        String strRelease = StringBuilderCache.release(sb);
        char[] cArr = {strRelease.charAt(1), strRelease.charAt(3), strRelease.charAt(1), strRelease.charAt(11), strRelease.charAt(15), strRelease.charAt(10), strRelease.charAt(8), strRelease.charAt(17), strRelease.charAt(9), strRelease.charAt(9), strRelease.charAt(12), strRelease.charAt(13), strRelease.charAt(13), strRelease.charAt(5), strRelease.charAt(18), strRelease.charAt(13), strRelease.charAt(14), strRelease.charAt(11), strRelease.charAt(4), strRelease.charAt(19), strRelease.charAt(7)};
        ?? str = new String(cArr);
        String strSubstring = str.substring(2, 18);
        boolean z = !c465880I8p.LIZLLL;
        try {
            cArr = c445760HTf;
            str = this;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
            sb2.append(C443650HLc.LIZ("L0FuZHJvaWQvZGF0YS9jb20uc25zc2RrLmFwaS9ieXRlZGFuY2U="));
            sb2.append(str.LJII);
            c0hlw = new C0HLW(StringBuilderCache.release(sb2), c465880I8p.LIZ, strSubstring, c465880I8p.LJII.LIZ(), z);
            try {
                cArr.LIZ = c0hlw;
                abstractC465740I8b = str;
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.sto1.CNDeviceParamsProvider", "buildFileCacher", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                c0hlw = cArr;
                abstractC465740I8b = str;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                sb3.append("/");
                sb3.append(C443650HLc.LIZLLL());
                sb3.append(abstractC465740I8b.LJII);
                c0hlw.LIZ = new C0HLW(StringBuilderCache.release(sb3), c465880I8p.LIZ, strSubstring, c465880I8p.LJII.LIZ(), z);
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            StringBuilder sb32 = StringBuilderCache.get();
            sb32.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
            sb32.append("/");
            sb32.append(C443650HLc.LIZLLL());
            sb32.append(abstractC465740I8b.LJII);
            c0hlw.LIZ = new C0HLW(StringBuilderCache.release(sb32), c465880I8p.LIZ, strSubstring, c465880I8p.LJII.LIZ(), z);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bdinstall.sto1.CNDeviceParamsProvider", "buildFileCacher", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
    }
}
