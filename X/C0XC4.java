package X;

import android.graphics.Paint;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0XC4, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XC4 implements ReadOnlyProperty<C0XC3, Paint> {
    public final Function0<C848590XAo<Paint>> a;
    public final Function0<Integer> b;
    public Triple<C848590XAo<Paint>, Integer, ? extends Paint> c;

    public C0XC4(Function0<C848590XAo<Paint>> forceThemeProvider, Function0<Integer> keyProvider) {
        Intrinsics.checkNotNullParameter(forceThemeProvider, "forceThemeProvider");
        Intrinsics.checkNotNullParameter(keyProvider, "keyProvider");
        this.a = forceThemeProvider;
        this.b = keyProvider;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final Paint getValue(C0XC3 thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        int iIntValue = this.b.invoke().intValue();
        C848590XAo<Paint> c848590XAoInvoke = this.a.invoke();
        if (c848590XAoInvoke == null && (c848590XAoInvoke = thisRef.LJ) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("theme");
            c848590XAoInvoke = null;
        }
        Triple<C848590XAo<Paint>, Integer, ? extends Paint> triple = this.c;
        if (triple != null && Intrinsics.areEqual(triple.getFirst(), c848590XAoInvoke) && triple.getSecond().intValue() == iIntValue) {
            return triple.getThird();
        }
        Paint paintLIZ = c848590XAoInvoke.LIZ(iIntValue);
        this.c = new Triple<>(c848590XAoInvoke, Integer.valueOf(iIntValue), paintLIZ);
        return paintLIZ;
    }
}
