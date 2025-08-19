package X;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* renamed from: X.0M4y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566850M4y<T> implements C0X20 {
    public final /* synthetic */ Pair<KProperty1<T, Object>, Object> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C566850M4y(Pair<? extends KProperty1<T, Object>, Object> pair) {
        this.LIZ = pair;
    }

    @Override // X.C0X20
    public final boolean match(Object obj) {
        return Intrinsics.areEqual(this.LIZ.getFirst().get(obj), this.LIZ.getSecond());
    }
}
