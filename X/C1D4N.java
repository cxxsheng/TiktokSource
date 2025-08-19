package X;

import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "FamiliarTabDotResult.build()", imports = {""}))
/* renamed from: X.1D4N, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D4N {
    public final InterfaceC2254111D4k LIZ;
    public List<? extends InterfaceC2254121D4l> LIZIZ;
    public C2254091D4i LIZJ;

    public C1D4N(C1D4R baseData) {
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        this.LIZ = baseData;
        this.LIZJ = new C2254091D4i(false);
    }
}
