package com.bytedance.android.gamecp.base.gamedetail;

import X.C197274120f;
import X.C197275120g;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ttm.player.MediaPlayer;
import java.util.Objects;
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
public final class AudienceReserveSmallBtnConfig implements ReverseBtnConfig {
    public final State LIZ;
    public final BtnUIStyle LIZIZ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Drawable LJFF(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return null;
    }

    public static class BtnUIStyle {
        public final Function1<State, Integer> LIZ;
        public final Function1<State, Integer> LIZIZ;
        public final Function0<Integer> LIZJ;
        public final Function1<State, Pair<Integer, Integer>> LIZLLL;
        public final Function1<State, Float> LJ;
        public final Function1<State, Pair<Integer, Integer>> LJFF;
        public final Function1<State, Pair<Integer, Integer>> LJI;
        public final Function1<State, Integer> LJII;
        public final Function1<State, Pair<Integer, Integer>> LJIIIIZZ;

        public BtnUIStyle() {
            this(null, null, null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, null);
        }

        public Function1<State, Integer> LIZ() {
            return this.LIZ;
        }

        public Function1<State, Pair<Integer, Integer>> LIZIZ() {
            return this.LIZLLL;
        }

        public Function1<State, Integer> LIZJ() {
            return this.LIZIZ;
        }

        public Function1<State, Pair<Integer, Integer>> LIZLLL() {
            return this.LJI;
        }

        public Function1<State, Integer> LJ() {
            return this.LJII;
        }

        public Function1<State, Pair<Integer, Integer>> LJFF() {
            return this.LJIIIIZZ;
        }

        public BtnUIStyle(Function1 getBackground, Function1 getColor, Function0 getTypeface, Function1 getBackgroundAnimColor, Function1 getStrokeWidth, Function1 getStrokeAnimColor, Function1 getMainTextAnimColor, Function1 getSubColor, Function1 getSubTextAnimColor, int i, DefaultConstructorMarker defaultConstructorMarker) {
            getBackground = (i & 1) != 0 ? AFLambdaS397S0000000_39.get$arr$(5) : getBackground;
            getColor = (i & 2) != 0 ? AFLambdaS397S0000000_39.get$arr$(6) : getColor;
            getTypeface = (i & 4) != 0 ? AFLambdaS323S0000000_25.get$arr$(9) : getTypeface;
            getBackgroundAnimColor = (i & 8) != 0 ? AFLambdaS397S0000000_39.get$arr$(7) : getBackgroundAnimColor;
            getStrokeWidth = (i & 16) != 0 ? AFLambdaS397S0000000_39.get$arr$(8) : getStrokeWidth;
            getStrokeAnimColor = (i & 32) != 0 ? AFLambdaS397S0000000_39.get$arr$(9) : getStrokeAnimColor;
            getMainTextAnimColor = (i & 64) != 0 ? AFLambdaS397S0000000_39.get$arr$(10) : getMainTextAnimColor;
            getSubColor = (i & 128) != 0 ? AFLambdaS397S0000000_39.get$arr$(11) : getSubColor;
            getSubTextAnimColor = (i & 256) != 0 ? AFLambdaS397S0000000_39.get$arr$(12) : getSubTextAnimColor;
            Intrinsics.checkNotNullParameter(getBackground, "getBackground");
            Intrinsics.checkNotNullParameter(getColor, "getColor");
            Intrinsics.checkNotNullParameter(getTypeface, "getTypeface");
            Intrinsics.checkNotNullParameter(getBackgroundAnimColor, "getBackgroundAnimColor");
            Intrinsics.checkNotNullParameter(getStrokeWidth, "getStrokeWidth");
            Intrinsics.checkNotNullParameter(getStrokeAnimColor, "getStrokeAnimColor");
            Intrinsics.checkNotNullParameter(getMainTextAnimColor, "getMainTextAnimColor");
            Intrinsics.checkNotNullParameter(getSubColor, "getSubColor");
            Intrinsics.checkNotNullParameter(getSubTextAnimColor, "getSubTextAnimColor");
            this.LIZ = getBackground;
            this.LIZIZ = getColor;
            this.LIZJ = getTypeface;
            this.LIZLLL = getBackgroundAnimColor;
            this.LJ = getStrokeWidth;
            this.LJFF = getStrokeAnimColor;
            this.LJI = getMainTextAnimColor;
            this.LJII = getSubColor;
            this.LJIIIIZZ = getSubTextAnimColor;
        }
    }

    public static class BtnUIStyleV2 extends BtnUIStyle {
        public final Function1<State, Integer> LJIIIZ;
        public final Function1<State, Integer> LJIIJ;
        public final Function1<State, Integer> LJIIJJI;

