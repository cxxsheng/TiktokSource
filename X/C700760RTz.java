package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0RTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700760RTz implements C0RU0 {
    public final /* synthetic */ Function1<Integer, Unit> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C700760RTz(Function1<? super Integer, Unit> function1) {
        this.LIZ = function1;
    }

    @Override // X.C0RU0
    public final void onResult(int i) {
        this.LIZ.invoke(Integer.valueOf(i));
    }
}
