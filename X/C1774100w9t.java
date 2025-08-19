package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.player.TTPlayerConfiger;
import com.ss.ttm.vcshared.VCBaseKitLoader;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0w9t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774100w9t {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static String LIZJ;
    public static int LIZLLL;
    public static String LJ;

    static {
        new InterfaceC1774120w9v() { // from class: X.0w9u
        };
        LIZ = false;
        LIZIZ = false;
        LIZJ = null;
        LIZLLL = 0;
        LJ = "";
    }

    public static final synchronized void LIZ() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        try {
            if (LIZLLL == 0) {
                LIZLLL = TTPlayerConfiger.getValue(13, 0) / 1000;
            }
            VCBaseKitLoader.loadLibrary();
            if (LIZLLL == 2925) {
                z = true;
            } else {
                z = false;
            }
            if (TTPlayerConfiger.getValue(3, false)) {
                if (!z) {
                    if (!TTPlayerConfiger.getValue(30, false)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("c++_shared");
                    }
                    if (!TTPlayerConfiger.getValue(28, false)) {
                        LIZJ("ttcrypto");
                        LIZJ("ttboringssl");
                    }
                    LIZJ("ByteVC1_dec");
                    LIZJ("byteVC2dec");
                    LIZJ("ttffmpeg");
                }
                if (TTPlayerConfiger.getValue(29, false)) {
                    if (!LIZJ("ttmplayerbeta")) {
                        if (!LIZJ("ttmplayer")) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        LIZIZ = z10;
                    } else {
                        LJ = "ttmplayerbeta";
                    }
                } else if (TTPlayerConfiger.getValue(76, false)) {
                    if (!LIZJ("ttmplayerpgo")) {
                        if (!LIZJ("ttmplayer")) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        LIZIZ = z9;
                    } else {
                        LJ = "ttmplayerpgo";
                    }
                } else if (!LIZJ("ttmplayer")) {
                    LIZIZ = true;
                }
                if (!LIZIZ && LJ.isEmpty()) {
                    LJ = "ttmplayer";
                }
                if (!LIZIZ) {
                    LIZIZ(new ArrayList(Arrays.asList("ttmpaflns")), true);
                    if (TTPlayerConfiger.getValue(83, true)) {
                        LIZIZ(new ArrayList(Arrays.asList("ttmpaflna")), true);
                    }
                    if (TTPlayerConfiger.getValue(78, false)) {
                        LIZIZ(new ArrayList(Arrays.asList("ttmaudioprocess")), true);
                    }
                }
            } else {
                ArrayList arrayList = new ArrayList();
                if (!z) {
                    if (!TTPlayerConfiger.getValue(30, false)) {
                        arrayList.add("c++_shared");
                    }
                    if (!TTPlayerConfiger.getValue(28, false)) {
                        arrayList.add("ttcrypto");
                        arrayList.add("ttboringssl");
                    }
                    arrayList.add("ByteVC1_dec");
                    arrayList.add("byteVC2dec");
                    arrayList.add("ttffmpeg");
                }
                if (TTPlayerConfiger.getValue(29, false)) {
                    if (!LIZIZ(arrayList, false)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    LIZIZ = z6;
                    if (!z6) {
                        arrayList.clear();
                        arrayList.add("ttmplayerbeta");
                        if (!LIZIZ(arrayList, true)) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        LIZIZ = z7;
                        if (z7) {
                            arrayList.clear();
                            arrayList.add("ttmplayer");
                            if (!LIZIZ(arrayList, true)) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            LIZIZ = z8;
                        } else {
                            LJ = "ttmplayerbeta";
                        }
                    }
                } else if (TTPlayerConfiger.getValue(76, false)) {
                    if (!LIZIZ(arrayList, false)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    LIZIZ = z3;
                    if (!z3) {
                        arrayList.clear();
                        arrayList.add("ttmplayerpgo");
                        if (!LIZIZ(arrayList, true)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        LIZIZ = z4;
                        if (!z4) {
                            LJ = "ttmplayerpgo";
                        } else {
                            arrayList.clear();
                            arrayList.add("ttmplayer");
                            if (!LIZIZ(arrayList, true)) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            LIZIZ = z5;
                        }
                    }
                } else {
                    arrayList.add("ttmplayer");
                    if (!LIZIZ(arrayList, false)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    LIZIZ = z2;
                }
                if (!LIZIZ && LJ.isEmpty()) {
                    LJ = "ttmplayer";
                }
                if (!LIZIZ) {
                    LIZIZ(new ArrayList(Arrays.asList("ttmpaflns")), true);
                    if (TTPlayerConfiger.getValue(83, true)) {
                        LIZIZ(new ArrayList(Arrays.asList("ttmpaflna")), true);
                    }
                    if (TTPlayerConfiger.getValue(78, false)) {
                        LIZIZ(new ArrayList(Arrays.asList("ttmaudioprocess")), true);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.TTPlayerLibLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            LIZIZ = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load default library error.");
            sb.append(th.toString());
            LIZJ = StringBuilderCache.release(sb);
        }
    }

    public static boolean LIZJ(String str) {
        String playerLibraryPath;
        try {
            TTPlayerConfiger.setLibraryName(O.C("lib", str, ".so"));
            TTPlayerConfiger.checkDebugTTPlayerLib();
            playerLibraryPath = TTPlayerConfiger.getPlayerLibraryPath();
            if (playerLibraryPath != null) {
                if (!new File(playerLibraryPath).exists()) {
                    playerLibraryPath = null;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(playerLibraryPath);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.TTPlayerLibLoader", "loadPlayerlibrary", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            LIZJ = O.C("load path library error.", th.toString());
            playerLibraryPath = null;
        }
        if (playerLibraryPath == null) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                LIZIZ(arrayList, true);
                LIZJ = null;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.ttm2.pl.TTPlayerLibLoader", "loadPlayerlibrary", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return true;
    }

    public static boolean LIZIZ(List<String> list, boolean z) {
        boolean z2 = true;
        boolean z3 = LIZ;
        if ((!z) & z3) {
            return z3;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary((String) it.next());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.TTPlayerLibLoader$DefaultLibraryLoader", "onLoadNativeLibs", "java/lang/Throwable", ProfileManager.VERSION);
                LIZJ = th.getMessage();
                z2 = false;
            }
        }
        LIZ = z2;
        return z2;
    }
}