        public BtnUIStyleV2() {
            this(null, null, null, 7, null);
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReserveSmallBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LIZ() {
            return this.LJIIIZ;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReserveSmallBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LIZJ() {
            return this.LJIIJ;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReserveSmallBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LJ() {
            return this.LJIIJJI;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BtnUIStyleV2(Function1 getBackground, Function1 getColor, Function1 getSubColor, int i, DefaultConstructorMarker defaultConstructorMarker) {
            super(null, null, null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, null);
            getBackground = (i & 1) != 0 ? AFLambdaS397S0000000_39.get$arr$(13) : getBackground;
            getColor = (i & 2) != 0 ? AFLambdaS397S0000000_39.get$arr$(14) : getColor;
            getSubColor = (i & 4) != 0 ? AFLambdaS397S0000000_39.get$arr$(15) : getSubColor;
            Intrinsics.checkNotNullParameter(getBackground, "getBackground");
            Intrinsics.checkNotNullParameter(getColor, "getColor");
            Intrinsics.checkNotNullParameter(getSubColor, "getSubColor");
            this.LJIIIZ = getBackground;
            this.LJIIJ = getColor;
            this.LJIIJJI = getSubColor;
        }
    }

    public static final class BtnUIStyleV3 extends BtnUIStyle {
        public final Function1<State, Integer> LJIIIZ;
        public final Function1<State, Integer> LJIIJ;
        public final Function1<State, Integer> LJIIJJI;

        public BtnUIStyleV3() {
            this(null, null, null, 7, null);
        }

        public final Object[] LJI() {
            return new Object[]{this.LJIIIZ, this.LJIIJ, this.LJIIJJI};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BtnUIStyleV3) {
                return CheckNpe.checkEqual(((BtnUIStyleV3) obj).LJI(), LJI());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LJI());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("AudienceReserveSmallBtnConfig$BtnUIStyleV3:%s,%s,%s", LJI());
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReserveSmallBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LIZ() {
            return this.LJIIIZ;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReserveSmallBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LIZJ() {
            return this.LJIIJ;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReserveSmallBtnConfig.BtnUIStyle
        public final Function1<State, Integer> LJ() {
            return this.LJIIJJI;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BtnUIStyleV3(Function1 getBackground, Function1 getColor, Function1 getSubColor, int i, DefaultConstructorMarker defaultConstructorMarker) {
            super(null, null, null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, null);
            getBackground = (i & 1) != 0 ? AFLambdaS397S0000000_39.get$arr$(16) : getBackground;
            getColor = (i & 2) != 0 ? AFLambdaS397S0000000_39.get$arr$(17) : getColor;
            getSubColor = (i & 4) != 0 ? AFLambdaS397S0000000_39.get$arr$(18) : getSubColor;
            Intrinsics.checkNotNullParameter(getBackground, "getBackground");
            Intrinsics.checkNotNullParameter(getColor, "getColor");
            Intrinsics.checkNotNullParameter(getSubColor, "getSubColor");
            this.LJIIIZ = getBackground;
            this.LJIIJ = getColor;
            this.LJIIJJI = getSubColor;
        }
    }

    public static final class BtnUIStyleV4 extends BtnUIStyleV2 {
        public final Function1<State, Pair<Integer, Integer>> LJIIL;
        public final Function1<State, Pair<Integer, Integer>> LJIILIIL;
        public final Function1<State, Pair<Integer, Integer>> LJIILJJIL;

        public BtnUIStyleV4() {
            this(null, null, null, 7, null);
        }

        public final Object[] LJI() {
            return new Object[]{this.LJIIL, this.LJIILIIL, this.LJIILJJIL};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BtnUIStyleV4) {
                return CheckNpe.checkEqual(((BtnUIStyleV4) obj).LJI(), LJI());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LJI());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("AudienceReserveSmallBtnConfig$BtnUIStyleV4:%s,%s,%s", LJI());
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReserveSmallBtnConfig.BtnUIStyle
        public final Function1<State, Pair<Integer, Integer>> LIZIZ() {
            return this.LJIIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReserveSmallBtnConfig.BtnUIStyle
        public final Function1<State, Pair<Integer, Integer>> LIZLLL() {
            return this.LJIILIIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReserveSmallBtnConfig.BtnUIStyle
        public final Function1<State, Pair<Integer, Integer>> LJFF() {
            return this.LJIILJJIL;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BtnUIStyleV4(Function1 getBackgroundAnimColor, Function1 getMainTextAnimColor, Function1 getSubTextAnimColor, int i, DefaultConstructorMarker defaultConstructorMarker) {
            super(null, null, null, 7, null);
            getBackgroundAnimColor = (i & 1) != 0 ? AFLambdaS397S0000000_39.get$arr$(19) : getBackgroundAnimColor;
            getMainTextAnimColor = (i & 2) != 0 ? AFLambdaS397S0000000_39.get$arr$(20) : getMainTextAnimColor;
            getSubTextAnimColor = (i & 4) != 0 ? AFLambdaS397S0000000_39.get$arr$(21) : getSubTextAnimColor;
            Intrinsics.checkNotNullParameter(getBackgroundAnimColor, "getBackgroundAnimColor");
            Intrinsics.checkNotNullParameter(getMainTextAnimColor, "getMainTextAnimColor");
            Intrinsics.checkNotNullParameter(getSubTextAnimColor, "getSubTextAnimColor");
            this.LJIIL = getBackgroundAnimColor;
            this.LJIILIIL = getMainTextAnimColor;
            this.LJIILJJIL = getSubTextAnimColor;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State CANCEL_RESERVE;
        public static final State RESERVE;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("RESERVE", 0);
            RESERVE = state;
            State state2 = new State("CANCEL_RESERVE", 1);
            CANCEL_RESERVE = state2;
            State[] stateArr = {state, state2};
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
    public final Integer LIZJ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return null;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Integer LJ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return null;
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
        return this.LIZIZ.LJFF.invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final float getStrokeWidth(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LJ.invoke(this.LIZ).floatValue();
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
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        int i = C197274120f.LIZ[this.LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
                if (appContext != null && (string2 = appContext.getString(R.string.__res_0x7f11345b)) != null) {
                    return string2;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            Context appContext2 = HostProxy.getHostService().getHostContext().getAppContext();
            if (appContext2 != null && (string = appContext2.getString(R.string.__res_0x7f1135c5)) != null) {
                return string;
            }
        }
        return "";
    }

    public AudienceReserveSmallBtnConfig(State state, BtnUIStyle uiConfig) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        this.LIZ = state;
        this.LIZIZ = uiConfig;
    }
}
