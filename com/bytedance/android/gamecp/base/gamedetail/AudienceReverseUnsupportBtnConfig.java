package com.bytedance.android.gamecp.base.gamedetail;

import X.C121R;
import X.C197275120g;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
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
public final class AudienceReverseUnsupportBtnConfig implements ReverseBtnConfig {
    public final Location LIZ;
    public final BtnUIStyle LIZIZ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Drawable LJFF(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return null;
    }

    public static class BtnUIStyle {
        public final Function1<Location, Integer> LIZ;
        public final Function1<Location, Integer> LIZIZ;
        public final Function0<Integer> LIZJ;
        public final Function1<Location, Integer> LIZLLL;
        public final Function1<Location, Integer> LJ;
        public final Function1<Location, Pair<Integer, Integer>> LJFF;
        public final Function1<Location, Pair<Integer, Integer>> LJI;
        public final Function1<Location, Float> LJII;
        public final Function1<Location, Pair<Integer, Integer>> LJIIIIZZ;
        public final Function1<Location, Integer> LJIIIZ;
        public final Function1<Location, Pair<Integer, Integer>> LJIIJ;

        public BtnUIStyle() {
            this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }

        public Function1<Location, Integer> LIZ() {
            return this.LIZ;
        }

        public Function1<Location, Integer> LIZIZ() {
            return this.LIZIZ;
        }

        public Function1<Location, Pair<Integer, Integer>> LIZJ() {
            return this.LJIIIIZZ;
        }

        public Function1<Location, Pair<Integer, Integer>> LIZLLL() {
            return this.LJI;
        }

        public Function1<Location, Float> LJ() {
            return this.LJII;
        }

        public Function1<Location, Integer> LJFF() {
            return this.LJIIIZ;
        }

        public Function1<Location, Pair<Integer, Integer>> LJI() {
            return this.LJIIJ;
        }

        public Function1<Location, Integer> LJII() {
            return this.LIZLLL;
        }

        public Function1<Location, Integer> LJIIIIZZ() {
            return this.LJ;
        }

