package com.bytedance.android.annie.scheme.vo.refactor;

import X.C1538530q1w;
import X.C18DA;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.annie.scheme.convert.HybridTypeNew;
import com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.PopupHybridParamVoNew;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class PopupHybridParamVoNew extends FragmentParamVoNew {
    public static final Parcelable.Creator<PopupHybridParamVoNew> CREATOR = new Parcelable.Creator<PopupHybridParamVoNew>() { // from class: X.0q20
        @Override // android.os.Parcelable.Creator
        public final PopupHybridParamVoNew[] newArray(int i) {
            return new PopupHybridParamVoNew[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PopupHybridParamVoNew createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            int i8 = parcel.readInt();
            int i9 = parcel.readInt();
            int i10 = parcel.readInt();
            int i11 = parcel.readInt();
            int i12 = parcel.readInt();
            int i13 = parcel.readInt();
            int i14 = parcel.readInt();
            int i15 = parcel.readInt();
            int i16 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (parcel.readInt() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            int i17 = parcel.readInt();
            int i18 = parcel.readInt();
            int i19 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (parcel.readInt() != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i20 = parcel.readInt();
            int i21 = parcel.readInt();
            int i22 = parcel.readInt();
            String string = parcel.readString();
            int i23 = parcel.readInt();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (parcel.readInt() != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (parcel.readInt() != 0) {
                z13 = true;
            } else {
                z13 = false;
            }
            float f = parcel.readFloat();
            String string3 = parcel.readString();
            int i24 = parcel.readInt();
            int i25 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            int i26 = parcel.readInt();
            int i27 = parcel.readInt();
            int i28 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (parcel.readInt() != 0) {
                z16 = true;
            } else {
                z16 = false;
            }
            if (parcel.readInt() != 0) {
                z17 = true;
            } else {
                z17 = false;
            }
            return new PopupHybridParamVoNew(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, z, z2, z3, z4, z5, z6, z7, i17, i18, i19, z8, z9, z10, i20, i21, i22, string, i23, string2, z11, z12, z13, f, string3, i24, i25, z14, i26, i27, i28, z15, z16, z17);
        }
    };

    @SerializedName("mask_bg_color")
    public String A5;

    @SerializedName("close_icon_position")
    public int B5;

    @SerializedName("up_height_percent")
    public int C5;

    @SerializedName("up_trans_status_bar")
    public boolean D5;

    @SerializedName("x_offset")
    public int E5;

    @SerializedName("y_offset")
    public int F5;

    @SerializedName("pull_down_height")
    public int G5;

    @SerializedName("allowing_state_loss")
    public boolean H5;

    @SerializedName("delay_open")
    public boolean I5;

    @SerializedName("pad_use_phone_size")
    public boolean J5;

    @SerializedName("width")
    public int N4;

    @SerializedName("height")
    public int O4;

    @SerializedName("horizontal_width")
    public int P4;

    @SerializedName("horizontal_height")
    public int Q4;

    @SerializedName("horizontal_height_percent")
    public int R4;

    @SerializedName("horizontal_width_percent")
    public int S4;

    @SerializedName("horizontal_radius")
    public int T4;

    @SerializedName("margin")
    public int U4;

    @SerializedName("margin_bottom")
    public int V4;

    @SerializedName("margin_right")
    public int W4;

    @SerializedName("radius")
    public int X4;

    @SerializedName("radius_top_left")
    public int Y4;

    @SerializedName("radius_top_right")
    public int Z4;

    @SerializedName("radius_bottom_right")
    public int a5;

    @SerializedName("radius_bottom_left")
    public int b5;

    @SerializedName("gravity")
    public int c5;

    @SerializedName("use_bottom_close")
    public boolean d5;

    @SerializedName("landscape_custom_height")
    public boolean e5;

    @SerializedName("landScape_custom_width")
    public boolean f5;

    @SerializedName("landScape_custom_gravity")
    public boolean g5;

    @SerializedName("show_dim")
    public boolean h5;

    @SerializedName("show_dim_force")
    public boolean i5;

    @SerializedName("mask_click_disable")
    public boolean j5;

    @SerializedName("height_percent")
    public int k5;

    @SerializedName("width_percent")
    public int l5;

    @SerializedName("rate_height")
    public int m5;

    @SerializedName("use_real_screen_height")
    public boolean n5;

    @SerializedName("up_full_screen")
    public boolean o5;

    @SerializedName("disable_nested_child_scroll")
    public boolean p5;

    @SerializedName("up_offset_height")
    public int q5;

    @SerializedName("use_player_bottom_height")
    public int r5;

    @SerializedName("pad_use_player_bottom_height")
    public int s5;

    @SerializedName("up_status_bar_bg_color")
    public String t5;

    @SerializedName("is_already_adaptation_ui")
    public int u5;

    @SerializedName("popup_type")
    public String v5;

    @SerializedName("open_animate")
    public boolean w5;

    @SerializedName("window_floating")
    public boolean x5;

    @SerializedName("abandon_coordinate")
    public boolean y5;

    @SerializedName("mask_alpha")
    public float z5;

    @Override // com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew, com.bytedance.android.annie.scheme.vo.refactor.HybridSchemaParam, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.annie.scheme.vo.refactor.FragmentParamVoNew, com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew, com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew, com.bytedance.android.annie.scheme.vo.refactor.HybridSchemaParam, android.os.Parcelable
    public final void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.N4);
        out.writeInt(this.O4);
        out.writeInt(this.P4);
        out.writeInt(this.Q4);
        out.writeInt(this.R4);
        out.writeInt(this.S4);
        out.writeInt(this.T4);
        out.writeInt(this.U4);
        out.writeInt(this.V4);
        out.writeInt(this.W4);
        out.writeInt(this.X4);
        out.writeInt(this.Y4);
        out.writeInt(this.Z4);
        out.writeInt(this.a5);
        out.writeInt(this.b5);
        out.writeInt(this.c5);
        out.writeInt(this.d5 ? 1 : 0);
        out.writeInt(this.e5 ? 1 : 0);
        out.writeInt(this.f5 ? 1 : 0);
        out.writeInt(this.g5 ? 1 : 0);
        out.writeInt(this.h5 ? 1 : 0);
        out.writeInt(this.i5 ? 1 : 0);
        out.writeInt(this.j5 ? 1 : 0);
        out.writeInt(this.k5);
        out.writeInt(this.l5);
        out.writeInt(this.m5);
        out.writeInt(this.n5 ? 1 : 0);
        out.writeInt(this.o5 ? 1 : 0);
        out.writeInt(this.p5 ? 1 : 0);
        out.writeInt(this.q5);
        out.writeInt(this.r5);
        out.writeInt(this.s5);
        out.writeString(this.t5);
        out.writeInt(this.u5);
        out.writeString(this.v5);
        out.writeInt(this.w5 ? 1 : 0);
        out.writeInt(this.x5 ? 1 : 0);
        out.writeInt(this.y5 ? 1 : 0);
        out.writeFloat(this.z5);
        out.writeString(this.A5);
        out.writeInt(this.B5);
        out.writeInt(this.C5);
        out.writeInt(this.D5 ? 1 : 0);
        out.writeInt(this.E5);
        out.writeInt(this.F5);
        out.writeInt(this.G5);
        out.writeInt(this.H5 ? 1 : 0);
        out.writeInt(this.I5 ? 1 : 0);
        out.writeInt(this.J5 ? 1 : 0);
    }

    public final boolean LLJJIII() {
        return this.y5;
    }

    public final boolean LLJJIJI() {
        return this.H5;
    }

    public final boolean LLJJIJIIJIL() {
        return this.j5;
    }

    public final boolean LLJJIJIL() {
        return this.I5;
    }

    public final boolean LLJJJ() {
        return this.p5;
    }

    public final boolean LLJJJIL() {
        return this.o5;
    }

    public final int LLJJJJ() {
        return this.c5;
    }

    public final int LLJJJJJIL() {
        return this.k5;
    }

    public final int LLJJJJLIIL() {
        return this.Q4;
    }

    public final int LLJJL() {
        return this.R4;
    }

    public final int LLJJLIIIJLLLLLLLZ() {
        return this.T4;
    }

    public final int LLJL() {
        return this.P4;
    }

    public final int LLJLIL() {
        return this.S4;
    }

    public final boolean LLJLILLLLZIIL() {
        return this.g5;
    }

    public final boolean LLJLL() {
        return this.e5;
    }

    public final boolean LLJLLIL() {
        return this.f5;
    }

    public final int LLJLLL() {
        return this.U4;
    }

    public final float LLJZ() {
        return this.z5;
    }

    public final String LLJZIJLIL() {
        return this.A5;
    }

    public final boolean LLL() {
        return this.w5;
    }

    public final boolean LLLF() {
        return this.J5;
    }

    public final int LLLFF() {
        return this.s5;
    }

    public final String LLLFFI() {
        return this.v5;
    }

    public final int LLLFZ() {
        return this.G5;
    }

    public final int LLLI() {
        return this.X4;
    }

    public final int LLLII() {
        return this.b5;
    }

    public final int LLLIIII() {
        return this.a5;
    }

    public final int LLLIIIIL() {
        return this.Y4;
    }

    public final int LLLIIIL() {
        return this.Z4;
    }

    public final int LLLIIL() {
        return this.m5;
    }

    public final boolean LLLIILIL() {
        return this.h5;
    }

    public final boolean LLLIL() {
        return this.i5;
    }

    public final int LLLILZ() {
        return this.B5;
    }

    public final int LLLILZJ() {
        return this.C5;
    }

    public final int LLLILZLLLI() {
        return this.q5;
    }

    public final String LLLIZZ() {
        return this.t5;
    }

    public final boolean LLLJ() {
        return this.D5;
    }

    public final boolean LLLJIL() {
        return this.d5;
    }

    public final int LLLJL() {
        return this.r5;
    }

    public final boolean LLLL() {
        return this.n5;
    }

    public final int LLLLII() {
        return this.l5;
    }

    public final boolean LLLLIIIILLL() {
        return this.x5;
    }

    public final int LLLLIIL() {
        return this.E5;
    }

    public final int LLLLIILL() {
        return this.F5;
    }

    public final int LLLLIILLL() {
        return this.u5;
    }

    public final int getHeight() {
        return this.O4;
    }

    public final int getMarginBottom() {
        return this.V4;
    }

    public final int getMarginRight() {
        return this.W4;
    }

    public final int getWidth() {
        return this.N4;
    }

    public PopupHybridParamVoNew() {
        this(300, 400, 0, 0, 0, 0, -1, 0, 0, 0, 8, 0, 0, 0, 0, 17, false, false, false, false, false, false, true, 0, 0, -1, false, false, false, -1, 0, 0, "", 0, "", true, true, false, 0.0f, "", 0, 0, false, 0, 0, 0, false, false, false);
    }

    @Override // com.bytedance.android.annie.scheme.vo.refactor.FragmentParamVoNew, com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew, com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew
    public final String toString() {
        return super.toString() + "\nPopupHybridParamVo(width=" + this.N4 + ", height=" + this.O4 + ", horizontalWidth=" + this.P4 + ", horizontalHeight=" + this.Q4 + ", horizontalHeightPercent=" + this.R4 + ", horizontalWidthPercent=" + this.S4 + ", horizontalRadius=" + this.T4 + ", margin=" + this.U4 + ", marginBottom=" + this.V4 + ", marginRight=" + this.W4 + ", radius=" + this.X4 + ", radiusTopLeft=" + this.Y4 + ", radiusTopRight=" + this.Z4 + ", radiusBottomRight=" + this.a5 + ", radiusBottomLeft=" + this.b5 + ", gravity=" + this.c5 + ", useBottomClose=" + this.d5 + ", landScapeCustomHeight=" + this.e5 + ", landScapeCustomWidth=" + this.f5 + ", landScapeCustomGravity=" + this.g5 + ", showDim=" + this.h5 + ", showDimForce=" + this.i5 + ", canceledOnTouchOutside=" + this.j5 + ", heightPercent=" + this.k5 + ", widthPercent=" + this.l5 + ", rateHeight=" + this.m5 + ", useRealScreenHeight=" + this.n5 + ", enablePullUp=" + this.o5 + ", disableNestedChildScroll=" + this.p5 + ", upOffsetHeight=" + this.q5 + ", usePlayerBottomHeight=" + this.r5 + ", padUsePlayerBottomHeight=" + this.s5 + ", upStatusBarBgColor=" + this.t5 + ", isAlreadyAdaptationUi=" + this.u5 + ", popUpType=" + this.v5 + ", needAnimation=" + this.w5 + ", windowFloating=" + this.x5 + ", abandonCoordinate=" + this.y5 + ", maskAlpha=" + this.z5 + ", upCloseIconPosition=" + this.B5 + ", upHeightPercent=" + this.C5 + ", upTransStatusBar=" + this.D5 + ", xOffset=" + this.E5 + ", yOffset=" + this.F5 + ", pullDownHeight=" + this.G5 + ", delayOpen=" + this.I5 + ", padUsePhoneSize=" + this.J5 + "})";
    }

    public final void LLLLIL(boolean z) {
        this.y5 = z;
    }

    public final void LLLLILI(boolean z) {
        this.H5 = z;
    }

    public final void LLLLJ(int i) {
        this.u5 = i;
    }

    public final void LLLLJI(boolean z) {
        this.j5 = z;
    }

    public final void LLLLL(boolean z) {
        this.p5 = z;
    }

    public final void LLLLLIL(boolean z) {
        this.o5 = z;
    }

    public final void LLLLLILLIL(int i) {
        this.c5 = i;
    }

    public final void LLLLLJIL(int i) {
        this.O4 = i;
    }

    public final void LLLLLJLJLL(int i) {
        this.k5 = i;
    }

    public final void LLLLLL(int i) {
        this.Q4 = i;
    }

    public final void LLLLLLIL(int i) {
        this.R4 = i;
    }

    public final void LLLLLLJ(int i) {
        this.T4 = i;
    }

    public final void LLLLLLL(int i) {
        this.P4 = i;
    }

    public final void LLLLLLLLL(int i) {
        this.S4 = i;
    }

    public final void LLLLLLLLLL(boolean z) {
        this.g5 = z;
    }

    public final void LLLLLLLZIL(boolean z) {
        this.e5 = z;
    }

    public final void LLLLLLZ(boolean z) {
        this.f5 = z;
    }

    public final void LLLLLLZZ(int i) {
        this.U4 = i;
    }

    public final void LLLLLZ(int i) {
        this.V4 = i;
    }

    public final void LLLLLZIL(int i) {
        this.W4 = i;
    }

    public final void LLLLLZL(float f) {
        this.z5 = f;
    }

    public final void LLLLZ(boolean z) {
        this.w5 = z;
    }

    public final void LLLLZI(int i) {
        this.s5 = i;
    }

    public final void LLLLZIL(String str) {
        this.v5 = str;
    }

    public final void LLLLZLL(int i) {
        this.G5 = i;
    }

    public final void LLLLZLLIL(int i) {
        this.X4 = i;
    }

    public final void LLLLZLLLI(int i) {
        this.b5 = i;
    }

    public final void LLLZ(int i) {
        this.a5 = i;
    }

    public final void LLLZI(int i) {
        this.Y4 = i;
    }

    public final void LLLZIIL(int i) {
        this.Z4 = i;
    }

    public final void LLLZIL(int i) {
        this.m5 = i;
    }

    public final void LLLZL(boolean z) {
        this.h5 = z;
    }

    public final void LLLZLL(boolean z) {
        this.i5 = z;
    }

    public final void LLLZLZ(int i) {
        this.B5 = i;
    }

    public final void LLLZZ(int i) {
        this.C5 = i;
    }

    public final void LLLZZIL(int i) {
        this.q5 = i;
    }

    public final void LLZ(String str) {
        this.t5 = str;
    }

    public final void LLZIL(boolean z) {
        this.D5 = z;
    }

    public final void LLZILL(boolean z) {
        this.d5 = z;
    }

    public final void LLZL(int i) {
        this.r5 = i;
    }

    public final void LLZLI(boolean z) {
        this.n5 = z;
    }

    public final void LLZLL(int i) {
        this.N4 = i;
    }

    public final void LLZLLIL(int i) {
        this.l5 = i;
    }

    public final void LLZLLLL(boolean z) {
        this.x5 = z;
    }

    public final void LLZZ(int i) {
        this.E5 = i;
    }

    public final void LLZZJLIL(int i) {
        this.F5 = i;
    }

    @Override // com.bytedance.android.annie.scheme.vo.refactor.FragmentParamVoNew, com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew, com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew
    public final void LJIIZILJ(C1538530q1w c1538530q1w) {
        BaseHybridParamVoNew.HybridType hybridType;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        super.LJIIZILJ(c1538530q1w);
        C18DA c18da = this.C1;
        if (c18da != null) {
            if (((Number) c18da.LIZIZ(0, "use_host")).intValue() == 1) {
                hybridType = BaseHybridParamVoNew.HybridType.HOST_H5;
            } else {
                hybridType = BaseHybridParamVoNew.HybridType.H5;
            }
            HybridTypeNew hybridTypeNew = c1538530q1w.LIZLLL;
            if (hybridTypeNew != null && hybridTypeNew == HybridTypeNew.Lynx) {
                hybridType = BaseHybridParamVoNew.HybridType.LYNX;
            }
            int iIntValue = ((Number) c18da.LIZIZ(8, "radius")).intValue();
            int iIntValue2 = ((Number) c18da.LIZIZ(0, "radius_top_right")).intValue();
            int iIntValue3 = ((Number) c18da.LIZIZ(0, "radius_top_left")).intValue();
            int iIntValue4 = ((Number) c18da.LIZIZ(0, "radius_bottom_right")).intValue();
            int iIntValue5 = ((Number) c18da.LIZIZ(0, "radius_bottom_left")).intValue();
            int iIntValue6 = ((Number) c18da.LIZIZ(0, "radius_enable_each")).intValue();
            int iIntValue7 = ((Number) c18da.LIZIZ(400, "height")).intValue();
            int iIntValue8 = ((Number) c18da.LIZIZ(300, "width")).intValue();
            int iIntValue9 = ((Number) c18da.LIZIZ(0, "margin")).intValue();
            int iIntValue10 = ((Number) c18da.LIZIZ(0, "margin_bottom")).intValue();
            int iIntValue11 = ((Number) c18da.LIZIZ(0, "margin_right")).intValue();
            int iIntValue12 = ((Number) c18da.LIZIZ(0, "height_percent")).intValue();
            int iIntValue13 = ((Number) c18da.LIZIZ(0, "width_percent")).intValue();
            int iIntValue14 = ((Number) c18da.LIZIZ(0, "horizontal_height")).intValue();
            int iIntValue15 = ((Number) c18da.LIZIZ(0, "horizontal_width")).intValue();
            int iIntValue16 = ((Number) c18da.LIZIZ(0, "horizontal_height_percent")).intValue();
            int iIntValue17 = ((Number) c18da.LIZIZ(0, "horizontal_width_percent")).intValue();
            int iIntValue18 = ((Number) c18da.LIZIZ(-1, "horizontal_radius")).intValue();
            float fFloatValue = ((Number) c18da.LIZIZ(Float.valueOf(0.0f), "mask_alpha")).floatValue();
            String str = (String) c18da.LIZIZ("", "mask_bg_color");
            if (((Number) c18da.LIZIZ(0, "show_dim")).intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            boolean z21 = true;
            if (((Number) c18da.LIZIZ(0, "show_mask")).intValue() != 1) {
                z21 = false;
            }
            if (((Number) c18da.LIZIZ(0, "mask_click_disable")).intValue() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((Number) c18da.LIZIZ(0, "disable_outside_click_close")).intValue() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (((Number) c18da.LIZIZ(1, "open_animate")).intValue() == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            String str2 = (String) c18da.LIZIZ("", "show_from");
            String str3 = (String) c18da.LIZIZ("auto", "transition_animation");
            if (((Number) c18da.LIZIZ(0, "landscape_custom_gravity")).intValue() == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (((Number) c18da.LIZIZ(0, "landscape_custom_height")).intValue() == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            int iIntValue19 = ((Number) c18da.LIZIZ(-1, "rate_height")).intValue();
            String str4 = (String) c18da.LIZIZ("", "up_status_bar_bg_color");
            if (((Number) c18da.LIZIZ(0, "landscape_custom_width")).intValue() == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (((Number) c18da.LIZIZ(0, "up_full_screen")).intValue() == 1) {
                z8 = true;
            } else {
                z8 = false;
            }
            int iIntValue20 = ((Number) c18da.LIZIZ(-1, "up_offset_height")).intValue();
            if (((Number) c18da.LIZIZ(0, "disable_nested_child_scroll")).intValue() == 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            int iIntValue21 = ((Number) c18da.LIZIZ(0, "close_icon_position")).intValue();
            if (((Number) c18da.LIZIZ(1, "window_floating")).intValue() == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (((Number) c18da.LIZIZ(0, "use_real_screen_height")).intValue() == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            int iIntValue22 = ((Number) c18da.LIZIZ(0, "up_height_percent")).intValue();
            if (((Number) c18da.LIZIZ(0, "up_trans_status_bar")).intValue() == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            int iIntValue23 = ((Number) c18da.LIZIZ(0, "is_already_adaptation_ui")).intValue();
            if (((Number) c18da.LIZIZ(0, "allowing_state_loss")).intValue() == 1) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (((Number) c18da.LIZIZ(0, "delay_open")).intValue() == 1) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (((Number) c18da.LIZIZ(0, "abandon_coordinate")).intValue() == 1) {
                z15 = true;
            } else {
                z15 = false;
            }
            int iIntValue24 = ((Number) c18da.LIZIZ(0, "pull_down_height")).intValue();
            if (((Number) c18da.LIZIZ(0, "pad_use_phone_size")).intValue() == 1) {
                z16 = true;
            } else {
                z16 = false;
            }
            LLILII(hybridType);
            LLILZIL(true);
            this.N4 = iIntValue8;
            this.O4 = iIntValue7;
            this.U4 = iIntValue9;
            this.P4 = iIntValue15;
            this.Q4 = iIntValue14;
            this.R4 = iIntValue16;
            this.S4 = iIntValue17;
            this.T4 = iIntValue18;
            this.X4 = iIntValue;
            if (iIntValue6 == 1) {
                this.Y4 = iIntValue3;
                this.Z4 = iIntValue2;
                this.a5 = iIntValue4;
                this.b5 = iIntValue5;
            }
            this.c5 = 17;
            this.m5 = iIntValue19;
            this.n5 = z11;
            this.t5 = str4;
            this.o5 = z8;
            this.q5 = iIntValue20;
            this.p5 = z9;
            this.B5 = iIntValue21;
            this.f5 = z7;
            this.k5 = iIntValue12;
            this.l5 = iIntValue13;
            if (StringsKt__StringsKt.isBlank(str2)) {
                str2 = str3;
            }
            this.v5 = str2;
            if (z4 && !Intrinsics.areEqual(str3, "none") && StringsKt__StringsKt.isBlank(str)) {
                z17 = true;
            } else {
                z17 = false;
            }
            this.w5 = z17;
            this.g5 = z5;
            this.e5 = z6;
            this.z5 = fFloatValue;
            this.A5 = C18DA.LIZ(str);
            if (!z && !z21) {
                z18 = false;
            } else {
                z18 = true;
            }
            this.h5 = z18;
            if (!z && !z21) {
                z19 = false;
            } else {
                z19 = true;
            }
            this.i5 = z19;
            this.x5 = z10;
            if (z2 && z3) {
                z20 = true;
            } else {
                z20 = false;
            }
            this.j5 = z20;
            this.C5 = iIntValue22;
            this.D5 = z12;
            this.u5 = iIntValue23;
            this.V4 = iIntValue10;
            this.W4 = iIntValue11;
            this.y5 = z15;
            this.G5 = iIntValue24;
            this.H5 = z13;
            this.I5 = z14;
            this.J5 = z16;
        }
    }

    public PopupHybridParamVoNew(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i17, int i18, int i19, boolean z8, boolean z9, boolean z10, int i20, int i21, int i22, String str, int i23, String str2, boolean z11, boolean z12, boolean z13, float f, String str3, int i24, int i25, boolean z14, int i26, int i27, int i28, boolean z15, boolean z16, boolean z17) {
        super(false, BaseHybridParamVoNew.HybridType.H5, true, "", false, false, false, false, false, false, false, "", "", "", -1, true, false, true, 0, false, false, "", "", false, -1, false, false, "", false, 0.0f, "", "", "", false);
        this.N4 = i;
        this.O4 = i2;
        this.P4 = i3;
        this.Q4 = i4;
        this.R4 = i5;
        this.S4 = i6;
        this.T4 = i7;
        this.U4 = i8;
        this.V4 = i9;
        this.W4 = i10;
        this.X4 = i11;
        this.Y4 = i12;
        this.Z4 = i13;
        this.a5 = i14;
        this.b5 = i15;
        this.c5 = i16;
        this.d5 = z;
        this.e5 = z2;
        this.f5 = z3;
        this.g5 = z4;
        this.h5 = z5;
        this.i5 = z6;
        this.j5 = z7;
        this.k5 = i17;
        this.l5 = i18;
        this.m5 = i19;
        this.n5 = z8;
        this.o5 = z9;
        this.p5 = z10;
        this.q5 = i20;
        this.r5 = i21;
        this.s5 = i22;
        this.t5 = str;
        this.u5 = i23;
        this.v5 = str2;
        this.w5 = z11;
        this.x5 = z12;
        this.y5 = z13;
        this.z5 = f;
        this.A5 = str3;
        this.B5 = i24;
        this.C5 = i25;
        this.D5 = z14;
        this.E5 = i26;
        this.F5 = i27;
        this.G5 = i28;
        this.H5 = z15;
        this.I5 = z16;
        this.J5 = z17;
    }
}
