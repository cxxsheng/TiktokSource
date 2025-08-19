package X;

import com.relax.relaxframework.CSSModifierProperty;
import com.relax.relaxframework.ModifierEngine;
import com.relax.relaxframework.ModifierValuePattern;
import com.relax.relaxframework.ModifierValue_FlexAlign;
import com.relax.relaxframework.RelaxInstance;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0afB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947820afB extends C948810agm {
    public C947820afB() {
        int i = this.LIZ;
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LJIIJ(i);
    }

    public final void LIZJ(int i) {
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i2 = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.FlexGrow.getValue());
        C948450agC c948450agC = new C948450agC(i);
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.NUMBER;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i2, c948250afs, c948450agC, modifierValuePattern);
    }

    public final void LIZLLL(int i) {
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i2 = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.FlexShrink.getValue());
        C948450agC c948450agC = new C948450agC(i);
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.NUMBER;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i2, c948250afs, c948450agC, modifierValuePattern);
    }

    public final void LIZIZ(ModifierValue_FlexAlign value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.AlignSelf.getValue());
        C948450agC c948450agC = new C948450agC(value.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.ENUM;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948450agC, modifierValuePattern);
    }
}
