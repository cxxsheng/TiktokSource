package X;

import com.relax.relaxframework.CSSModifierProperty;
import com.relax.relaxframework.ModifierEngine;
import com.relax.relaxframework.ModifierValuePattern;
import com.relax.relaxframework.ModifierValue_Position;
import com.relax.relaxframework.PositionOffset_Type___;
import com.relax.relaxframework.RelaxInstance;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0afM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947930afM extends C948810agm {
    public C947930afM() {
        int i = this.LIZ;
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getRendererFunction().LJJJIL(i);
    }

    public final void LIZIZ() {
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.Position.getValue());
        C948450agC c948450agC = new C948450agC(ModifierValue_Position.Absolute.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.ENUM;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948450agC, modifierValuePattern);
    }

    public final void LJFF() {
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.Position.getValue());
        C948450agC c948450agC = new C948450agC(ModifierValue_Position.Fixed.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.ENUM;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948450agC, modifierValuePattern);
    }

    public final void LJI() {
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.Position.getValue());
        C948450agC c948450agC = new C948450agC(ModifierValue_Position.Relative.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.ENUM;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948450agC, modifierValuePattern);
    }

    public final void LIZJ(C947990afS offset) {
        Intrinsics.checkNotNullParameter(offset, "offset");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.Position.getValue());
        C948450agC c948450agC = new C948450agC(ModifierValue_Position.Absolute.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.ENUM;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948450agC, modifierValuePattern);
        LJII(offset);
    }

    public final void LIZLLL(C948100afd offset) {
        Intrinsics.checkNotNullParameter(offset, "offset");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.Position.getValue());
        C948450agC c948450agC = new C948450agC(ModifierValue_Position.Absolute.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.ENUM;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948450agC, modifierValuePattern);
        PositionOffset_Type___ positionOffset_Type___ = offset.LIZ;
        PositionOffset_Type___ positionOffset_Type___2 = PositionOffset_Type___.TopLeft;
        if (positionOffset_Type___ != positionOffset_Type___2 && positionOffset_Type___ != PositionOffset_Type___.TopRight) {
            LJIIIIZZ(new C948250afs(CSSModifierProperty.Bottom.getValue()), offset.LIZIZ);
        } else {
            LJIIIIZZ(new C948250afs(CSSModifierProperty.Top.getValue()), offset.LIZIZ);
        }
        PositionOffset_Type___ positionOffset_Type___3 = offset.LIZ;
        if (positionOffset_Type___3 != positionOffset_Type___2 && positionOffset_Type___3 != PositionOffset_Type___.BottomLeft) {
            LJIIIIZZ(new C948250afs(CSSModifierProperty.Right.getValue()), offset.LIZJ);
        } else {
            LJIIIIZZ(new C948250afs(CSSModifierProperty.Left.getValue()), offset.LIZJ);
        }
    }

    public final void LJ(C948010afU offset) {
        Intrinsics.checkNotNullParameter(offset, "offset");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.Position.getValue());
        C948450agC c948450agC = new C948450agC(ModifierValue_Position.Absolute.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.ENUM;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i, c948250afs, c948450agC, modifierValuePattern);
        PositionOffset_Type___ positionOffset_Type___ = offset.LIZ;
        PositionOffset_Type___ positionOffset_Type___2 = PositionOffset_Type___.TopLeft;
        if (positionOffset_Type___ != positionOffset_Type___2 && positionOffset_Type___ != PositionOffset_Type___.TopRight) {
            LJIIIZ(new C948250afs(CSSModifierProperty.Bottom.getValue()), offset.LIZIZ);
        } else {
            LJIIIZ(new C948250afs(CSSModifierProperty.Top.getValue()), offset.LIZIZ);
        }
        PositionOffset_Type___ positionOffset_Type___3 = offset.LIZ;
        if (positionOffset_Type___3 != positionOffset_Type___2 && positionOffset_Type___3 != PositionOffset_Type___.BottomLeft) {
            LJIIIIZZ(new C948250afs(CSSModifierProperty.Right.getValue()), offset.LIZJ);
        } else {
            LJIIIIZZ(new C948250afs(CSSModifierProperty.Left.getValue()), offset.LIZJ);
        }
    }

    public final void LJII(C947990afS c947990afS) {
        PositionOffset_Type___ positionOffset_Type___ = c947990afS.LIZ;
        PositionOffset_Type___ positionOffset_Type___2 = PositionOffset_Type___.TopLeft;
        if (positionOffset_Type___ != positionOffset_Type___2 && positionOffset_Type___ != PositionOffset_Type___.TopRight) {
            LJIIIZ(new C948250afs(CSSModifierProperty.Bottom.getValue()), c947990afS.LIZIZ);
        } else {
            LJIIIZ(new C948250afs(CSSModifierProperty.Top.getValue()), c947990afS.LIZIZ);
        }
        PositionOffset_Type___ positionOffset_Type___3 = c947990afS.LIZ;
        if (positionOffset_Type___3 != positionOffset_Type___2 && positionOffset_Type___3 != PositionOffset_Type___.BottomLeft) {
            LJIIIZ(new C948250afs(CSSModifierProperty.Right.getValue()), c947990afS.LIZJ);
        } else {
            LJIIIZ(new C948250afs(CSSModifierProperty.Left.getValue()), c947990afS.LIZJ);
        }
    }

    public final void LJIIIZ(C948250afs c948250afs, C948290afw c948290afw) {
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = this.LIZ;
        companion.getClass();
        ModifierEngine.Companion.LIZIZ(i, c948250afs, c948290afw);
    }

    public final void LJIIIIZZ(C948250afs c948250afs, int i) {
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i2 = this.LIZ;
        C948450agC c948450agC = new C948450agC(i);
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.PX;
        companion.getClass();
        ModifierEngine.Companion.LIZ(i2, c948250afs, c948450agC, modifierValuePattern);
    }
}
