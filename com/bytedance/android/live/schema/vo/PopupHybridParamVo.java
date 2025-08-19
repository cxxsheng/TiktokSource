package com.bytedance.android.live.schema.vo;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.LynxHybridParamVo;
import com.bytedance.android.live.schema.vo.PopupHybridParamVo;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PopupHybridParamVo implements Parcelable {
    public static final Parcelable.Creator<PopupHybridParamVo> CREATOR = new Parcelable.Creator<PopupHybridParamVo>() { // from class: X.0oYX
        @Override // android.os.Parcelable.Creator
        public final PopupHybridParamVo[] newArray(int i) {
            return new PopupHybridParamVo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PopupHybridParamVo createFromParcel(Parcel parcel) {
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
            LynxHybridParamVo lynxHybridParamVoCreateFromParcel;
            boolean z13;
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
            int i15 = parcel.readInt();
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
            int i16 = parcel.readInt();
            int i17 = parcel.readInt();
            int i18 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            int i19 = parcel.readInt();
            int i20 = parcel.readInt();
            int i21 = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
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
            if (parcel.readInt() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            float f = parcel.readFloat();
            int i22 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            int i23 = parcel.readInt();
            BaseHybridParamVo baseHybridParamVoCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                lynxHybridParamVoCreateFromParcel = null;
            } else {
                lynxHybridParamVoCreateFromParcel = LynxHybridParamVo.CREATOR.createFromParcel(parcel);
            }
            LynxHybridParamVo lynxHybridParamVo = lynxHybridParamVoCreateFromParcel;
            if (parcel.readInt() != 0) {
                baseHybridParamVoCreateFromParcel = BaseHybridParamVo.CREATOR.createFromParcel(parcel);
            }
            BaseHybridParamVo baseHybridParamVo = baseHybridParamVoCreateFromParcel;
            if (parcel.readInt() != 0) {
                z13 = true;
            } else {
                z13 = false;
            }
            return new PopupHybridParamVo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, z, z2, z3, z4, z5, i15, z6, z7, i16, i17, i18, z8, i19, i20, i21, string, string2, string3, string4, z9, z10, z11, f, i22, z12, i23, lynxHybridParamVo, baseHybridParamVo, z13, parcel.readString());
        }
    };

    @SerializedName("up_offset_height")
    public int A;

    @SerializedName("up_height_percent")
    public int B;

    @SerializedName("use_player_bottom_height")
    public int C;
    public final String D;

    @SerializedName("up_status_bar_bg_color")
    public String E;
    public final String F;
    public String G;

    @SerializedName("open_animate")
    public boolean H;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f6175J;

    @SerializedName("mask_alpha")
    public float K;
    public final int L;
    public final boolean M;

    @SerializedName("close_icon_position")
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public LynxHybridParamVo f6176O;
    public BaseHybridParamVo P;
    public final boolean Q;
    public final String R;

    @SerializedName("width")
    public int a;

    @SerializedName("height")
    public int b;

    @SerializedName("horizontal_width")
    public int c;

    @SerializedName("horizontal_height")
    public int d;

    @SerializedName("horizontal_height_percent")
    public int e;

    @SerializedName("horizontal_width_percent")
    public int f;

    @SerializedName("margin")
    public int g;

    @SerializedName("radius")
    public int h;

    @SerializedName("horizontal_radius")
    public int i;

    @SerializedName("radius_top_left")
    public int j;

    @SerializedName("radius_top_right")
    public int k;

    @SerializedName("radius_bottom_right")
    public int l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("radius_bottom_left")
    public int f6177m;

    @SerializedName("gravity")
    public int n;

    @SerializedName("use_bottom_close")
    public boolean o;

    @SerializedName("landscape_custom_height")
    public boolean p;

    @SerializedName("landScape_custom_width")
    public boolean q;

    @SerializedName("landScape_custom_gravity")
    public boolean r;

    @SerializedName("show_dim")
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f6178t;
    public final boolean u;

    @SerializedName("mask_click_disable")
    public boolean v;

    @SerializedName("height_percent")
    public int w;

    @SerializedName("width_percent")
    public int x;

    @SerializedName("rate_height")
    public int y;

    @SerializedName("up_full_screen")
    public boolean z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
        dest.writeInt(this.c);
        dest.writeInt(this.d);
        dest.writeInt(this.e);
        dest.writeInt(this.f);
        dest.writeInt(this.g);
        dest.writeInt(this.h);
        dest.writeInt(this.i);
        dest.writeInt(this.j);
        dest.writeInt(this.k);
        dest.writeInt(this.l);
        dest.writeInt(this.f6177m);
        dest.writeInt(this.n);
        dest.writeInt(this.o ? 1 : 0);
        dest.writeInt(this.p ? 1 : 0);
        dest.writeInt(this.q ? 1 : 0);
        dest.writeInt(this.r ? 1 : 0);
        dest.writeInt(this.s ? 1 : 0);
        dest.writeInt(this.f6178t);
        dest.writeInt(this.u ? 1 : 0);
        dest.writeInt(this.v ? 1 : 0);
        dest.writeInt(this.w);
        dest.writeInt(this.x);
        dest.writeInt(this.y);
        dest.writeInt(this.z ? 1 : 0);
        dest.writeInt(this.A);
        dest.writeInt(this.B);
        dest.writeInt(this.C);
        dest.writeString(this.D);
        dest.writeString(this.E);
        dest.writeString(this.F);
        dest.writeString(this.G);
        dest.writeInt(this.H ? 1 : 0);
        dest.writeInt(this.I ? 1 : 0);
        dest.writeInt(this.f6175J ? 1 : 0);
        dest.writeFloat(this.K);
        dest.writeInt(this.L);
        dest.writeInt(this.M ? 1 : 0);
        dest.writeInt(this.N);
        LynxHybridParamVo lynxHybridParamVo = this.f6176O;
        if (lynxHybridParamVo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            lynxHybridParamVo.writeToParcel(dest, i);
        }
        BaseHybridParamVo baseHybridParamVo = this.P;
        if (baseHybridParamVo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            baseHybridParamVo.writeToParcel(dest, i);
        }
        dest.writeInt(this.Q ? 1 : 0);
        dest.writeString(this.R);
    }

    public final BaseHybridParamVo getCommonHybridParam() {
        return this.P;
    }

    public final int getGravity() {
        return this.n;
    }

    public final int getHeight() {
        return this.b;
    }

    public final int getHeightPercent() {
        return this.w;
    }

    public final int getHorizontalHeight() {
        return this.d;
    }

    public final int getHorizontalHeightPercent() {
        return this.e;
    }

    public final int getHorizontalWidth() {
        return this.c;
    }

    public final int getHorizontalWidthPercent() {
        return this.f;
    }

    public final boolean getLandScapeCustomGravity() {
        return this.r;
    }

    public final boolean getLandScapeCustomHeight() {
        return this.p;
    }

    public final boolean getLandScapeCustomWidth() {
        return this.q;
    }

    public final int getMargin() {
        return this.g;
    }

    public final float getMaskAlpha() {
        return this.K;
    }

    public final boolean getNeedAnimation() {
        return this.H;
    }

    public final int getRadius() {
        return this.h;
    }

    public final int getRadiusBottomLeft() {
        return this.f6177m;
    }

    public final int getRadiusBottomRight() {
        return this.l;
    }

    public final int getRadiusTopLeft() {
        return this.j;
    }

    public final int getRadiusTopRight() {
        return this.k;
    }

    public final int getRateHeight() {
        return this.y;
    }

    public final String getShowAnimationType() {
        return this.R;
    }

    public final boolean getShowDim() {
        return this.s;
    }

    public final int getUpCloseIconPosition() {
        return this.N;
    }

    public final int getUpOffsetHeight() {
        return this.A;
    }

    public final String getUpStatusBarBgColor() {
        return this.E;
    }

    public final boolean getUseBottomClose() {
        return this.o;
    }

    public final int getWidth() {
        return this.a;
    }

    public final int getWidthPercent() {
        return this.x;
    }

    public String toString() {
        return "PopupHybridParamVo(width=" + this.a + ", height=" + this.b + ", horizontalWidth=" + this.c + ", horizontalHeight=" + this.d + ",horizontalHeightPercent=" + this.e + ", horizontalWidthPercent=" + this.f + ", margin=" + this.g + ", radius=" + this.h + ", radiusTopLeft=" + this.j + ", radiusTopRight=" + this.k + ", radiusBottomRight=" + this.l + ", radiusBottomLeft=" + this.f6177m + ", gravity=" + this.n + ", useBottomClose=" + this.o + ", landScapeCustomHeight=" + this.p + ", landScapeCustomWidth=" + this.q + ", landScapeCustomGravity=" + this.r + ", showDim=" + this.s + ", showDimForce=" + this.u + ", drawableBackgroundWidth=" + this.f6178t + ", canceledOnTouchOutside=" + this.v + ", heightPercent=" + this.w + ", widthPercent=" + this.x + ", rateHeight=" + this.y + ", enablePullUp=" + this.z + ", upOffsetHeight=" + this.A + ", upStatusBarColor=" + this.D + ", upStatusBarBgColor=" + this.E + ", extraData=" + this.F + ", popUpType=" + this.G + ", needAnimation=" + this.H + ", windowFloating=" + this.I + ", abandonCoordinate=" + this.f6175J + ", maskAlpha=" + this.K + ", closeType=" + this.L + ", closeIconPositionRight=" + this.M + ", upCloseIconPosition=" + this.N + ", autoShowNavBar=" + this.Q + ", upHeightPercent=" + this.B + ", lynxHybridParamVo=" + this.f6176O + ", commonHybridParam=" + this.P + "),showAnimationType=" + this.R;
    }

    public final void setCommonHybridParam(BaseHybridParamVo baseHybridParamVo) {
        this.P = baseHybridParamVo;
    }

    public final void setDrawableBackgroundWidth(int i) {
        this.f6178t = i;
    }

    public final void setGravity(int i) {
        this.n = i;
    }

    public final void setLynxHybridParamVo(LynxHybridParamVo lynxHybridParamVo) {
        this.f6176O = lynxHybridParamVo;
    }

    public final void setNeedAnimation(boolean z) {
        this.H = z;
    }

    public final void setPopUpType(String str) {
        this.G = str;
    }

    public final void setRadius(int i) {
        this.h = i;
    }

    public final void setRadiusBottomLeft(int i) {
        this.f6177m = i;
    }

    public final void setRadiusBottomRight(int i) {
        this.l = i;
    }

    public final void setRadiusTopLeft(int i) {
        this.j = i;
    }

    public final void setRadiusTopRight(int i) {
        this.k = i;
    }

    public final void setUsePlayerBottomHeight(int i) {
        this.C = i;
    }

    public final void setWidth(int i) {
        this.a = i;
    }

    public PopupHybridParamVo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i15, boolean z6, boolean z7, int i16, int i17, int i18, boolean z8, int i19, int i20, int i21, String str, String str2, String str3, String str4, boolean z9, boolean z10, boolean z11, float f, int i22, boolean z12, int i23, LynxHybridParamVo lynxHybridParamVo, BaseHybridParamVo baseHybridParamVo, boolean z13, String str5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
        this.i = i9;
        this.j = i10;
        this.k = i11;
        this.l = i12;
        this.f6177m = i13;
        this.n = i14;
        this.o = z;
        this.p = z2;
        this.q = z3;
        this.r = z4;
        this.s = z5;
        this.f6178t = i15;
        this.u = z6;
        this.v = z7;
        this.w = i16;
        this.x = i17;
        this.y = i18;
        this.z = z8;
        this.A = i19;
        this.B = i20;
        this.C = i21;
        this.D = str;
        this.E = str2;
        this.F = str3;
        this.G = str4;
        this.H = z9;
        this.I = z10;
        this.f6175J = z11;
        this.K = f;
        this.L = i22;
        this.M = z12;
        this.N = i23;
        this.f6176O = lynxHybridParamVo;
        this.P = baseHybridParamVo;
        this.Q = z13;
        this.R = str5;
    }
}
