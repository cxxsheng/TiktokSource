package X;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* renamed from: X.0M50, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M50<T> implements C0X20 {
    public final /* synthetic */ Pair<KProperty1<T, Object>, Object> LIZ;
    public final /* synthetic */ Pair<KProperty1<T, Object>, Object> LIZIZ;
    public final /* synthetic */ Pair<KProperty1<T, Object>, Object> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0M50(Pair<? extends KProperty1<T, Object>, Object> pair, Pair<? extends KProperty1<T, Object>, Object> pair2, Pair<? extends KProperty1<T, Object>, Object> pair3) {
        this.LIZ = pair;
        this.LIZIZ = pair2;
        this.LIZJ = pair3;
    }

    @Override // X.C0X20
    public final boolean match(Object obj) {
        if (Intrinsics.areEqual(this.LIZ.getFirst().get(obj), this.LIZ.getSecond()) && Intrinsics.areEqual(this.LIZIZ.getFirst().get(obj), this.LIZIZ.getSecond()) && Intrinsics.areEqual(this.LIZJ.getFirst().get(obj), this.LIZJ.getSecond())) {
            return true;
        }
        return false;
    }
}
