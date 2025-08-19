package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751810TUi {
    public final String LIZ;

    public C751810TUi(String subTag) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.LIZ = subTag;
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1783510wP4 c1783510wP4 = C0TTX.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('-');
        sb.append(msg);
        c1783510wP4.LJ(StringBuilderCache.release(sb));
    }

    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1783510wP4 c1783510wP4 = C0TTX.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('-');
        sb.append(msg);
        c1783510wP4.LJIIJ(StringBuilderCache.release(sb));
    }
}
