package X;

import com.GlobalProxyLancet;
import com.facebook.common.logging.FLog;
import com.facebook.soloader.SoLoader;

/* renamed from: X.0z3T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885440z3T {
    public static final Class<?> LIZ = C1885440z3T.class;
    public static InterfaceC1278430jGQ LIZIZ;
    public static volatile boolean LIZJ;

    public static void LIZ(String str) {
        if (LIZJ) {
            try {
                InterfaceC1278430jGQ interfaceC1278430jGQ = LIZIZ;
                if (interfaceC1278430jGQ != null) {
                    interfaceC1278430jGQ.loadLibrary(str);
                    return;
                } else {
                    SoLoader.loadLibrary(str);
                    return;
                }
            } catch (Throwable th) {
                FLog.w(LIZ, th, "loadLibrary fail", new Object[0]);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
    }
}
