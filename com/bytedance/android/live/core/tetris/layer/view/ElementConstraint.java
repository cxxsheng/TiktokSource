package com.bytedance.android.live.core.tetris.layer.view;

import X.C06I6;
import X.C1621630sBy;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ElementConstraint {
    public static final ElementConstraint LJIILIIL = new ElementConstraint(-2.0f, -2.0f);
    public float LIZ;
    public float LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public final List<Rule> LJIIJJI;
    public float LJIIL;

    public ElementConstraint() {
        this(0.0f, 3);
    }

    public static final class Anchor {
        public final ElementType LIZ;
        public final boolean LIZIZ;
        public final boolean LIZJ;

        public final ElementType getAnchorType() {
            return this.LIZ;
        }

        public final boolean isParent() {
            return this.LIZIZ;
        }

        public final boolean isUnset() {
            return this.LIZJ;
        }

        public final int hashCode() {
            return Objects.hash(this.LIZ);
        }

        public final String toString() {
            return CheckNpe.toStringFormat("ElementConstraint$Anchor:%s", this.LIZ);
        }

        public Anchor(ElementType anchorType) {
            Intrinsics.checkNotNullParameter(anchorType, "anchorType");
            this.LIZ = anchorType;
            ElementType elementType = ElementType.LIZJ;
            this.LIZIZ = Intrinsics.areEqual(anchorType, ElementType.LIZLLL);
            this.LIZJ = Intrinsics.areEqual(anchorType, ElementType.LJ);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Anchor)) {
                return false;
            }
            return CheckNpe.checkEqual(new Object[]{((Anchor) obj).LIZ}, new Object[]{this.LIZ});
        }
    }

    public static final class Rule {
        public final int LIZ;
        public final Anchor LIZIZ;
        public final int LIZJ;
        public float LIZLLL;
        public final int LJ;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Rule) {
                return CheckNpe.checkEqual(((Rule) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("ElementConstraint$Rule:%s,%s,%s,%s,%s", LIZ());
        }

        public final Anchor getAnchor() {
            return this.LIZIZ;
        }

        public Rule(int i, Anchor anchor, int i2, float f, int i3, int i4) {
            f = (i4 & 8) != 0 ? 0.0f : f;
            i3 = (i4 & 16) != 0 ? 0 : i3;
            Intrinsics.checkNotNullParameter(anchor, "anchor");
            this.LIZ = i;
            this.LIZIZ = anchor;
            this.LIZJ = i2;
            this.LIZLLL = f;
            this.LJ = i3;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Side {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Side[] $VALUES;
        public static final Side BOTTOM;
        public static final Side LEFT;
        public static final Side RIGHT;
        public static final Side TOP;
        public final int value;

        public static EnumEntries<Side> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Side[] values() {
            return (Side[]) $VALUES.clone();
        }

        static {
            Side side = new Side("LEFT", 0, 1);
            LEFT = side;
            Side side2 = new Side("RIGHT", 1, 2);
            RIGHT = side2;
            Side side3 = new Side("TOP", 2, 3);
            TOP = side3;
            Side side4 = new Side("BOTTOM", 3, 4);
            BOTTOM = side4;
            Side[] sideArr = {side, side2, side3, side4};
            $VALUES = sideArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sideArr);
        }

        public static Side valueOf(String str) {
            return (Side) Enum.valueOf(Side.class, str);
        }

        public Side(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final List<Rule> getRuleList() {
        return this.LJIIJJI;
    }

    public final void setLeftPadding(float f) {
        this.LJ = f;
    }

    public final void setRightPadding(float f) {
        this.LJFF = f;
    }

    public final void setTranslateX(float f) {
        this.LJIIL = f;
    }

    public final void LJIIJ(Function1 init) {
        Intrinsics.checkNotNullParameter(init, "init");
        C06I6 c06i6 = new C06I6();
        init.invoke(c06i6);
        this.LIZ = c06i6.LIZ;
        this.LIZJ = c06i6.LIZJ;
        this.LIZIZ = c06i6.LIZIZ;
        this.LIZLLL = c06i6.LIZLLL;
    }

    public ElementConstraint(int i, int i2) {
        this(0.0f, 0.0f);
        this.LIZJ = i;
        this.LIZLLL = i2;
    }

    public final void LIZ(ElementType anchor, Function1 function1) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Side side = Side.BOTTOM;
        LIZLLL(side, anchor, side, function1);
    }

    public final void LIZIZ(ElementType anchor, Function1 function1) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        LIZLLL(Side.BOTTOM, anchor, Side.TOP, function1);
    }

    public final void LJI(ElementType anchor, Function1 function1) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Side side = Side.LEFT;
        LIZLLL(side, anchor, side, function1);
    }

    public final void LJII(ElementType anchor, Function1 function1) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        LIZLLL(Side.LEFT, anchor, Side.RIGHT, function1);
    }

    public final void LJIIIIZZ(ElementType anchor, Function1 function1) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        LIZLLL(Side.RIGHT, anchor, Side.LEFT, function1);
    }

    public final void LJIIIZ(ElementType anchor, Function1 function1) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Side side = Side.RIGHT;
        LIZLLL(side, anchor, side, function1);
    }

    public final void LJIIJJI(ElementType anchor, Function1 function1) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        LIZLLL(Side.TOP, anchor, Side.BOTTOM, function1);
    }

    public final void LJIIL(ElementType anchor, Function1 function1) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Side side = Side.TOP;
        LIZLLL(side, anchor, side, function1);
    }

    public /* synthetic */ ElementConstraint(float f, int i) {
        this((i & 1) != 0 ? -2.0f : f, (i & 2) == 0 ? 0.0f : -2.0f);
    }

    public ElementConstraint(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LJIIJ = -1;
        this.LJIIJJI = new ArrayList();
    }

    public final void LJ(Side startSide, Side parentSide, float f) {
        Intrinsics.checkNotNullParameter(startSide, "startSide");
        Intrinsics.checkNotNullParameter(parentSide, "parentSide");
        LIZJ(startSide, ElementType.LIZLLL, parentSide, f);
    }

    @Deprecated(message = "建议使用诸如 leftToLeft 之类的调用", replaceWith = @ReplaceWith(expression = "leftToLeft,leftToRight...", imports = {}))
    public final void LJFF(Side startSide, Side parentSide, int i) {
        Intrinsics.checkNotNullParameter(startSide, "startSide");
        Intrinsics.checkNotNullParameter(parentSide, "parentSide");
        ((ArrayList) this.LJIIJJI).add(new Rule(startSide.getValue(), new Anchor(ElementType.LIZLLL), parentSide.getValue(), 0.0f, i, 8));
    }

    public final void LIZJ(Side startSide, ElementType anchorType, Side endSide, float f) {
        Intrinsics.checkNotNullParameter(startSide, "startSide");
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        Intrinsics.checkNotNullParameter(endSide, "endSide");
        ((ArrayList) this.LJIIJJI).add(new Rule(startSide.getValue(), new Anchor(anchorType), endSide.getValue(), f, 0, 16));
    }

    public final void LIZLLL(Side side, ElementType elementType, Side side2, Function1 function1) {
        Rule rule = new Rule(side.getValue(), new Anchor(elementType), side2.getValue(), 0.0f, 0, 24);
        if (function1 != null) {
            function1.invoke(rule);
        }
        ((ArrayList) this.LJIIJJI).add(rule);
    }

    public final ElementConstraint padding(float f, float f2, float f3, float f4) {
        if (f != 0.0f) {
            this.LJ = C1621630sBy.LIZJ(f);
        }
        if (f2 != 0.0f) {
            this.LJFF = C1621630sBy.LIZJ(f2);
        }
        if (f3 != 0.0f) {
            this.LJI = C1621630sBy.LIZJ(f3);
        }
        if (f4 != 0.0f) {
            this.LJII = C1621630sBy.LIZJ(f4);
        }
        return this;
    }
}
