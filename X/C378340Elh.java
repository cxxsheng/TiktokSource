package X;

import com.ss.android.ugc.aweme.localize.storage.condition.CombinationOperator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Elh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378340Elh implements InterfaceC376690Ej2 {
    public final InterfaceC376690Ej2 LIZ;
    public final InterfaceC376690Ej2 LIZIZ;
    public final CombinationOperator LIZJ;

    public C378340Elh(AbstractC381060Eq5 left, InterfaceC376690Ej2 right, CombinationOperator operator) {
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(right, "right");
        Intrinsics.checkNotNullParameter(operator, "operator");
        this.LIZ = left;
        this.LIZIZ = right;
        this.LIZJ = operator;
    }
}
