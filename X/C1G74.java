package X;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.core.PatchEventReporter;
import com.bytedance.reparo.core.WandTrick;
import com.bytedance.reparo.core.common.event.Event;
import com.bytedance.reparo.core.exception.JavaLoadException;
import com.bytedance.reparo.core.exception.PatchException;
import com.bytedance.reparo.core.exception.SoLoadException;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1G74, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G74 {
    public final C1G8D LIZ;
    public final C2331291G7g LIZIZ;
    public final C2331421G7t LIZJ;
    public final C1G7F LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [X.1G7a, X.1G7v] */
    public final void LIZ(final C1G76 c1g76, C1G7H c1g7h) throws NoSuchAlgorithmException {
        int i;
        SoLoadException soLoadException;
        SoLoadException soLoadException2;
        String strSubstring;
        C1G7F c1g7f = this.LIZLLL;
        C2331301G7h c2331301G7h = c1g7f.LIZLLL;
        C1FFN c1ffn = c1g7f.LJ;
        if (c1ffn != null && c1ffn.LIZJ() && WandTrick.LJFF == null) {
            WandTrick.LJFF = c1ffn.LIZ();
        }
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        ?? r17 = new C2331231G7a(c1g76) { // from class: X.1G7v
            @Override // X.C2331231G7a
            public final void LIZLLL() {
                atomicInteger.incrementAndGet();
            }
        };
        getClass();
        if (c2331301G7h != null && (!C0HT2.LJI(c2331301G7h.LIZIZ))) {
            C2331291G7g c2331291G7g = this.LIZIZ;
            C2331301G7h c2331301G7h2 = c2331291G7g.LIZIZ;
            if (c2331301G7h2 != null && c2331301G7h2.LIZ && c2331301G7h.equals(c2331301G7h2)) {
                r17.LIZLLL();
            } else {
                C21750819xf c21750819xf = new C21750819xf(c2331301G7h.LIZLLL.LIZIZ, C0H7X.LIZ(null));
                try {
                    c2331301G7h.LIZ(c1g7h);
                    if (C21750819xf.LJ && c21750819xf.LIZ()) {
                        String str = c2331301G7h.LIZLLL.LIZJ.LJIIIZ;
                        if (C2331291G7g.LIZJ != null) {
                            C21750619xd c21750619xdLIZ = C21750619xd.LIZ();
                            ((HashSet) c21750619xdLIZ.LIZ).add(str);
                            if (c21750619xdLIZ.LIZJ.opt(str) != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("skip loadProtect for ");
                                sb.append(c2331301G7h.LIZLLL.LIZJ.LJIIIZ);
                                C2331381G7p.LIZ("JavaLoader", StringBuilderCache.release(sb));
                                c21750819xf.LIZIZ();
                            }
                        }
                        throw new JavaLoadException(String.format("load java patch %s failed due to last crash.", c2331301G7h.LIZLLL.LIZIZ.getAbsolutePath()), 101);
                    }
                    try {
                        c2331291G7g.LIZIZ(c2331301G7h, r17, c1g7h);
                    } finally {
                        c21750819xf.LIZIZ();
                    }
                } catch (PatchException e) {
                    CatcherTrace.reportThrowable(e, "c.b.reparo.co.loa6.JavaLoader", "lo", "com/bytedance/reparo/core/exception/PatchException", ProfileManager.VERSION);
                    throw e;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.reparo.co.loa6.JavaLoader", "lo", "java/lang/Throwable", ProfileManager.VERSION);
                    throw new JavaLoadException(String.format("load java patch %s failed2.", c2331301G7h.LIZIZ.getAbsolutePath()), th, 103);
                }
            }
            i = 1;
        } else {
            i = 0;
        }
        getClass();
        if (c1ffn != null && c1ffn.LIZIZ().size() > 0 && !C0HT2.LJI(c1ffn.LIZ())) {
            C2331421G7t c2331421G7t = this.LIZJ;
            c2331421G7t.getClass();
            List<C1757800vjb> listLIZIZ = c1ffn.LIZIZ();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            List<C1757800vjb> listLIZIZ2 = c1ffn.LIZIZ();
            for (C1757800vjb c1757800vjb : listLIZIZ2) {
                File file = new File(c1ffn.LIZ(), c1757800vjb.LIZ);
                String strLIZIZ = C0HG7.LIZIZ(C0HG7.LIZ(file));
                String str2 = (String) ((HashMap) c1757800vjb.LIZJ).get(c1ffn.LJI.getHostAbi());
                if (!TextUtils.equals(strLIZIZ, str2)) {
                    SoLoadException soLoadException3 = new SoLoadException(String.format("the so file's key is illegal, key=%s, while key in so-info.txt is %s, %s", strLIZIZ, str2, file.getAbsolutePath()), 300);
                    Event eventLIZJ = PatchEventReporter.LIZJ(listLIZIZ2, false);
                    eventLIZJ.LIZLLL = jElapsedRealtime;
                    eventLIZJ.LJ(soLoadException3);
                    eventLIZJ.LJIIIZ();
                    throw soLoadException3;
                }
            }
            Event eventLIZJ2 = PatchEventReporter.LIZJ(listLIZIZ2, true);
            eventLIZJ2.LIZLLL = jElapsedRealtime;
            eventLIZJ2.LJFF = true;
            eventLIZJ2.LJIIIZ();
            for (int size = listLIZIZ.size() - 1; size >= 0; size--) {
                String str3 = listLIZIZ.get(size).LIZ;
                if (!WandTrick.LJII(str3) && WandTrick.LJ().isSoLoaded(str3)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("loadLibrary failed due to loaded!!! : ");
                    sb2.append(str3);
                    throw new SoLoadException(StringBuilderCache.release(sb2), 301);
                }
            }
            C2273961Dsl c2273961Dsl = c2331421G7t.LIZIZ;
            File fileLIZ = c1ffn.LIZ();
            c2273961Dsl.getClass();
            if (!C0HT2.LJII(fileLIZ)) {
                C2331381G7p.LIZ("SoLibraryHooker", String.format("library dir %s not exist, hook failed.", fileLIZ.getAbsolutePath()));
            } else {
                ClassLoader classLoader = C2273961Dsl.class.getClassLoader();
                if (Build.VERSION.SDK_INT > 25) {
                    try {
                        C2273951Dsk.LIZ(classLoader, fileLIZ);
                    } finally {
                        try {
                        } catch (Throwable th2) {
                        }
                    }
                } else {
                    try {
                        C2273941Dsj.LIZ(classLoader, fileLIZ);
                    } finally {
                        try {
                        } catch (Throwable th3) {
                        }
                    }
                }
            }
            for (int size2 = listLIZIZ.size() - 1; size2 >= 0; size2--) {
                C1757800vjb c1757800vjb2 = listLIZIZ.get(size2);
                String str4 = c1757800vjb2.LIZ;
                if (str4.startsWith("lib")) {
                    strSubstring = str4.substring(3);
                } else {
                    strSubstring = str4;
                }
                if (str4.endsWith(".so")) {
                    strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf(".so"));
                }
                if (!WandTrick.LJII(c1757800vjb2.LIZ)) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(strSubstring);
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.b.reparo.co.loa6.SoLoader", "lo", "java/lang/Throwable", ProfileManager.VERSION);
                        throw new SoLoadException(String.format("System.loadLibrary(%s) failed", strSubstring), th4, 306);
                    }
                }
            }
            r17.LIZLLL();
            i++;
        }
        if (atomicInteger.get() == i) {
            c1g76.LIZLLL();
        }
    }

    public C1G74(C1G7F c1g7f, C1G8D c1g8d, C1G7Q c1g7q, InterfaceC459770Htk interfaceC459770Htk) {
        this.LIZLLL = c1g7f;
        this.LIZ = c1g8d;
        this.LIZIZ = new C2331291G7g(c1g7q);
        this.LIZJ = new C2331421G7t(c1g7q);
    }
}
