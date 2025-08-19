package com.bytedance.android.annie.scheme.vo.refactor;

import X.C1484260ocP;
import X.C1538530q1w;
import X.C18DA;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.FragmentParamVoNew;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public class FragmentParamVoNew extends CardParamVoNew {
    public static final Parcelable.Creator<FragmentParamVoNew> CREATOR = new Parcelable.Creator<FragmentParamVoNew>() { // from class: X.0oZ6
        @Override // android.os.Parcelable.Creator
        public final FragmentParamVoNew[] newArray(int i) {
            return new FragmentParamVoNew[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FragmentParamVoNew createFromParcel(Parcel parcel) {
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
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            BaseHybridParamVoNew.HybridType hybridTypeValueOf = BaseHybridParamVoNew.HybridType.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string = parcel.readString();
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
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i = parcel.readInt();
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
            if (parcel.readInt() != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            int i2 = parcel.readInt();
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
            if (parcel.readInt() != 0) {
                z17 = true;
            } else {
                z17 = false;
            }
            String string7 = parcel.readString();
            if (parcel.readInt() != 0) {
                z18 = true;
            } else {
                z18 = false;
            }
            float f = parcel.readFloat();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            if (parcel.readInt() != 0) {
                z19 = true;
            } else {
                z19 = false;
            }
            return new FragmentParamVoNew(z, hybridTypeValueOf, z2, string, z3, z4, z5, z6, z7, z8, z9, string2, string3, string4, i, z10, z11, z12, i2, z13, z14, string5, string6, z15, i3, z16, z17, string7, z18, f, string8, string9, string10, z19);
        }
    };

    @SerializedName("title_color")
    public String A4;

    @SerializedName("nav_bar_color")
    public String B4;

    @SerializedName("disable_input_scroll")
    public boolean C4;

    @SerializedName("android_soft_input_mode")
    public int D4;

    @SerializedName("lazy_load")
    public boolean E4;

    @SerializedName("enable_card_cache")
    public boolean F4;

    @SerializedName("use_received_title")
    public boolean G3;

    @SerializedName("prerender_cache_key")
    public String G4;

    @SerializedName("hybrid_type")
    public BaseHybridParamVoNew.HybridType H3;

    @SerializedName("enable_pad_adapter")
    public boolean H4;

    @SerializedName("pad_ratio")
    public float I4;

    @SerializedName("container_bg_color")
    public String J4;

    @SerializedName("page_tag")
    public String K4;

    @SerializedName("launch_mode")
    public String L4;

    @SerializedName("is_pull_popup")
    public boolean M4;

    @SerializedName("pull_down_indicator_not_show")
    public boolean P3;

    @SerializedName("pull_down_indicator_color")
    public String V3;

    @SerializedName("show_close")
    public boolean b4;

    @SerializedName("show_back")
    public boolean k4;

    @SerializedName("enable_share")
    public boolean l4;

    @SerializedName("forbid_right_back")
    public boolean m4;

    @SerializedName("hide_nav_bar")
    public boolean n4;

    @SerializedName("is_pop_up")
    public boolean o4;

    @SerializedName("is_real_fullscreen")
    public boolean p4;

    @SerializedName("status_bar_color")
    public String q4;

    @SerializedName("status_bar_bg_color")
    public String r4;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String s4;

    @SerializedName("bundle_web_bg_color")
    public int t4;

    @SerializedName("hide_loading")
    public boolean u4;

    @SerializedName("support_exchange_theme")
    public boolean v4;

    @SerializedName("close_position_right")
    public boolean w4;

    @SerializedName("icon_theme")
    public int x4;

    @SerializedName("auto_show_nav_bar")
    public boolean y4;

    @SerializedName("show_float_live")
    public boolean z4;

    @Override // com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew, com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew, com.bytedance.android.annie.scheme.vo.refactor.HybridSchemaParam, android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.G3 ? 1 : 0);
        out.writeString(this.H3.name());
        out.writeInt(this.P3 ? 1 : 0);
        out.writeString(this.V3);
        out.writeInt(this.b4 ? 1 : 0);
        out.writeInt(this.k4 ? 1 : 0);
        out.writeInt(this.l4 ? 1 : 0);
        out.writeInt(this.m4 ? 1 : 0);
        out.writeInt(this.n4 ? 1 : 0);
        out.writeInt(this.o4 ? 1 : 0);
        out.writeInt(this.p4 ? 1 : 0);
        out.writeString(this.q4);
        out.writeString(this.r4);
        out.writeString(this.s4);
        out.writeInt(this.t4);
        out.writeInt(this.u4 ? 1 : 0);
        out.writeInt(this.v4 ? 1 : 0);
        out.writeInt(this.w4 ? 1 : 0);
        out.writeInt(this.x4);
        out.writeInt(this.y4 ? 1 : 0);
        out.writeInt(this.z4 ? 1 : 0);
        out.writeString(this.A4);
        out.writeString(this.B4);
        out.writeInt(this.C4 ? 1 : 0);
        out.writeInt(this.D4);
        out.writeInt(this.E4 ? 1 : 0);
        out.writeInt(this.F4 ? 1 : 0);
        out.writeString(this.G4);
        out.writeInt(this.H4 ? 1 : 0);
        out.writeFloat(this.I4);
        out.writeString(this.J4);
        out.writeString(this.K4);
        out.writeString(this.L4);
        out.writeInt(this.M4 ? 1 : 0);
    }

    public final int LJJLJLI() {
        return this.D4;
    }

    public final boolean LJJLL() {
        return this.y4;
    }

    public final int LJJZ() {
        return this.t4;
    }

    public final boolean LJJZZI() {
        return this.w4;
    }

    public final String LJJZZIII() {
        return this.J4;
    }

    public final boolean LJL() {
        return this.C4;
    }

    public final boolean LJLI() {
        return this.F4;
    }

    public final boolean LJLIIIL() {
        return this.H4;
    }

    public final boolean LJLIIL() {
        return this.l4;
    }

    public final boolean LJLIL() {
        return this.m4;
    }

    public final boolean LJLILLLLZI() {
        return this.u4;
    }

    public final boolean LJLJJI() {
        return this.n4;
    }

    public final BaseHybridParamVoNew.HybridType LJLJJL() {
        return this.H3;
    }

    public final int LJLJJLL() {
        return this.x4;
    }

    public final String LJLJL() {
        return this.V3;
    }

    public final String LJLJLJ() {
        return this.L4;
    }

    public final boolean LJLJLLL() {
        return this.E4;
    }

    public final String LJLL() {
        return this.B4;
    }

    public final float LJLLI() {
        return this.I4;
    }

    public final String LJLLILLLL() {
        return this.K4;
    }

    public final String LJLLJ() {
        return this.G4;
    }

    public final boolean LJLLL() {
        return this.P3;
    }

    public final boolean LJLLLL() {
        return this.k4;
    }

    public final boolean LJLLLLLL() {
        return this.b4;
    }

    public final boolean LJLZ() {
        return this.z4;
    }

    public final String LJZI() {
        return this.r4;
    }

    public final String LJZL() {
        return this.q4;
    }

    public final boolean LL() {
        return this.v4;
    }

    public final String LLD() {
        return this.s4;
    }

    public final String LLF() {
        return this.A4;
    }

    public final boolean LLFF() {
        return this.G3;
    }

    public final boolean LLFFF() {
        return this.o4;
    }

    public final boolean LLI() {
        return this.M4;
    }

    public final boolean LLIFFJFJJ() {
        return this.p4;
    }

    public FragmentParamVoNew() {
        this(false, BaseHybridParamVoNew.HybridType.H5, true, "", false, false, false, false, false, false, false, "", "", "", -1, true, false, true, 0, false, false, "", "", false, -1, false, false, "", false, 0.0f, "", "", "", false);
    }

    @Override // com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew, com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew
    public String toString() {
        return super.toString() + "FragmentParamVo(useReceivedTitle=" + this.G3 + ", hybridType=" + this.H3 + ", pullDownIndicatorNotShow=" + this.P3 + ", indicatorColor=" + this.V3 + ", showClose=" + this.b4 + ", showBack=" + this.k4 + ", enableShare=" + this.l4 + ", forbidRightBack=" + this.m4 + ", hideNavBar=" + this.n4 + ", isPopUp=" + this.o4 + ", isFullScreen=" + isFullScreen() + ", transStatusBar=" + LJIIL() + ", statusBarColor=" + this.q4 + ", statusBarBgColor=" + this.r4 + ", title=" + this.s4 + ", bundleWebBgColor=" + this.t4 + ", hideLoading=" + this.u4 + ", supportExchangeTheme=" + this.v4 + ", closePositionRight=" + this.w4 + ", iconTheme=" + this.x4 + ", autoShowNavBar=" + this.y4 + ", showFloatLive=" + this.z4 + ", disableInputScroll=" + this.C4 + ", androidSoftInputMode=" + this.D4 + ", enablePadAdapter=" + this.H4 + ", padRatio=" + this.I4 + ", containerBgColor='" + this.J4 + "', isPullUpPopup=" + this.M4 + ')';
    }

    public final void LLII(int i) {
        this.D4 = i;
    }

    public final void LLIIII(boolean z) {
        this.y4 = z;
    }

    public final void LLIIIILZ(int i) {
        this.t4 = i;
    }

    public final void LLIIIJ(boolean z) {
        this.w4 = z;
    }

    public final void LLIIJI(boolean z) {
        this.C4 = z;
    }

    public final void LLIIJLIL(boolean z) {
        this.F4 = z;
    }

    public final void LLIIL(boolean z) {
        this.H4 = z;
    }

    public final void LLIILII(boolean z) {
        this.l4 = z;
    }

    public final void LLIILZL(boolean z) {
        this.m4 = z;
    }

    public final void LLIIZ(boolean z) {
        this.u4 = z;
    }

    public final void LLIL(boolean z) {
        this.n4 = z;
    }

    public final void LLILIL(int i) {
        this.x4 = i;
    }

    public final void LLILL(String str) {
        this.V3 = str;
    }

    public final void LLILLJJLI(boolean z) {
        this.E4 = z;
    }

    public final void LLILLL(float f) {
        this.I4 = f;
    }

    public final void LLILZIL(boolean z) {
        this.o4 = z;
    }

    public final void LLILZLL(boolean z) {
        this.P3 = z;
    }

    public final void LLIZ(boolean z) {
        this.M4 = z;
    }

    public final void LLIZLLLIL(boolean z) {
        this.p4 = z;
    }

    public final void LLJ(boolean z) {
        this.k4 = z;
    }

    public final void LLJI(boolean z) {
        this.b4 = z;
    }

    public final void LLJIJIL(boolean z) {
        this.z4 = z;
    }

    public final void LLJILJIL(String str) {
        this.r4 = str;
    }

    public final void LLJILJILJ(String str) {
        this.q4 = str;
    }

    public final void LLJILLL(boolean z) {
        this.v4 = z;
    }

    public final void LLJJ(String str) {
        this.s4 = str;
    }

    public final void LLJJI(boolean z) {
        this.G3 = z;
    }

    public final void LLIIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.J4 = str;
    }

    public final void LLILII(BaseHybridParamVoNew.HybridType hybridType) {
        Intrinsics.checkNotNullParameter(hybridType, "<set-?>");
        this.H3 = hybridType;
    }

    public final void LLILLIZIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.L4 = str;
    }

    public final void LLILZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.K4 = str;
    }

    @Override // com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew, com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew
    public void LJIIZILJ(C1538530q1w c1538530q1w) {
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
        super.LJIIZILJ(c1538530q1w);
        C18DA c18da = this.C1;
        if (c18da != null) {
            boolean zBooleanValue = ((Boolean) c18da.LIZIZ(Boolean.FALSE, "bundle_user_webview_title")).booleanValue();
            String str = (String) c18da.LIZIZ("", "status_bar_color");
            String str2 = (String) c18da.LIZIZ("", "status_font_mode");
            String str3 = (String) c18da.LIZIZ("", "status_bar_bg_color");
            int iIntValue = ((Number) c18da.LIZIZ(-1, "bundle_web_view_background_color")).intValue();
            String str4 = (String) c18da.LIZIZ("", "pull_down_indicator_color");
            String str5 = (String) c18da.LIZIZ("", MiPushMessage.KEY_TITLE);
            if (((Number) c18da.LIZIZ(0, "pull_down_indicator_not_show")).intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (((Number) c18da.LIZIZ(1, "hide_loading")).intValue() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((Number) c18da.LIZIZ(0, "show_close")).intValue() == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (((Number) c18da.LIZIZ(0, "hide_nav_bar")).intValue() == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (((Number) c18da.LIZIZ(0, "enable_share")).intValue() == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (((Number) c18da.LIZIZ(0, "show_back")).intValue() == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (((Number) c18da.LIZIZ(0, "forbid_right_back")).intValue() == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (((Number) c18da.LIZIZ(0, "disable_back_press")).intValue() == 1) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z14 = true;
            if (((Number) c18da.LIZIZ(0, "support_exchange_theme")).intValue() != 1) {
                z14 = false;
            }
            int iIntValue2 = ((Number) c18da.LIZIZ(0, "icon_theme")).intValue();
            String str6 = (String) c18da.LIZIZ("", "title_color");
            String str7 = (String) c18da.LIZIZ("", "nav_bar_color");
            if (((Number) c18da.LIZIZ(0, "show_float_live")).intValue() == 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (((Number) c18da.LIZIZ(0, "auto_show_nav_bar")).intValue() == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z15 = true;
            if (((Number) c18da.LIZIZ(0, "disable_input_scroll")).intValue() != 1) {
                z15 = false;
            }
            int iIntValue3 = ((Number) c18da.LIZIZ(-1, "android_soft_input_mode")).intValue();
            if (((Number) c18da.LIZIZ(0, "lazy_load")).intValue() == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (((Number) c18da.LIZIZ(0, "enable_card_cache")).intValue() == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            String str8 = (String) c18da.LIZIZ("", "prerender_cache_key");
            boolean z16 = true;
            if (((Number) c18da.LIZIZ(0, "enable_pad_adapter")).intValue() != 1) {
                z16 = false;
            }
            float fFloatValue = ((Number) c18da.LIZIZ(Float.valueOf(0.47368422f), "pad_ratio")).floatValue();
            String str9 = (String) c18da.LIZIZ("", "container_bg_color");
            CharSequence charSequenceRelease = (CharSequence) c18da.LIZIZ("", "page_tag");
            if (StringsKt__StringsKt.isBlank(charSequenceRelease)) {
                String url = getUrl();
                Intrinsics.checkNotNullParameter(url, "url");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("begin generator url ");
                sb.append(url);
                C1484260ocP.LIZLLL("FullScreenPageRecord", StringBuilderCache.release(sb), true);
                StringsKt__StringsKt.isBlank(url);
                Uri uri = Uri.parse(url);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(uri.getHost());
                sb2.append(uri.getPath());
                charSequenceRelease = StringBuilderCache.release(sb2);
            }
            String str10 = (String) charSequenceRelease;
            String str11 = (String) c18da.LIZIZ("", "launch_mode");
            if (Intrinsics.areEqual(str2, "dark")) {
                str2 = "black";
            } else if (Intrinsics.areEqual(str2, "light")) {
                str2 = "white";
            } else if (!(!StringsKt__StringsKt.isBlank(str2))) {
                str2 = str;
            }
            this.G3 = zBooleanValue;
            this.P3 = z;
            this.V3 = str4;
            this.b4 = z3;
            this.k4 = z6;
            this.l4 = z5;
            if (!z7 && !z8) {
                z13 = false;
            } else {
                z13 = true;
            }
            this.m4 = z13;
            this.n4 = z4;
            this.q4 = str2;
            this.r4 = str3;
            this.s4 = str5;
            this.t4 = iIntValue;
            this.u4 = z2;
            this.v4 = z14;
            this.x4 = iIntValue2;
            this.A4 = C18DA.LIZ(str6);
            this.B4 = C18DA.LIZ(str7);
            this.y4 = z10;
            this.z4 = z9;
            this.C4 = z15;
            this.D4 = iIntValue3;
            this.E4 = z11;
            this.F4 = z12;
            this.G4 = str8;
            this.H4 = z16;
            this.I4 = fFloatValue;
            this.J4 = C18DA.LIZ(str9);
            this.K4 = str10;
            this.L4 = str11;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentParamVoNew(boolean z, BaseHybridParamVoNew.HybridType hybridType, boolean z2, String str, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, String str2, String str3, String str4, int i, boolean z10, boolean z11, boolean z12, int i2, boolean z13, boolean z14, String str5, String str6, boolean z15, int i3, boolean z16, boolean z17, String prerenderCacheKey, boolean z18, float f, String containerBgColor, String pageTag, String launchMode, boolean z19) {
        super(PageType.CARD, false, "", false, false, false, false, null, false, false, "", false, false, "", false, "", "", 0, "", false);
        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
        Intrinsics.checkNotNullParameter(prerenderCacheKey, "prerenderCacheKey");
        Intrinsics.checkNotNullParameter(containerBgColor, "containerBgColor");
        Intrinsics.checkNotNullParameter(pageTag, "pageTag");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        this.G3 = z;
        this.H3 = hybridType;
        this.P3 = z2;
        this.V3 = str;
        this.b4 = z3;
        this.k4 = z4;
        this.l4 = z5;
        this.m4 = z6;
        this.n4 = z7;
        this.o4 = z8;
        this.p4 = z9;
        this.q4 = str2;
        this.r4 = str3;
        this.s4 = str4;
        this.t4 = i;
        this.u4 = z10;
        this.v4 = z11;
        this.w4 = z12;
        this.x4 = i2;
        this.y4 = z13;
        this.z4 = z14;
        this.A4 = str5;
        this.B4 = str6;
        this.C4 = z15;
        this.D4 = i3;
        this.E4 = z16;
        this.F4 = z17;
        this.G4 = prerenderCacheKey;
        this.H4 = z18;
        this.I4 = f;
        this.J4 = containerBgColor;
        this.K4 = pageTag;
        this.L4 = launchMode;
        this.M4 = z19;
    }
}
