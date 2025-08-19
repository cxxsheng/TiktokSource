package com.bytedance.android.live.room.api.messagewindow.constraint;

import X.C1624130sG0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CardConstraint {
    public static final /* synthetic */ int LJII = 0;
    public final int LIZ;
    public final int LIZIZ;
    public Position LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;

    public CardConstraint() {
        this(-2, -2);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Position {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Position[] $VALUES;
        public static final Position BottomRight;
        public static final Position CenterRight;
        public static final Position TopLeft;
        public static final Position TopRight;

        public static EnumEntries<Position> getEntries() {
            return $ENTRIES;
        }

        public static Position[] values() {
            return (Position[]) $VALUES.clone();
        }

        static {
            Position position = new Position("TopLeft", 0);
            TopLeft = position;
            Position position2 = new Position("TopRight", 1);
            TopRight = position2;
            Position position3 = new Position("BottomRight", 2);
            BottomRight = position3;
            Position position4 = new Position("CenterRight", 3);
            CenterRight = position4;
            Position[] positionArr = {position, position2, position3, position4};
            $VALUES = positionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(positionArr);
        }

        public static Position valueOf(String str) {
            return (Position) Enum.valueOf(Position.class, str);
        }

        public Position(String str, int i) {
        }
    }

    public final int hashCode() {
        return (((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI;
    }

    public final void LIZIZ(Position position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.LIZJ = position;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CardConstraint(CardConstraint constraint) {
        this(constraint.LIZ, constraint.LIZIZ);
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        this.LIZJ = constraint.LIZJ;
        this.LIZLLL = constraint.LIZLLL;
        this.LJ = constraint.LJ;
        this.LJFF = constraint.LJFF;
        this.LJI = constraint.LJI;
    }

    public final void LIZ(Function1 margin) {
        Intrinsics.checkNotNullParameter(margin, "margin");
        C1624130sG0 c1624130sG0 = new C1624130sG0();
        margin.invoke(c1624130sG0);
        Integer num = c1624130sG0.LIZ;
        if (num != null) {
            this.LJ = num.intValue();
        }
        Integer num2 = c1624130sG0.LIZIZ;
        if (num2 != null) {
            this.LJFF = num2.intValue();
        }
        Integer num3 = c1624130sG0.LIZJ;
        if (num3 != null) {
            this.LJI = num3.intValue();
        }
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(CardConstraint.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint");
        CardConstraint cardConstraint = (CardConstraint) obj;
        if (this.LIZ == cardConstraint.LIZ && this.LIZIZ == cardConstraint.LIZIZ && this.LIZJ == cardConstraint.LIZJ && this.LIZLLL == cardConstraint.LIZLLL && this.LJ == cardConstraint.LJ && this.LJFF == cardConstraint.LJFF && this.LJI == cardConstraint.LJI) {
            return true;
        }
        return false;
    }

    public CardConstraint(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = Position.BottomRight;
    }
}
