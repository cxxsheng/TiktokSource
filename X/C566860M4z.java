package X;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* renamed from: X.0M4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566860M4z<T> implements C0X20 {
    public final /* synthetic */ Pair<KProperty1<T, Object>, Object> LIZ;
    public final /* synthetic */ Pair<KProperty1<T, Object>, Object> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C566860M4z(Pair<? extends KProperty1<T, Object>, Object> pair, Pair<? extends KProperty1<T, Object>, Object> pair2) {
        this.LIZ = pair;
        this.LIZIZ = pair2;
    }

    @Override // X.C0X20
    public final boolean match(Object obj) {
        if (Intrinsics.areEqual(this.LIZ.getFirst().get(obj), this.LIZ.getSecond()) && Intrinsics.areEqual(this.LIZIZ.getFirst().get(obj), this.LIZIZ.getSecond())) {
            return true;
        }
        return false;
    }
}
