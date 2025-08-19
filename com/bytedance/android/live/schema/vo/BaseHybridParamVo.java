package com.bytedance.android.live.schema.vo;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BaseHybridParamVo implements Parcelable {
    public static final Parcelable.Creator<BaseHybridParamVo> CREATOR = new Parcelable.Creator<BaseHybridParamVo>() { // from class: X.0oYT
        @Override // android.os.Parcelable.Creator
        public final BaseHybridParamVo[] newArray(int i) {
            return new BaseHybridParamVo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BaseHybridParamVo createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            Integer numValueOf;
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
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            BaseHybridParamVo.HybridType hybridTypeValueOf = BaseHybridParamVo.HybridType.valueOf(parcel.readString());
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            String string3 = parcel.readString();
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
            if (parcel.readInt() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            Boolean boolValueOf = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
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
            String string4 = parcel.readString();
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
            if (parcel.readInt() != 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolValueOf = Boolean.valueOf(z17);
            }
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            int i2 = parcel.readInt();
            String string9 = parcel.readString();
            if (parcel.readInt() != 0) {
                z15 = true;
            } else {
                z15 = false;
            }
            int i3 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z16 = true;
            } else {
                z16 = false;
            }
            return new BaseHybridParamVo(z, hybridTypeValueOf, string, string2, z2, i, z3, string3, z4, z5, z6, z7, z8, numValueOf, z9, z10, string4, z11, z12, z13, z14, string5, string6, boolValueOf, string7, string8, i2, string9, z15, i3, z16, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public int A;

    @SerializedName("web_bg_color")
    public String B;

    @SerializedName("hide_loading")
    public boolean C;
    public final int D;

    @SerializedName("support_exchange_theme")
    public boolean E;
    public final String F;

    @SerializedName("url")
    public String G;
    public String H;

    @SerializedName("hide_status_bar")
    public boolean a;
    public HybridType b;
    public String c;
    public String d;

    @SerializedName("pull_down_close")
    public boolean e;

    @SerializedName("pull_down_height")
    public int f;

    @SerializedName("pull_down_indicator_not_show")
    public boolean g;

    @SerializedName("pull_down_indicator_color")
    public String h;

    @SerializedName("hide_poster")
    public boolean i;

    @SerializedName("show_close")
    public boolean j;

    @SerializedName("show_back")
    public boolean k;

    @SerializedName("enable_share")
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("forbid_right_back")
    public boolean f6173m;
    public Integer n;
    public final boolean o;

    @SerializedName("hide_nav_bar")
    public boolean p;
    public final String q;
    public boolean r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6174t;

    @SerializedName("trans_status_bar")
    public boolean u;

    @SerializedName("status_bar_color")
    public String v;

    @SerializedName("status_bar_bg_color")
    public String w;
    public final Boolean x;
    public final String y;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String z;

    public final void LIZJ() {
        this.a = false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a ? 1 : 0);
        dest.writeString(this.b.name());
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeInt(this.e ? 1 : 0);
        dest.writeInt(this.f);
        dest.writeInt(this.g ? 1 : 0);
        dest.writeString(this.h);
        dest.writeInt(this.i ? 1 : 0);
        dest.writeInt(this.j ? 1 : 0);
        dest.writeInt(this.k ? 1 : 0);
        dest.writeInt(this.l ? 1 : 0);
        dest.writeInt(this.f6173m ? 1 : 0);
        Integer num = this.n;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeInt(this.o ? 1 : 0);
        dest.writeInt(this.p ? 1 : 0);
        dest.writeString(this.q);
        dest.writeInt(this.r ? 1 : 0);
        dest.writeInt(this.s ? 1 : 0);
        dest.writeInt(this.f6174t ? 1 : 0);
        dest.writeInt(this.u ? 1 : 0);
        dest.writeString(this.v);
        dest.writeString(this.w);
        Boolean bool = this.x;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.y);
        dest.writeString(this.z);
        dest.writeInt(this.A);
        dest.writeString(this.B);
        dest.writeInt(this.C ? 1 : 0);
        dest.writeInt(this.D);
        dest.writeInt(this.E ? 1 : 0);
        dest.writeString(this.F);
        dest.writeString(this.G);
        dest.writeString(this.H);
    }

    public final String LIZ() {
        return this.G;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HybridType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HybridType[] $VALUES;
        public static final HybridType H5;
        public static final HybridType HOST_H5;
        public static final HybridType LYNX;
        public static final HybridType NATIVE;

        public static EnumEntries<HybridType> getEntries() {
            return $ENTRIES;
        }

        public static HybridType[] values() {
            return (HybridType[]) $VALUES.clone();
        }

        static {
            HybridType hybridType = new HybridType("H5", 0);
            H5 = hybridType;
            HybridType hybridType2 = new HybridType("LYNX", 1);
            LYNX = hybridType2;
            HybridType hybridType3 = new HybridType("HOST_H5", 2);
            HOST_H5 = hybridType3;
            HybridType hybridType4 = new HybridType("NATIVE", 3);
            NATIVE = hybridType4;
            HybridType[] hybridTypeArr = {hybridType, hybridType2, hybridType3, hybridType4};
            $VALUES = hybridTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hybridTypeArr);
        }

        public static HybridType valueOf(String str) {
            return (HybridType) Enum.valueOf(HybridType.class, str);
        }

        public HybridType(String str, int i) {
        }
    }

    public BaseHybridParamVo() {
        this(false, HybridType.H5, null, "", true, 0, true, "", false, false, false, false, false, null, false, false, "", false, false, false, false, "", "", Boolean.FALSE, "", "", -1, "", true, 0, false, "", "", "");
    }

    public final String toString() {
        return "BaseHybridParamVo(hideStatusBar=" + this.a + ", hybridType=" + this.b + ", monitorPageService=" + this.c + ", fromLabel=" + this.d + ", pullDownClose=" + this.e + ", pullDownHeight=" + this.f + ", pullDownIndicatorNotShow=" + this.g + ", indicatorColor=" + this.h + ", hidePoster=" + this.i + ", showClose=" + this.j + ",showBack=" + this.k + ", enableShare=" + this.l + ", forbidRightBack=" + this.f6173m + ", backgroundRes=" + this.n + ", userWebViewTitle=" + this.o + ", hideNavBar=" + this.p + ", fromContainer=" + this.q + ", isPopUp=" + this.r + ", hideMore=" + this.s + ", isFullScreen=" + this.f6174t + ", transStatusBar=" + this.u + ", statusBarColor=" + this.v + ", statusBarBgColor=" + this.w + ", isOutUrl=" + this.x + ", scene=" + this.y + ", title=" + this.z + ", bundleWebBgColor=" + this.A + ", webBgColor=" + this.B + ", hideLoading=" + this.C + ", requestCode=" + this.D + ", supportExchangeTheme=" + this.E + ", injectJsonUrl=" + this.F + ", url=" + this.G + ", originSchema=" + this.H + ')';
    }

    public final void LIZIZ(boolean z) {
        this.i = z;
    }

    public final void LIZLLL(String str) {
        this.h = str;
    }

    public final void LJ(boolean z) {
        this.e = z;
    }

    public final void LJFF(int i) {
        this.f = i;
    }

    public final void LJI(boolean z) {
        this.g = z;
    }

    public final void LJII(boolean z) {
        this.k = z;
    }

    public final void LJIIIIZZ(boolean z) {
        this.j = z;
    }

    public final void LJIIIZ(String str) {
        this.G = str;
    }

    public BaseHybridParamVo(boolean z, HybridType hybridType, String str, String str2, boolean z2, int i, boolean z3, String str3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, Integer num, boolean z9, boolean z10, String str4, boolean z11, boolean z12, boolean z13, boolean z14, String str5, String str6, Boolean bool, String str7, String str8, int i2, String str9, boolean z15, int i3, boolean z16, String injectJsonUrl, String str10, String str11) {
        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
        Intrinsics.checkNotNullParameter(injectJsonUrl, "injectJsonUrl");
        this.a = z;
        this.b = hybridType;
        this.c = str;
        this.d = str2;
        this.e = z2;
        this.f = i;
        this.g = z3;
        this.h = str3;
        this.i = z4;
        this.j = z5;
        this.k = z6;
        this.l = z7;
        this.f6173m = z8;
        this.n = num;
        this.o = z9;
        this.p = z10;
        this.q = str4;
        this.r = z11;
        this.s = z12;
        this.f6174t = z13;
        this.u = z14;
        this.v = str5;
        this.w = str6;
        this.x = bool;
        this.y = str7;
        this.z = str8;
        this.A = i2;
        this.B = str9;
        this.C = z15;
        this.D = i3;
        this.E = z16;
        this.F = injectJsonUrl;
        this.G = str10;
        this.H = str11;
    }
}
