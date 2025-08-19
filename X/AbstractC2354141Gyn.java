package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gyn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2354141Gyn<Input, Output> {
    public final String LIZ;
    public AbstractC2354141Gyn<Input, Output> LIZIZ;

    public abstract void LIZ(Input input, Function1<? super Output, Unit> function1);

    public AbstractC2354141Gyn() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.LIZ = simpleName;
    }
}
