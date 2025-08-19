package X;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.util.DeviceCategory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.core.encrypt.TTEncryptUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0I9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466050I9g {
    public final int LIZ;
    public final InterfaceC444260HNl LIZIZ;
    public final Context LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final C0IBS LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final JSONObject LJIILIIL;
    public final Map<String, Object> LJIILJJIL;
    public final boolean LJIILL;
    public final C466280IAd LJIILLIIL;
    public final boolean LJIIZILJ;
    public final InterfaceC444250HNk LJIJ;
    public final InterfaceC453450HjY LJIJI;
    public final boolean LJIJJ;
    public final C0I90 LJIJJLI;
    public final boolean LJIL;
    public final boolean LJJ;
    public Account LJJI;
    public final InterfaceC466670IBq LJJIFFI;
    public final boolean LJJII;
    public final boolean LJJIII;
    public final boolean LJJIIJ;
    public final boolean LJJIIJZLJL;
    public final C0I9G LJJIIZ;
    public final boolean LJJIIZI;
    public final C0I9U LJJIJ;
    public final boolean LJJIJIIJI;
    public final boolean LJJIJIIJIL;
    public final boolean LJJIJIL;
    public final boolean LJJIJL;
    public final boolean LJJIJLIJ;
    public final DeviceCategory LJJIL;
    public final C453300HjJ LJJIZ;
    public final TelephonyManager LJJJ;
    public boolean LJJJI;
    public SharedPreferences LJJJIL;

    public final String LIZ() {
        return String.valueOf(this.LIZ);
    }

    public final long LIZIZ() {
        PackageInfo packageInfoLIZIZ;
        C466280IAd c466280IAd = this.LJIILLIIL;
        if (c466280IAd.LJ == 0 && (packageInfoLIZIZ = c466280IAd.LJI.LIZIZ(new Object[0])) != null) {
            return packageInfoLIZIZ.versionCode;
        }
        return c466280IAd.LJ;
    }

    public final long LIZLLL() {
        PackageInfo packageInfoLIZIZ;
        C466280IAd c466280IAd = this.LJIILLIIL;
        if (c466280IAd.LIZLLL == 0 && (packageInfoLIZIZ = c466280IAd.LJI.LIZIZ(new Object[0])) != null) {
            return packageInfoLIZIZ.versionCode;
        }
        return c466280IAd.LIZLLL;
    }

    public final String LJ() {
        PackageInfo packageInfoLIZIZ;
        C466280IAd c466280IAd = this.LJIILLIIL;
        if (TextUtils.isEmpty(c466280IAd.LIZ) && (packageInfoLIZIZ = c466280IAd.LJI.LIZIZ(new Object[0])) != null) {
            return packageInfoLIZIZ.versionName;
        }
        return c466280IAd.LIZ;
    }

    public final long LJFF() {
        PackageInfo packageInfoLIZIZ;
        C466280IAd c466280IAd = this.LJIILLIIL;
        if (c466280IAd.LIZJ == 0 && (packageInfoLIZIZ = c466280IAd.LJI.LIZIZ(new Object[0])) != null) {
            return packageInfoLIZIZ.versionCode;
        }
        return c466280IAd.LIZJ;
    }

    public final SharedPreferences LIZJ() {
        String strRelease;
        if (this.LJJJIL == null) {
            if (this.LJJJI) {
                strRelease = this.LIZLLL;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZLLL);
                sb.append("_");
                sb.append(this.LIZ);
                strRelease = StringBuilderCache.release(sb);
            }
            this.LJJJIL = KevaSpAopHook.getSharedPreferences(this.LIZJ, strRelease, 0);
        }
        return this.LJJJIL;
    }

    public C466050I9g(C466060I9h c466060I9h) {
        String str;
        this.LIZJ = c466060I9h.LJIIL;
        this.LIZ = c466060I9h.LJIIJ;
        InterfaceC444260HNl interfaceC444260HNl = c466060I9h.LJIIJJI;
        this.LIZIZ = interfaceC444260HNl == null ? new InterfaceC444260HNl() { // from class: X.0HNC
            public final C0HNB LIZ = new C0HNB();

            @Override // X.InterfaceC444260HNl
            public final String get(String str2, Map<String, String> map) {
                C0HNE c0hne = this.LIZ.get(str2, map);
                if (c0hne != null) {
                    return c0hne.LIZLLL;
                }
                return "";
            }

            @Override // X.InterfaceC444260HNl
            public final String post(String str2, Map map, byte[] bArr) {
                C0HNE c0hnePost = this.LIZ.post(str2, map, bArr);
                if (c0hnePost != null) {
                    return c0hnePost.LIZLLL;
                }
                return "";
            }

            /* JADX WARN: Removed duplicated region for block: B:44:0x00e9  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00f6 A[Catch: all -> 0x00f9, TRY_ENTER, TryCatch #4 {all -> 0x00f9, blocks: (B:42:0x00d7, B:47:0x00f6, B:48:0x00f8), top: B:59:0x00d7 }] */
            @Override // X.InterfaceC444260HNl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final byte[] LIZ(java.lang.String r10, java.util.Map r11, byte[] r12) {
                /*
                    Method dump skipped, instructions count: 260
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0HNC.LIZ(java.lang.String, java.util.Map, byte[]):byte[]");
            }
        } : interfaceC444260HNl;
        if (TextUtils.isEmpty(c466060I9h.LJIILIIL)) {
            str = "applog_stats";
        } else {
            str = c466060I9h.LJIILIIL;
        }
        this.LIZLLL = str;
        this.LJ = c466060I9h.LJIILJJIL;
        this.LJFF = c466060I9h.LJIJJ;
        this.LJI = c466060I9h.LJIJJLI;
        this.LJII = c466060I9h.LJIL;
        this.LJIIIIZZ = c466060I9h.LJJ;
        this.LJIIIZ = c466060I9h.LJJI;
        this.LJIIJ = c466060I9h.LJJIFFI;
        this.LJIIJJI = c466060I9h.LJJII;
        this.LJIIL = c466060I9h.LJJIII;
        this.LJIILIIL = c466060I9h.LJJIIJ;
        this.LJIILJJIL = c466060I9h.LJJIIJZLJL;
        this.LJJIFFI = c466060I9h.LJIIIIZZ;
        this.LJJII = c466060I9h.LJIIIZ;
        this.LJJIII = c466060I9h.LJII;
        this.LJIILL = c466060I9h.LJI;
        this.LJJIIJ = c466060I9h.LJFF;
        this.LJJIIJZLJL = true;
        this.LJJIIZ = c466060I9h.LJ;
        this.LJJIIZI = c466060I9h.LIZLLL;
        this.LJJIJ = c466060I9h.LIZJ;
        this.LJIILLIIL = new C466280IAd(c466060I9h);
        this.LJJI = c466060I9h.LJJIIZ;
        this.LJIIZILJ = c466060I9h.LJJIIZI;
        this.LJIJ = new InterfaceC444250HNk() { // from class: X.0HOi
            @Override // X.InterfaceC444250HNk
            public final byte[] encrypt(byte[] bArr, int i) {
                try {
                    return TTEncryptUtils.encrypt(bArr, i);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bdinstall.IEncryptor$DefaultEncryptor", "enc1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return null;
                }
            }
        };
        this.LJIJI = c466060I9h.LJJIJ;
        this.LJIJJ = c466060I9h.LJJIJIIJI;
        this.LJJIJIIJI = c466060I9h.LIZIZ;
        this.LJJIJIIJIL = c466060I9h.LIZ;
        this.LJIJJLI = c466060I9h.LJJIJIIJIL;
        this.LJIL = c466060I9h.LJJIJIL;
        this.LJJ = c466060I9h.LJJIJL;
        this.LJJIJIL = c466060I9h.LJJIJLIJ;
        this.LJJIJL = true;
        this.LJJIJLIJ = c466060I9h.LJJIL;
        this.LJJIL = c466060I9h.LJJIZ;
        C453300HjJ c453300HjJ = c466060I9h.LJJJ;
        this.LJJJ = c466060I9h.LJJJI;
        if (c453300HjJ != null) {
            this.LJJIZ = c453300HjJ;
            c453300HjJ.LIZ = this;
        } else {
            C453300HjJ c453300HjJ2 = new C453300HjJ();
            this.LJJIZ = c453300HjJ2;
            c453300HjJ2.LIZ = this;
        }
    }
}
