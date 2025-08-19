package X;

import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fdn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315641Fdn {
    public static final C2315641Fdn LIZ = new C2315641Fdn();
    public static InterfaceC2316051FeS LIZIZ = new InterfaceC2316051FeS() { // from class: X.1FeO
        @Override // X.InterfaceC2316051FeS
        public final void loadLibrary(String soName) {
            Intrinsics.checkNotNullParameter(soName, "soName");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(soName);
        }
    };
    public static final boolean LIZJ = true;
    public static volatile boolean LIZLLL;
    public static InterfaceC2314741FcL LJ;

    public final void LIZ() {
        if (LIZLLL) {
            return;
        }
        synchronized (this) {
            if (!LIZLLL) {
                if (LIZJ) {
                    LIZIZ.loadLibrary("newep");
                }
                LIZLLL = true;
            }
        }
    }
}