        public BtnUIStyle(Function1 getBackground, Function1 getColor, Function0 getTypeface, Function1 getTextSizeDp, Function1 getTextWeight, Function1 getBackgroundAnimColor, Function1 getStrokeAnimColor, Function1 getStrokeWidth, Function1 getMainTextAnimColor, Function1 getSubColor, Function1 getSubTextAnimColor, int i, DefaultConstructorMarker defaultConstructorMarker) {
            getBackground = (i & 1) != 0 ? AFLambdaS397S0000000_39.get$arr$(52) : getBackground;
            getColor = (i & 2) != 0 ? AFLambdaS397S0000000_39.get$arr$(53) : getColor;
            getTypeface = (i & 4) != 0 ? AFLambdaS323S0000000_25.get$arr$(11) : getTypeface;
            getTextSizeDp = (i & 8) != 0 ? AFLambdaS397S0000000_39.get$arr$(54) : getTextSizeDp;
            getTextWeight = (i & 16) != 0 ? AFLambdaS397S0000000_39.get$arr$(55) : getTextWeight;
            getBackgroundAnimColor = (i & 32) != 0 ? AFLambdaS397S0000000_39.get$arr$(56) : getBackgroundAnimColor;
            getStrokeAnimColor = (i & 64) != 0 ? AFLambdaS397S0000000_39.get$arr$(57) : getStrokeAnimColor;
            getStrokeWidth = (i & 128) != 0 ? AFLambdaS397S0000000_39.get$arr$(58) : getStrokeWidth;
            getMainTextAnimColor = (i & 256) != 0 ? AFLambdaS397S0000000_39.get$arr$(59) : getMainTextAnimColor;
            getSubColor = (i & 512) != 0 ? AFLambdaS397S0000000_39.get$arr$(50) : getSubColor;
            getSubTextAnimColor = (i & 1024) != 0 ? AFLambdaS397S0000000_39.get$arr$(51) : getSubTextAnimColor;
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

    public static class BtnUIStyleV2 extends BtnUIStyle {
        public final Function1<Location, Integer> LJIIJJI;
        public final Function1<Location, Integer> LJIIL;
        public final Function1<Location, Integer> LJIILIIL;
        public final Function1<Location, Integer> LJIILJJIL;
        public final Function1<Location, Integer> LJIILL;

        public BtnUIStyleV2() {
            this(null, null, null, null, null, 31, null);
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig.BtnUIStyle
        public final Function1<Location, Integer> LIZ() {
            return this.LJIIJJI;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig.BtnUIStyle
        public final Function1<Location, Integer> LIZIZ() {
            return this.LJIIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig.BtnUIStyle
        public final Function1<Location, Integer> LJFF() {
            return this.LJIILIIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig.BtnUIStyle
        public final Function1<Location, Integer> LJII() {
            return this.LJIILJJIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig.BtnUIStyle
        public final Function1<Location, Integer> LJIIIIZZ() {
            return this.LJIILL;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BtnUIStyleV2(Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, int i, DefaultConstructorMarker defaultConstructorMarker) {
            super(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
            AFLambdaS397S0000000_39 getBackground = function1;
            AFLambdaS397S0000000_39 getTextWeight = function15;
            AFLambdaS397S0000000_39 getTextSizeDp = function14;
            AFLambdaS397S0000000_39 getSubColor = function13;
            AFLambdaS397S0000000_39 getColor = function12;
            getBackground = (i & 1) != 0 ? AFLambdaS397S0000000_39.get$arr$(60) : getBackground;
            getColor = (i & 2) != 0 ? AFLambdaS397S0000000_39.get$arr$(61) : getColor;
            getSubColor = (i & 4) != 0 ? AFLambdaS397S0000000_39.get$arr$(62) : getSubColor;
            getTextSizeDp = (i & 8) != 0 ? AFLambdaS397S0000000_39.get$arr$(63) : getTextSizeDp;
            getTextWeight = (i & 16) != 0 ? AFLambdaS397S0000000_39.get$arr$(64) : getTextWeight;
            Intrinsics.checkNotNullParameter(getBackground, "getBackground");
            Intrinsics.checkNotNullParameter(getColor, "getColor");
            Intrinsics.checkNotNullParameter(getSubColor, "getSubColor");
            Intrinsics.checkNotNullParameter(getTextSizeDp, "getTextSizeDp");
            Intrinsics.checkNotNullParameter(getTextWeight, "getTextWeight");
            this.LJIIJJI = getBackground;
            this.LJIIL = getColor;
            this.LJIILIIL = getSubColor;
            this.LJIILJJIL = getTextSizeDp;
            this.LJIILL = getTextWeight;
        }
    }

    public static final class BtnUIStyleV3 extends BtnUIStyle {
        public final Function1<Location, Integer> LJIIJJI;
        public final Function1<Location, Integer> LJIIL;
        public final Function1<Location, Integer> LJIILIIL;
        public final Function1<Location, Integer> LJIILJJIL;
        public final Function1<Location, Integer> LJIILL;

        public BtnUIStyleV3() {
            this(null, null, null, null, null, 31, null);
        }

        public final Object[] LJIIIZ() {
            return new Object[]{this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BtnUIStyleV3) {
                return CheckNpe.checkEqual(((BtnUIStyleV3) obj).LJIIIZ(), LJIIIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LJIIIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("AudienceReverseUnsupportBtnConfig$BtnUIStyleV3:%s,%s,%s,%s,%s", LJIIIZ());
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig.BtnUIStyle
        public final Function1<Location, Integer> LIZ() {
            return this.LJIIJJI;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig.BtnUIStyle
        public final Function1<Location, Integer> LIZIZ() {
            return this.LJIIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig.BtnUIStyle
        public final Function1<Location, Integer> LJFF() {
            return this.LJIILIIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig.BtnUIStyle
        public final Function1<Location, Integer> LJII() {
            return this.LJIILJJIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig.BtnUIStyle
        public final Function1<Location, Integer> LJIIIIZZ() {
            return this.LJIILL;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BtnUIStyleV3(Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, int i, DefaultConstructorMarker defaultConstructorMarker) {
            super(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
            AFLambdaS397S0000000_39 getBackground = function1;
            AFLambdaS397S0000000_39 getTextWeight = function15;
            AFLambdaS397S0000000_39 getTextSizeDp = function14;
            AFLambdaS397S0000000_39 getSubColor = function13;
            AFLambdaS397S0000000_39 getColor = function12;
            getBackground = (i & 1) != 0 ? AFLambdaS397S0000000_39.get$arr$(65) : getBackground;
            getColor = (i & 2) != 0 ? AFLambdaS397S0000000_39.get$arr$(66) : getColor;
            getSubColor = (i & 4) != 0 ? AFLambdaS397S0000000_39.get$arr$(67) : getSubColor;
            getTextSizeDp = (i & 8) != 0 ? AFLambdaS397S0000000_39.get$arr$(68) : getTextSizeDp;
            getTextWeight = (i & 16) != 0 ? AFLambdaS397S0000000_39.get$arr$(69) : getTextWeight;
            Intrinsics.checkNotNullParameter(getBackground, "getBackground");
            Intrinsics.checkNotNullParameter(getColor, "getColor");
            Intrinsics.checkNotNullParameter(getSubColor, "getSubColor");
            Intrinsics.checkNotNullParameter(getTextSizeDp, "getTextSizeDp");
            Intrinsics.checkNotNullParameter(getTextWeight, "getTextWeight");
            this.LJIIJJI = getBackground;
            this.LJIIL = getColor;
            this.LJIILIIL = getSubColor;
            this.LJIILJJIL = getTextSizeDp;
            this.LJIILL = getTextWeight;
        }
    }

    public static final class BtnUIStyleV4 extends BtnUIStyleV2 {
        public final Function1<Location, Pair<Integer, Integer>> LJIILLIIL;
        public final Function1<Location, Float> LJIIZILJ;
        public final Function1<Location, Pair<Integer, Integer>> LJIJ;
        public final Function1<Location, Pair<Integer, Integer>> LJIJI;

        public BtnUIStyleV4() {
            this(null, null, null, null, 15, null);
        }

        public final Object[] LJIIIZ() {
            return new Object[]{this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BtnUIStyleV4) {
                return CheckNpe.checkEqual(((BtnUIStyleV4) obj).LJIIIZ(), LJIIIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LJIIIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("AudienceReverseUnsupportBtnConfig$BtnUIStyleV4:%s,%s,%s,%s", LJIIIZ());
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig.BtnUIStyle
        public final Function1<Location, Pair<Integer, Integer>> LIZJ() {
            return this.LJIJ;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig.BtnUIStyle
        public final Function1<Location, Pair<Integer, Integer>> LIZLLL() {
            return this.LJIILLIIL;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig.BtnUIStyle
        public final Function1<Location, Float> LJ() {
            return this.LJIIZILJ;
        }

        @Override // com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig.BtnUIStyle
        public final Function1<Location, Pair<Integer, Integer>> LJI() {
            return this.LJIJI;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BtnUIStyleV4(Function1 getStrokeAnimColor, Function1 getStrokeWidth, Function1 getMainTextAnimColor, Function1 getSubTextAnimColor, int i, DefaultConstructorMarker defaultConstructorMarker) {
            super(null, null, null, null, null, 31, null);
            getStrokeAnimColor = (i & 1) != 0 ? AFLambdaS397S0000000_39.get$arr$(70) : getStrokeAnimColor;
            getStrokeWidth = (i & 2) != 0 ? AFLambdaS397S0000000_39.get$arr$(71) : getStrokeWidth;
            getMainTextAnimColor = (i & 4) != 0 ? AFLambdaS397S0000000_39.get$arr$(72) : getMainTextAnimColor;
            getSubTextAnimColor = (i & 8) != 0 ? AFLambdaS397S0000000_39.get$arr$(73) : getSubTextAnimColor;
            Intrinsics.checkNotNullParameter(getStrokeAnimColor, "getStrokeAnimColor");
            Intrinsics.checkNotNullParameter(getStrokeWidth, "getStrokeWidth");
            Intrinsics.checkNotNullParameter(getMainTextAnimColor, "getMainTextAnimColor");
            Intrinsics.checkNotNullParameter(getSubTextAnimColor, "getSubTextAnimColor");
            this.LJIILLIIL = getStrokeAnimColor;
            this.LJIIZILJ = getStrokeWidth;
            this.LJIJ = getMainTextAnimColor;
            this.LJIJI = getSubTextAnimColor;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Location {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Location[] $VALUES;
        public static final Location ANCHOR_DETAIL;
        public static final Location AUDIENCE_DETAIL_BTN;
        public static final Location AUDIENCE_DETAIL_TITLE_BAR;
        public static final Location CARD;

        public static EnumEntries<Location> getEntries() {
            return $ENTRIES;
        }

        public static Location[] values() {
            return (Location[]) $VALUES.clone();
        }

        static {
            Location location = new Location("CARD", 0);
            CARD = location;
            Location location2 = new Location("AUDIENCE_DETAIL_TITLE_BAR", 1);
            AUDIENCE_DETAIL_TITLE_BAR = location2;
            Location location3 = new Location("AUDIENCE_DETAIL_BTN", 2);
            AUDIENCE_DETAIL_BTN = location3;
            Location location4 = new Location("ANCHOR_DETAIL", 3);
            ANCHOR_DETAIL = location4;
            Location[] locationArr = {location, location2, location3, location4};
            $VALUES = locationArr;
            $ENTRIES = EnumEntriesKt.enumEntries(locationArr);
        }

        public static Location valueOf(String str) {
            return (Location) Enum.valueOf(Location.class, str);
        }

        public Location(String str, int i) {
        }
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final int LIZ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LIZIZ().invoke(this.LIZ).intValue();
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final int LIZIZ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LIZJ.invoke().intValue();
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Integer LIZJ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LJIIIIZZ().invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Integer LJ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LJII().invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Drawable getBackground(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return C197275120g.LIZIZ(this.LIZIZ.LIZ().invoke(this.LIZ).intValue());
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Pair<Integer, Integer> getBackgroundAnimColor(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LJFF.invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Pair<Integer, Integer> getMainTextAnimColor(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LIZJ().invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Pair<Integer, Integer> getStrokeAnimColor(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LIZLLL().invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final float getStrokeWidth(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LJ().invoke(this.LIZ).floatValue();
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Integer getSubColor(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LJFF().invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final Pair<Integer, Integer> getSubTextAnimColor(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LIZIZ.LJI().invoke(this.LIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig
    public final String LIZLLL(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        int i = C121R.LIZ[this.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                return "安卓暂不支持预约";
            }
            return "暂不支持";
        }
        return "查看";
    }

    public AudienceReverseUnsupportBtnConfig(Location location, BtnUIStyle uiConfig) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        this.LIZ = location;
        this.LIZIZ = uiConfig;
    }
}
