package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F61, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F61 {
    public final Keva LIZ;

    public C1F61(String cacheId) {
        Intrinsics.checkNotNullParameter(cacheId, "cacheId");
        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(cacheId, 1);
    }

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Keva keva = this.LIZ;
        if (keva != null) {
            keva.storeString(key, value);
        }
    }
}
