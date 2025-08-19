package X;

import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pSM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516470pSM {
    public static final C1516470pSM LIZ = new C1516470pSM();

    public final String LIZ(String repoName, String key) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        return HostServiceUtilsKt.LJJJJZ().getString(repoName, key, null);
    }

    public final void LIZIZ(String repoName, String key, String value) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        HostServiceUtilsKt.LJJJJZ().LIZJ(repoName, key, value);
    }
}
