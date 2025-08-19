package X;

import com.relax.relaxframework.CSSModifierProperty;
import com.relax.relaxframework.ModifierEngine;
import com.relax.relaxframework.ModifierValuePattern;
import com.relax.relaxframework.ModifierValue_Color;
import com.relax.relaxframework.ModifierValue_FontStyle;
import com.relax.relaxframework.ModifierValue_FontWeight;
import com.relax.relaxframework.ModifierValue_TextAlign;
import com.relax.relaxframework.ModifierValue_TextDecorationLine;
import com.relax.relaxframework.ModifierValue_TextDecorationStyle;
import com.relax.relaxframework.ModifierValue_TextOverflow;
import com.relax.relaxframework.ModifierValue_WhiteSpace;
import com.relax.relaxframework.RelaxInstance;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0afI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947890afI extends C948810agm {
    public C947890afI() {
        int i = this.LIZ;
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LJJJ(i);
    }

    public final void LIZIZ(C948470agE value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.Color.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.NUMBER;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, value, modifierValuePattern);
    }

    public final void LJ(C948470agE value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.FontSize.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.PX;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, value, modifierValuePattern);
    }

    public final void LJFF(C948290afw value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.FontSize.getValue());
        companion.getClass();
        ModifierEngine.Companion.LIZIZ(i, c948250afs, value);
    }

    public final void LJI(Function0 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.FontSize.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.PX;
        companion.getClass();
        ModifierEngine.Companion.LIZLLL(i, c948250afs, value, modifierValuePattern);
    }

    public final void LJIIIZ(C948290afw value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.LineHeight.getValue());
        companion.getClass();
        ModifierEngine.Companion.LIZIZ(i, c948250afs, value);
    }

    public final void LIZJ(ModifierValue_Color value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.Color.getValue());
        C948470agE c948470agE = new C948470agE(value.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.NUMBER;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948470agE, modifierValuePattern);
    }

    public final void LIZLLL(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        int value2 = CSSModifierProperty.FontFamily.getValue();
        new C948250afs(value2);
        companion.getClass();
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LJJL(i, value2, value);
    }

    public final void LJII(ModifierValue_FontStyle value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.FontStyle.getValue());
        C948450agC c948450agC = new C948450agC(value.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.ENUM;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948450agC, modifierValuePattern);
    }

    public final void LJIIIIZZ(ModifierValue_FontWeight value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.FontWeight.getValue());
        C948450agC c948450agC = new C948450agC(value.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.ENUM;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948450agC, modifierValuePattern);
    }

    public final void LJIIJ(ModifierValue_TextAlign value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.TextAlign.getValue());
        C948450agC c948450agC = new C948450agC(value.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.ENUM;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948450agC, modifierValuePattern);
    }

    public final void LJIIL(ModifierValue_TextOverflow value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.TextOverflow.getValue());
        C948450agC c948450agC = new C948450agC(value.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.ENUM;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948450agC, modifierValuePattern);
    }

    public final void LJIILIIL(ModifierValue_WhiteSpace value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.WhiteSpace.getValue());
        C948450agC c948450agC = new C948450agC(value.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.ENUM;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948450agC, modifierValuePattern);
    }

    public final void LJIIJJI(ModifierValue_TextDecorationLine line) {
        Intrinsics.checkNotNullParameter(line, "line");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948450agC c948450agC = new C948450agC(line.getValue());
        C948470agE c948470agE = new C948470agE(0L);
        C948450agC c948450agC2 = new C948450agC(ModifierValue_TextDecorationStyle.Solid.getValue());
        companion.getClass();
        double dLIZ = c948450agC.LIZ();
        double dLIZ2 = c948450agC2.LIZ();
        long jLIZIZ = c948470agE.LIZIZ();
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LJJLI(i, dLIZ, dLIZ2, jLIZIZ);
    }
}
