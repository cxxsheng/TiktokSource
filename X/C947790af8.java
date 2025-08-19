package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0af8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947790af8 {
    public final Function0<Boolean> LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Function0<Boolean> LIZJ;

    public C947790af8(Function0<Boolean> isLastOne, Function0<Boolean> isHide, Function0<Boolean> hideAllHistory) {
        Intrinsics.checkNotNullParameter(isLastOne, "isLastOne");
        Intrinsics.checkNotNullParameter(isHide, "isHide");
        Intrinsics.checkNotNullParameter(hideAllHistory, "hideAllHistory");
        this.LIZ = isLastOne;
        this.LIZIZ = isHide;
        this.LIZJ = hideAllHistory;
    }
}
