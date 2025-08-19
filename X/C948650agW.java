package X;

import com.relax.relaxframework.ModifierValuePattern;
import com.relax.relaxframework.ModifierValue_AnimationProperty;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0agW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948650agW {
    public final ArrayList<Object[]> LIZ = C948920agx.LJIIJJI(new Object[0][]);
    public final ArrayList<InterfaceC948200afn> LIZIZ = C948920agx.LJIIJJI(new InterfaceC948200afn[0]);
    public final ArrayList<InterfaceC949670aiA> LIZJ = C948920agx.LJIIJJI(new InterfaceC949670aiA[0]);

    public final void LIZIZ(InterfaceC948200afn value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ArrayList<InterfaceC948200afn> arrayList = this.LIZIZ;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transformValues");
            arrayList = null;
        }
        C948920agx.LJIIJ(value, arrayList);
    }

    public final void LIZ(C948470agE value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ArrayList<Object[]> arrayList = this.LIZ;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("numInterpolations");
            arrayList = null;
        }
        C948920agx.LJIIJ(new Object[]{Integer.valueOf(ModifierValue_AnimationProperty.Opacity.getValue()), Double.valueOf(value.LIZ()), ModifierValuePattern.NUMBER}, arrayList);
    }
}
