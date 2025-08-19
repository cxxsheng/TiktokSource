package X;

import com.bytedance.skity.graphics.Paint;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0XBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848740XBd implements ReadOnlyProperty<C848720XBb, Paint> {
    public final Function0<Integer> a;
    public Triple<C848590XAo<Paint>, Integer, Paint> b;

    public C848740XBd(Function0<Integer> keyProvider) {
        Intrinsics.checkNotNullParameter(keyProvider, "keyProvider");
        this.a = keyProvider;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final Paint getValue(C848720XBb thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        int iIntValue = this.a.invoke().intValue();
        C848590XAo<Paint> c848590XAo = thisRef.LJ;
        if (c848590XAo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("theme");
            c848590XAo = null;
        }
        Triple<C848590XAo<Paint>, Integer, Paint> triple = this.b;
        if (triple != null && Intrinsics.areEqual(triple.getFirst(), c848590XAo) && triple.getSecond().intValue() == iIntValue) {
            return triple.getThird();
        }
        Paint paintLIZ = c848590XAo.LIZ(iIntValue);
        this.b = new Triple<>(c848590XAo, Integer.valueOf(iIntValue), paintLIZ);
        return paintLIZ;
    }
}
