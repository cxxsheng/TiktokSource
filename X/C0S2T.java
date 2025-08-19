package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S2T, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S2T implements C0S2R {
    public final Keva LIZ;

    public C0S2T(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(repoName, 1);
    }

    @Override // X.C0S2R
    public final int LIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            return this.LIZ.getInt(str, -1);
        }
        return this.LIZ.getInt(key, -1);
    }

    @Override // X.C0S2R
    public final void LIZIZ(int i, String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            this.LIZ.storeInt(str, i);
        } else {
            this.LIZ.storeInt(key, i);
        }
    }
}
