package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.hotfix.base.utils.EnhancedRobustUtils;
import com.bytedance.hotfix.common.event.Event;
import com.bytedance.hotfix.common.utils.DigestUtils;
import com.bytedance.hotfix.runtime.Options;
import com.bytedance.hotfix.runtime.PatchEventReporter;
import com.bytedance.hotfix.runtime.exception.JavaLoadException;
import com.bytedance.hotfix.runtime.exception.SoLoadException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.1G6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331001G6d extends C2331151G6s {
    public final C2331051G6i LIZJ;
    public C2331071G6k LIZLLL;
    public C2307731FEq LJ;
    public final C2331101G6n LJFF;
    public boolean LJI;

    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v10 */
    public final void LIZ() throws JavaLoadException, SoLoadException, NoSuchAlgorithmException {
        String strSubstring;
        C2331021G6f c2331021G6f;
        C2331071G6k c2331071G6k;
        C2331101G6n c2331101G6n = this.LJFF;
        C2331071G6k c2331071G6k2 = c2331101G6n.LIZLLL.LIZLLL;
        ?? r5 = 1;
        if (c2331101G6n.LIZ.enableJavaFix && c2331071G6k2 != null && C444720HPf.LJ(c2331071G6k2.LIZJ) && !TextUtils.isEmpty(c2331071G6k2.LIZLLL) && ((c2331071G6k = (c2331021G6f = c2331101G6n.LIZIZ).LIZIZ) == null || !c2331071G6k.LIZIZ || !c2331071G6k2.equals(c2331071G6k))) {
            if (c2331071G6k2.LIZ != 0 && !C445630HSs.LIZ(c2331021G6f.LIZ.LIZ, c2331071G6k2.LIZJ)) {
                throw new JavaLoadException(String.format("the java patch sign config is illegal, load failed. %s ", c2331071G6k2.LIZJ.getAbsolutePath()));
            }
            String str = c2331071G6k2.LIZLLL;
            File file = new File(str);
            if (!file.exists()) {
                C444720HPf.LIZLLL(file);
                file.mkdirs();
            }
            DexClassLoader dexClassLoader = new DexClassLoader(c2331071G6k2.LIZJ.getAbsolutePath(), str, null, C2331021G6f.class.getClassLoader());
            EnhancedRobustUtils.setClassLoader(dexClassLoader);
            try {
                C2331021G6f.LIZIZ(dexClassLoader, c2331071G6k2);
                c2331071G6k2.LIZ = 0;
                c2331071G6k2.LIZIZ = true;
                c2331021G6f.LIZIZ = c2331071G6k2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.hot3.ru.loa6.JavaLoader", "loadPatchInternal", "java/lang/Throwable", ProfileManager.VERSION);
                c2331071G6k2.LIZ = 1;
                throw new JavaLoadException(String.format("load java patch %s failed.", c2331071G6k2.LIZJ.getAbsolutePath()), th);
            }
        }
        C2307731FEq c2307731FEq = c2331101G6n.LIZLLL.LJ;
        if (c2331101G6n.LIZ.enableSoFix && c2307731FEq != null && c2307731FEq.LIZJ()) {
            C2331111G6o c2331111G6o = c2331101G6n.LIZJ;
            c2331111G6o.getClass();
            List<C1757780vjZ> listLIZIZ = c2307731FEq.LIZIZ();
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<C1757780vjZ> listLIZIZ2 = c2307731FEq.LIZIZ();
            for (C1757780vjZ c1757780vjZ : listLIZIZ2) {
                File file2 = new File(c2307731FEq.LIZ(), c1757780vjZ.LIZ);
                String strMd5Hex = DigestUtils.md5Hex(DigestUtils.md5Hex(file2));
                String str2 = (String) ((HashMap) c1757780vjZ.LIZJ).get(c2307731FEq.LJII.LIZIZ());
                if (TextUtils.equals(strMd5Hex, str2)) {
                    r5 = 1;
                } else {
                    SoLoadException soLoadException = new SoLoadException(String.format("the so file's key is illegal, key=%s, while key in so-info.txt is %s, %s", strMd5Hex, str2, file2.getAbsolutePath()), 1);
                    Event eventLIZJ = PatchEventReporter.LIZJ(listLIZIZ2, false);
                    eventLIZJ.LIZLLL = jCurrentTimeMillis;
                    eventLIZJ.LJII = soLoadException;
                    eventLIZJ.LJIIIIZZ();
                    throw soLoadException;
                }
            }
            Event eventLIZJ2 = PatchEventReporter.LIZJ(listLIZIZ2, r5);
            eventLIZJ2.LIZLLL = jCurrentTimeMillis;
            eventLIZJ2.LJFF = r5;
            eventLIZJ2.LJIIIIZZ();
            c2331111G6o.LIZ(c2307731FEq);
            for (int size = listLIZIZ.size() - r5; size >= 0; size--) {
                String str3 = listLIZIZ.get(size).LIZ;
                if (str3.startsWith("lib")) {
                    strSubstring = str3.substring(3);
                } else {
                    strSubstring = str3;
                }
                if (str3.endsWith(".so")) {
                    strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf(".so"));
                }
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(strSubstring);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.hot3.ru.loa6.SoLoader", "lo", "java/lang/Throwable", ProfileManager.VERSION);
                    throw new SoLoadException(String.format("System.loadLibrary(%s) failed", strSubstring), th2, 2);
                }
            }
        }
    }

    public C2331001G6d(C2331051G6i c2331051G6i, Options options, C2331091G6m c2331091G6m) {
        this.LIZJ = c2331051G6i;
        c2331051G6i.LIZ();
        this.LJFF = new C2331101G6n(this, options, c2331091G6m);
    }

    public static C2331001G6d LIZIZ(C2331051G6i c2331051G6i, Options options, C2331091G6m c2331091G6m, C0IH6 c0ih6) {
        C2331001G6d c2331001G6d = new C2331001G6d(c2331051G6i, options, c2331091G6m);
        if (c2331051G6i.LIZJ) {
            if (c2331051G6i.LIZLLL == null) {
                c2331051G6i.LIZLLL = new File(c2331051G6i.LJ);
            }
            if (C444720HPf.LJ(c2331051G6i.LIZLLL)) {
                if (c2331051G6i.LIZLLL == null) {
                    c2331051G6i.LIZLLL = new File(c2331051G6i.LJ);
                }
                File file = c2331051G6i.LIZLLL;
                File fileLIZ = c2331051G6i.LIZ();
                c2331091G6m.getClass();
                C2331071G6k c2331071G6k = new C2331071G6k(file, new File(fileLIZ, "optimize").getAbsolutePath());
                c2331071G6k.LJ = options.patchesInfoImplClassFullName;
                c2331001G6d.LIZLLL = c2331071G6k;
            }
        }
        if (c2331051G6i.LJFF) {
            if (c2331051G6i.LJI == null) {
                c2331051G6i.LJI = new File(c2331051G6i.LJII);
            }
            if (C444720HPf.LJ(c2331051G6i.LJI)) {
                File fileLIZ2 = c2331051G6i.LIZ();
                if (c2331051G6i.LJI == null) {
                    c2331051G6i.LJI = new File(c2331051G6i.LJII);
                }
                c2331001G6d.LJ = new C2307731FEq(fileLIZ2, c2331051G6i.LJI, c2331091G6m, c0ih6);
            }
        }
        return c2331001G6d;
    }
}
