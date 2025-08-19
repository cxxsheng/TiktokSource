package com.bytedance.android.annie.scheme.vo.refactor;

import X.C1538530q1w;
import X.C18DA;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.annie.scheme.convert.HybridTypeNew;
import com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class BaseHybridParamVoNew extends HybridSchemaParam {
    public static final Parcelable.Creator<BaseHybridParamVoNew> CREATOR = new Parcelable.Creator<BaseHybridParamVoNew>() { // from class: X.0q1v
        @Override // android.os.Parcelable.Creator
        public final BaseHybridParamVoNew[] newArray(int i) {
            return new BaseHybridParamVoNew[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BaseHybridParamVoNew createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            Boolean boolValueOf;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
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
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolValueOf = Boolean.valueOf(z6);
            }
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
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
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            return new BaseHybridParamVoNew(z, z2, z3, z4, z5, boolValueOf, string, z7, string2, string3, string4, z8, z9, string5, string6, string7, i, z10);
        }
    };
    public C18DA C1;

    @SerializedName("error_page_theme")
    public String H0;

    @SerializedName("_open_container_id")
    public String L0;

    @SerializedName("web_nested_scroll")
    public boolean P0;

    @SerializedName("hide_status_bar")
    public boolean R;

    @SerializedName("is_full_screen")
    public boolean S;

    @SerializedName("trans_status_bar")
    public boolean T;

    @SerializedName("pull_down_close")
    public boolean U;

    @SerializedName("enable_engine_view_scroll")
    public boolean V;

    @SerializedName("_close_after_open_success")
    public boolean V0;

    @SerializedName("is_out_url")
    public Boolean W;

    /* renamed from: X, reason: collision with root package name */
    @SerializedName("origin_schema")
    public String f5264X;

    /* renamed from: Y, reason: collision with root package name */
    @SerializedName("live_enable_view_remove")
    public boolean f5265Y;

    @SerializedName("loader_name")
    public String Z;

    @SerializedName("xbridge_register_strategy")
    public String b1;

    @SerializedName("web_bg_color")
    public String g1;

    @SerializedName("gradient_bg_color")
    public String p1;

    @SerializedName("gradient_color_percent")
    public int u1;

    @SerializedName("disable_webview_select_menus")
    public boolean v1;
    public final Lazy x1;
    public final Lazy y1;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.annie.scheme.vo.refactor.HybridSchemaParam, android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.R ? 1 : 0);
        out.writeInt(this.S ? 1 : 0);
        out.writeInt(this.T ? 1 : 0);
        out.writeInt(this.U ? 1 : 0);
        out.writeInt(this.V ? 1 : 0);
        Boolean bool = this.W;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            out.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        out.writeInt(iBooleanValue);
        out.writeString(this.f5264X);
        out.writeInt(this.f5265Y ? 1 : 0);
        out.writeString(this.Z);
        out.writeString(this.H0);
        out.writeString(this.L0);
        out.writeInt(this.P0 ? 1 : 0);
        out.writeInt(this.V0 ? 1 : 0);
        out.writeString(this.b1);
        out.writeString(this.g1);
        out.writeString(this.p1);
        out.writeInt(this.u1);
        out.writeInt(this.v1 ? 1 : 0);
    }

    public final boolean LIZ() {
        return this.V0;
    }

    public final boolean LIZIZ() {
        return this.v1;
    }

    public final boolean LIZJ() {
        return this.V;
    }

    public final boolean LIZLLL() {
        return this.f5265Y;
    }

    public final String LJ() {
        return this.H0;
    }

    public final String LJFF() {
        return this.p1;
    }

    public final int LJI() {
        return this.u1;
    }

    public final boolean LJII() {
        return this.R;
    }

    public final String LJIIIIZZ() {
        return this.Z;
    }

    public final String LJIIIZ() {
        return this.L0;
    }

    public final String LJIIJ() {
        return this.f5264X;
    }

    public final boolean LJIIJJI() {
        return this.U;
    }

    public final boolean LJIIL() {
        return this.T;
    }

    public final String LJIILIIL() {
        return this.g1;
    }

    public final boolean LJIILJJIL() {
        return this.P0;
    }

    public final String LJIILL() {
        return this.b1;
    }

    public final Boolean LJIILLIIL() {
        return this.W;
    }

    public final boolean isFullScreen() {
        return this.S;
    }

    /* loaded from: classes25.dex */
    public enum HybridType {
        H5,
        LYNX,
        HOST_H5;

        public final String toMonitorString() {
            if (this == LYNX) {
                return "lynx";
            }
            return "web";
        }
    }

    public BaseHybridParamVoNew() {
        this(false, false, false, false, false, Boolean.FALSE, "", false, "", "default", "", false, false, "all", "", "", 0, false);
    }

    public String toString() {
        return super.toString() + "BaseHybridParamVo(hideStatusBar=" + this.R + ", hybridType=" + this.a + ", pullDownClose=" + this.U + ", enableEngineViewScroll=" + this.V + ", isOutUrl=" + this.W + ", url=" + getUrl() + ", originSchema=" + this.f5264X + ", loaderName='" + this.Z + "', fallbackSchema=" + this.c + ", webBgColor=" + this.g1 + ", gradientBgColor=" + this.p1 + ", gradientColorPercent=" + this.u1 + ')';
    }

    public final void LJIJ(boolean z) {
        this.V0 = z;
    }

    public final void LJIJI(boolean z) {
        this.f5265Y = z;
    }

    public final void LJIJJLI(boolean z) {
        this.S = z;
    }

    public final void LJIL(String str) {
        this.p1 = str;
    }

    public final void LJJ(int i) {
        this.u1 = i;
    }

    public final void LJJI(boolean z) {
        this.R = z;
    }

    public final void LJJIII(String str) {
        this.f5264X = str;
    }

    public final void LJJIIJ(Boolean bool) {
        this.W = bool;
    }

    public final void LJJIIJZLJL(boolean z) {
        this.U = z;
    }

    public final void LJJIIZ(boolean z) {
        this.T = z;
    }

    public final void LJJIIZI(String str) {
        this.g1 = str;
    }

    public final void LJIJJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.H0 = str;
    }

    public final void LJJIFFI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.Z = str;
    }

    public final void LJJII(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.L0 = str;
    }

    public void LJIIZILJ(C1538530q1w c1538530q1w) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String string;
        boolean z7;
        boolean z8;
        HybridKitType hybridKitType;
        boolean z9;
        boolean z10;
        boolean z11;
        C18DA c18da = c1538530q1w.LJ;
        if (c18da == null) {
            c18da = new C18DA(c1538530q1w.LIZ, c1538530q1w.LIZIZ, c1538530q1w.LIZJ);
        }
        this.C1 = c18da;
        String str = c1538530q1w.LIZ;
        if (str == null) {
            str = (String) c18da.LIZIZ("", "url");
        }
        Object objLIZIZ = c18da.LIZIZ("", "enter_from");
        Object objLIZIZ2 = c18da.LIZIZ("", "is_out_url");
        if (((Number) c18da.LIZIZ(0, "hide_status_bar")).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (((Number) c18da.LIZIZ(0, "pull_down_close")).intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (((Number) c18da.LIZIZ(0, "enable_pull_down_close")).intValue() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (((Number) c18da.LIZIZ(0, "enable_engine_view_scroll")).intValue() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (((Number) c18da.LIZIZ(0, "live_enable_view_remove")).intValue() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        ((Number) c18da.LIZIZ(0, "enable_prefetch")).intValue();
        String str2 = (String) c18da.LIZIZ("", "loader_name");
        String str3 = (String) c18da.LIZIZ("default", "error_page_theme");
        boolean zBooleanValue = ((Boolean) c18da.LIZIZ(Boolean.TRUE, "bundle_live_webview_offline_enable")).booleanValue();
        String str4 = (String) c18da.LIZIZ("", "_open_container_id");
        if (((Number) c18da.LIZIZ(0, "_close_after_open_success")).intValue() == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        String str5 = (String) c18da.LIZIZ("", "fallback_url");
        String str6 = (String) c18da.LIZIZ("", "bundle_fallback_url");
        String str7 = (String) c18da.LIZIZ("all", "xbridge_register_strategy");
        Uri uri = c1538530q1w.LIZIZ;
        if (uri == null || (string = uri.toString()) == null) {
            string = "";
        }
        boolean zBooleanValue2 = ((Boolean) c18da.LIZIZ(Boolean.FALSE, "is_fullScreen")).booleanValue();
        if (((Number) c18da.LIZIZ(0, "trans_status_bar")).intValue() == 1) {
            z7 = true;
        } else {
            z7 = false;
        }
        int iIntValue = ((Number) c18da.LIZIZ(-1, "preset_width_px")).intValue();
        int iIntValue2 = ((Number) c18da.LIZIZ(0, "lynx_thread")).intValue();
        String str8 = (String) c18da.LIZIZ("", "web_bg_color");
        String str9 = (String) c18da.LIZIZ("", "gradient_bg_color");
        int iIntValue3 = ((Number) c18da.LIZIZ(0, "gradient_color_percent")).intValue();
        if (((Number) c18da.LIZIZ(0, "disable_webview_select_menus")).intValue() == 1) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (c1538530q1w.LIZLLL == HybridTypeNew.Lynx) {
            hybridKitType = HybridKitType.LYNX;
        } else {
            hybridKitType = HybridKitType.WEB;
        }
        Intrinsics.checkNotNullParameter(hybridKitType, "<set-?>");
        this.a = hybridKitType;
        this.R = z;
        if (!z2 && !z3) {
            z9 = false;
        } else {
            z9 = true;
        }
        this.U = z9;
        this.V = z4;
        if (!Intrinsics.areEqual("is_from_out_scene", objLIZIZ2) && !Intrinsics.areEqual("deeplink", objLIZIZ)) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.W = Boolean.valueOf(z10);
        this.f5264X = string;
        this.f5265Y = z5;
        this.Z = str2;
        this.H0 = str3;
        this.L0 = str4;
        this.V0 = z6;
        this.b1 = str7;
        if (str5.length() != 0) {
            str6 = str5;
        }
        Intrinsics.checkNotNullParameter(str6, "<set-?>");
        this.c = str6;
        this.S = zBooleanValue2;
        this.T = z7;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
        this.f = !zBooleanValue;
        this.y = iIntValue;
        this.D = iIntValue2;
        this.g1 = str8;
        if (((Number) c18da.LIZIZ(0, "web_nested_scroll")).intValue() == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.P0 = z11;
        this.p1 = str9;
        this.u1 = iIntValue3;
        this.v1 = z8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseHybridParamVoNew(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Boolean bool, String str, boolean z6, String loaderName, String errorPageTheme, String openContainerID, boolean z7, boolean z8, String xBridgeRegisterStrategy, String str2, String str3, int i, boolean z9) {
        super(HybridKitType.WEB, "", "", "hybridkit_default_bid", false, false, false, false, false, false, null, false, 1, "", "", false, false, null, false, "default_lynx_group", "", null, null, "", -1, -1, false, true, "", 0, true, false, 0, -1, "", false, false, 0, false, "", false, true, false);
        Intrinsics.checkNotNullParameter(loaderName, "loaderName");
        Intrinsics.checkNotNullParameter(errorPageTheme, "errorPageTheme");
        Intrinsics.checkNotNullParameter(openContainerID, "openContainerID");
        Intrinsics.checkNotNullParameter(xBridgeRegisterStrategy, "xBridgeRegisterStrategy");
        this.R = z;
        this.S = z2;
        this.T = z3;
        this.U = z4;
        this.V = z5;
        this.W = bool;
        this.f5264X = str;
        this.f5265Y = z6;
        this.Z = loaderName;
        this.H0 = errorPageTheme;
        this.L0 = openContainerID;
        this.P0 = z7;
        this.V0 = z8;
        this.b1 = xBridgeRegisterStrategy;
        this.g1 = str2;
        this.p1 = str3;
        this.u1 = i;
        this.v1 = z9;
        this.x1 = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 4));
        this.y1 = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 25));
    }
}
