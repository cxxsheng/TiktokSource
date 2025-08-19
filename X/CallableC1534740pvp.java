package X;

import com.GlobalProxyLancet;
import java.util.concurrent.Callable;

/* renamed from: X.0pvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class CallableC1534740pvp implements Callable<Boolean> {
    public final String a;

    @Override // java.util.concurrent.Callable
    public final Boolean call() {
        boolean z;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(this.a);
            z = true;
        } catch (Exception unused) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public CallableC1534740pvp(String str) {
        this.a = str;
    }
}
