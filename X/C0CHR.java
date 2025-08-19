package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CHR, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0CHR implements C0CHV {
    public C0CHS a;

    public final C0CHS LIZ() {
        C0CHS c0chs = this.a;
        if (c0chs != null) {
            return c0chs;
        }
        Intrinsics.throwUninitializedPropertyAccessException("proxy");
        return null;
    }

    public final void LJ() {
        C315210CHc c315210CHcLIZJ = LIZJ(LIZ().LJJLJ());
        if (c315210CHcLIZJ.LIZ) {
            LIZ().LJIIIZ(c315210CHcLIZJ);
        }
    }

    public final C0CHR LIZLLL(C0CHS proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.a = proxy;
        return this;
    }

    @Override // X.C0CHV
    public C315210CHc LIZJ(List<C0CI6> oldMergeDataList) {
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        return new C315210CHc(false, oldMergeDataList, null);
    }
}
