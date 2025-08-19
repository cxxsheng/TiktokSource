package X;

import com.relax.relaxframework.CSSModifierProperty;
import com.relax.relaxframework.ModifierEngine;
import com.relax.relaxframework.ModifierValuePattern;
import com.relax.relaxframework.ModifierValue_LinearLayoutGravity;
import com.relax.relaxframework.RelaxInstance;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947670aew extends C948810agm {
    public C947670aew() {
        int i = this.LIZ;
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LJJIFFI(i);
    }

    public final void LIZIZ(ModifierValue_LinearLayoutGravity value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.LinearLayoutGravity.getValue());
        C948450agC c948450agC = new C948450agC(value.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.ENUM;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948450agC, modifierValuePattern);
    }
}
