package com.bytedance.android.gamecp.base.gamedetail;

import X.AnonymousClass1216;
import X.C197275120g;
import X.C197290120v;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AudienceReverseBtnConfig implements ReverseBtnConfig {
    public final State LIZ;
    public final BtnUIStyle LIZIZ;

    public static class BtnUIStyle {
        public final Function1<State, Integer> LIZ;
        public final Function1<State, Integer> LIZIZ;
        public final Function0<Integer> LIZJ;
        public final Function1<State, Integer> LIZLLL;
        public final Function1<State, Integer> LJ;
        public final Function1<State, Pair<Integer, Integer>> LJFF;
        public final Function1<State, Pair<Integer, Integer>> LJI;
        public final Function1<State, Float> LJII;
        public final Function1<State, Pair<Integer, Integer>> LJIIIIZZ;
        public final Function1<State, Integer> LJIIIZ;
        public final Function1<State, Pair<Integer, Integer>> LJIIJ;

        public BtnUIStyle() {
            this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }

        public Function1<State, Integer> LIZ() {
            return this.LIZ;
        }

        public Function1<State, Pair<Integer, Integer>> LIZIZ() {
            return this.LJFF;
        }

        public Function1<State, Integer> LIZJ() {
            return this.LIZIZ;
        }

        public Function1<State, Pair<Integer, Integer>> LIZLLL() {
            return this.LJIIIIZZ;
        }

        public Function1<State, Integer> LJ() {
            return this.LJIIIZ;
        }

        public Function1<State, Pair<Integer, Integer>> LJFF() {
            return this.LJIIJ;
        }

        public Function1<State, Integer> LJI() {
            return this.LIZLLL;
        }

        public Function1<State, Integer> LJII() {
            return this.LJ;
        }

        public BtnUIStyle(Function1 getBackground, Function1 getColor, Function0 getTypeface, Function1 getTextSizeDp, Function1 getTextWeight, Function1 getBackgroundAnimColor, Function1 getStrokeAnimColor, Function1 getStrokeWidth, Function1 getMainTextAnimColor, Function1 getSubColor, Function1 getSubTextAnimColor, int i, DefaultConstructorMarker defaultConstructorMarker) {
            getBackground = (i & 1) != 0 ? AFLambdaS397S0000000_39.get$arr$(24) : getBackground;
            getColor = (i & 2) != 0 ? AFLambdaS397S0000000_39.get$arr$(25) : getColor;
            getTypeface = (i & 4) != 0 ? AFLambdaS323S0000000_25.get$arr$(10) : getTypeface;
            getTextSizeDp = (i & 8) != 0 ? AFLambdaS397S0000000_39.get$arr$(26) : getTextSizeDp;
            getTextWeight = (i & 16) != 0 ? AFLambdaS397S0000000_39.get$arr$(27) : getTextWeight;
            getBackgroundAnimColor = (i & 32) != 0 ? AFLambdaS397S0000000_39.get$arr$(28) : getBackgroundAnimColor;
            getStrokeAnimColor = (i & 64) != 0 ? AFLambdaS397S0000000_39.get$arr$(29) : getStrokeAnimColor;
            getStrokeWidth = (i & 128) != 0 ? AFLambdaS397S0000000_39.get$arr$(30) : getStrokeWidth;
            getMainTextAnimColor = (i & 256) != 0 ? AFLambdaS397S0000000_39.get$arr$(31) : getMainTextAnimColor;
            getSubColor = (i & 512) != 0 ? AFLambdaS397S0000000_39.get$arr$(22) : getSubColor;
            getSubTextAnimColor = (i & 1024) != 0 ? AFLambdaS397S0000000_39.get$arr$(23) : getSubTextAnimColor;
            Intrinsics.checkNotNullParameter(getBackground, "getBackground");
            Intrinsics.checkNotNullParameter(getColor, "getColor");
            Intrinsics.checkNotNullParameter(getTypeface, "getTypeface");
            Intrinsics.checkNotNullParameter(getTextSizeDp, "getTextSizeDp");
            Intrinsics.checkNotNullParameter(getTextWeight, "getTextWeight");
            Intrinsics.checkNotNullParameter(getBackgroundAnimColor, "getBackgroundAnimColor");
            Intrinsics.checkNotNullParameter(getStrokeAnimColor, "getStrokeAnimColor");
            Intrinsics.checkNotNullParameter(getStrokeWidth, "getStrokeWidth");
            Intrinsics.checkNotNullParameter(getMainTextAnimColor, "getMainTextAnimColor");
            Intrinsics.checkNotNullParameter(getSubColor, "getSubColor");
            Intrinsics.checkNotNullParameter(getSubTextAnimColor, "getSubTextAnimColor");
            this.LIZ = getBackground;
            this.LIZIZ = getColor;
            this.LIZJ = getTypeface;
            this.LIZLLL = getTextSizeDp;
            this.LJ = getTextWeight;
            this.LJFF = getBackgroundAnimColor;
            this.LJI = getStrokeAnimColor;
            this.LJII = getStrokeWidth;
            this.LJIIIIZZ = getMainTextAnimColor;
            this.LJIIIZ = getSubColor;
            this.LJIIJ = getSubTextAnimColor;
        }
    }

    public static class BtnUIStyleCorner8V2 extends C197290120v {
        public final Function1<State, Integer> LJIIL;
        public final Function1<State, Integer> LJIILIIL;
        public final Function1<State, Integer> LJIILJJIL;

        public BtnUIStyleCorner8V2() {
            this(null, null, null, 7, null);
        }

        @Override // X.C197290120v, com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LIZ() {
            return this.LJIIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LIZJ() {
            return this.LJIILIIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LJ() {
            return this.LJIILJJIL;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BtnUIStyleCorner8V2(Function1 getBackground, Function1 getColor, Function1 getSubColor, int i, DefaultConstructorMarker defaultConstructorMarker) {
            super(null);
            getBackground = (i & 1) != 0 ? AFLambdaS397S0000000_39.get$arr$(33) : getBackground;
            getColor = (i & 2) != 0 ? AFLambdaS397S0000000_39.get$arr$(34) : getColor;
            getSubColor = (i & 4) != 0 ? AFLambdaS397S0000000_39.get$arr$(35) : getSubColor;
            Intrinsics.checkNotNullParameter(getBackground, "getBackground");
            Intrinsics.checkNotNullParameter(getColor, "getColor");
            Intrinsics.checkNotNullParameter(getSubColor, "getSubColor");
            this.LJIIL = getBackground;
            this.LJIILIIL = getColor;
            this.LJIILJJIL = getSubColor;
        }
    }

    public static final class BtnUIStyleCorner8V3 extends C197290120v {
        public final Function1<State, Integer> LJIIL;
        public final Function1<State, Integer> LJIILIIL;
        public final Function1<State, Integer> LJIILJJIL;

        public BtnUIStyleCorner8V3() {
            this(null, null, null, 7, null);
        }

        @Override // X.C197290120v, com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LIZ() {
            return this.LJIIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LIZJ() {
            return this.LJIILIIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LJ() {
            return this.LJIILJJIL;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BtnUIStyleCorner8V3(Function1 getBackground, Function1 getColor, Function1 getSubColor, int i, DefaultConstructorMarker defaultConstructorMarker) {
            super(null);
            getBackground = (i & 1) != 0 ? AFLambdaS397S0000000_39.get$arr$(36) : getBackground;
            getColor = (i & 2) != 0 ? AFLambdaS397S0000000_39.get$arr$(37) : getColor;
            getSubColor = (i & 4) != 0 ? AFLambdaS397S0000000_39.get$arr$(38) : getSubColor;
            Intrinsics.checkNotNullParameter(getBackground, "getBackground");
            Intrinsics.checkNotNullParameter(getColor, "getColor");
            Intrinsics.checkNotNullParameter(getSubColor, "getSubColor");
            this.LJIIL = getBackground;
            this.LJIILIIL = getColor;
            this.LJIILJJIL = getSubColor;
        }
    }

    public static class BtnUIStyleCorner8V4 extends BtnUIStyleCorner8V2 {
        public final Function1<State, Pair<Integer, Integer>> LJIILL;
        public final Function1<State, Pair<Integer, Integer>> LJIILLIIL;
        public final Function1<State, Pair<Integer, Integer>> LJIIZILJ;

        public BtnUIStyleCorner8V4() {
            this(null, null, null, 7, null);
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
        public final Function1<State, Pair<Integer, Integer>> LIZIZ() {
            return this.LJIILL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
        public final Function1<State, Pair<Integer, Integer>> LIZLLL() {
            return this.LJIILLIIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
        public final Function1<State, Pair<Integer, Integer>> LJFF() {
            return this.LJIIZILJ;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BtnUIStyleCorner8V4(Function1 getBackgroundAnimColor, Function1 getMainTextAnimColor, Function1 getSubTextAnimColor, int i, DefaultConstructorMarker defaultConstructorMarker) {
            super(null, null, null, 7, null);
            getBackgroundAnimColor = (i & 1) != 0 ? AFLambdaS397S0000000_39.get$arr$(39) : getBackgroundAnimColor;
            getMainTextAnimColor = (i & 2) != 0 ? AFLambdaS397S0000000_39.get$arr$(40) : getMainTextAnimColor;
            getSubTextAnimColor = (i & 4) != 0 ? AFLambdaS397S0000000_39.get$arr$(41) : getSubTextAnimColor;
            Intrinsics.checkNotNullParameter(getBackgroundAnimColor, "getBackgroundAnimColor");
            Intrinsics.checkNotNullParameter(getMainTextAnimColor, "getMainTextAnimColor");
            Intrinsics.checkNotNullParameter(getSubTextAnimColor, "getSubTextAnimColor");
            this.LJIILL = getBackgroundAnimColor;
            this.LJIILLIIL = getMainTextAnimColor;
            this.LJIIZILJ = getSubTextAnimColor;
        }
    }

    public static final class BtnUIStyleV3 extends BtnUIStyle {
        public final Function1<State, Integer> LJIIJJI;
        public final Function1<State, Integer> LJIIL;
        public final Function1<State, Integer> LJIILIIL;
        public final Function1<State, Integer> LJIILJJIL;

        public BtnUIStyleV3() {
            this(null, null, null, null, 15, null);
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LIZ() {
            return this.LJIIJJI;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LIZJ() {
            return this.LJIIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LJI() {
            return this.LJIILIIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LJII() {
            return this.LJIILJJIL;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BtnUIStyleV3(Function1 function1, Function1 function12, Function1 function13, Function1 function14, int i, DefaultConstructorMarker defaultConstructorMarker) {
            super(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
            AFLambdaS397S0000000_39 getBackground = function1;
            AFLambdaS397S0000000_39 getTextWeight = function14;
            AFLambdaS397S0000000_39 getTextSizeDp = function13;
            AFLambdaS397S0000000_39 getColor = function12;
            getBackground = (i & 1) != 0 ? AFLambdaS397S0000000_39.get$arr$(46) : getBackground;
            getColor = (i & 2) != 0 ? AFLambdaS397S0000000_39.get$arr$(47) : getColor;
            getTextSizeDp = (i & 4) != 0 ? AFLambdaS397S0000000_39.get$arr$(48) : getTextSizeDp;
            getTextWeight = (i & 8) != 0 ? AFLambdaS397S0000000_39.get$arr$(49) : getTextWeight;
            Intrinsics.checkNotNullParameter(getBackground, "getBackground");
            Intrinsics.checkNotNullParameter(getColor, "getColor");
            Intrinsics.checkNotNullParameter(getTextSizeDp, "getTextSizeDp");
            Intrinsics.checkNotNullParameter(getTextWeight, "getTextWeight");
            this.LJIIJJI = getBackground;
            this.LJIIL = getColor;
            this.LJIILIIL = getTextSizeDp;
            this.LJIILJJIL = getTextWeight;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State CANCEL_RESERVE;
        public static final State CANCEL_RESERVE_CARD;
        public static final State IMMEDIATE_RESERVE;
        public static final State IMMEDIATE_RESERVE_HAS_PACKAGE;
        public static final State RESERVE;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("IMMEDIATE_RESERVE", 0);
            IMMEDIATE_RESERVE = state;
            State state2 = new State("IMMEDIATE_RESERVE_HAS_PACKAGE", 1);
            IMMEDIATE_RESERVE_HAS_PACKAGE = state2;
            State state3 = new State("CANCEL_RESERVE", 2);
            CANCEL_RESERVE = state3;
            State state4 = new State("CANCEL_RESERVE_CARD", 3);
            CANCEL_RESERVE_CARD = state4;
            State state5 = new State("RESERVE", 4);
            RESERVE = state5;
            State[] stateArr = {state, state2, state3, state4, state5};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final int LIZ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return C197275120g.LIZ(this.LIZIZ.LIZJ().invoke(this.LIZ).intValue());
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final int LIZIZ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LIZJ.invoke().intValue();
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Integer LIZJ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LJII().invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Integer LJ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LJI().invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Drawable LJFF(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (AnonymousClass1216.LIZ[this.LIZ.ordinal()] == 2) {
            return C197275120g.LIZIZ(R.drawable.__res_0x7f082231);
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Drawable getBackground(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return C197275120g.LIZIZ(this.LIZIZ.LIZ().invoke(this.LIZ).intValue());
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Pair<Integer, Integer> getBackgroundAnimColor(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LIZIZ().invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Pair<Integer, Integer> getMainTextAnimColor(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LIZLLL().invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Pair<Integer, Integer> getStrokeAnimColor(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LJI.invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final float getStrokeWidth(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LJII.invoke(this.LIZ).floatValue();
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Integer getSubColor(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LJ().invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Pair<Integer, Integer> getSubTextAnimColor(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LJFF().invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final String LIZLLL(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        int i = AnonymousClass1216.LIZ[this.LIZ.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3 || i == 4) {
                return "已预约";
            }
            if (i == 5) {
                return "预约";
            }
            throw new NoWhenBranchMatchedException();
        }
        return "立即预约";
    }

    public AudienceReverseBtnConfig(State state, BtnUIStyle uiConfig) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        this.LIZ = state;
        this.LIZIZ = uiConfig;
    }
}
