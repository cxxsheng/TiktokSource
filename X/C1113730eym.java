package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113730eym implements InterfaceC1113750eyo {
    public volatile boolean LIZ;

    @Override // X.InterfaceC1113750eyo
    public final void LIZ(String libName) {
        Intrinsics.checkNotNullParameter(libName, "libName");
        if (!this.LIZ) {
            synchronized (this) {
                if (!this.LIZ) {
                    SystemClock.uptimeMillis();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(libName);
                    this.LIZ = true;
                }
            }
        }
    }
}
