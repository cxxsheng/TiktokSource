package com.bytedance.android.annie.scheme.vo.refactor;

import X.C1538530q1w;
import X.C18DA;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.PageType;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class CardParamVoNew extends BaseHybridParamVoNew {
    public static final Parcelable.Creator<CardParamVoNew> CREATOR = new Parcelable.Creator<CardParamVoNew>() { // from class: X.0q1X
        @Override // android.os.Parcelable.Creator
        public final CardParamVoNew[] newArray(int i) {
            return new CardParamVoNew[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CardParamVoNew createFromParcel(Parcel parcel) {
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
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            PageType pageTypeValueOf = PageType.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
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
            String string2 = parcel.readString();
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
            String string3 = parcel.readString();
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
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            int i = parcel.readInt();
            String string7 = parcel.readString();
            if (parcel.readInt() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            return new CardParamVoNew(pageTypeValueOf, z, string, z2, z3, z4, z5, string2, z6, z7, string3, z8, z9, string4, z10, string5, string6, i, string7, z11);
        }
    };

    @SerializedName("lock_resource")
    public boolean C2;

    @SerializedName("use_screen_height")
    public boolean C3;

    @SerializedName("forest_session_id")
    public String G2;

    @SerializedName("page_type")
    public PageType H1;

    @SerializedName("screen_size_adaptation")
    public boolean H2;

    @SerializedName("enable_app_cache")
    public boolean L1;

    @SerializedName("head_str")
    public String P1;

    @SerializedName("monitor_report_perf")
    public String P2;

    @SerializedName("load_no_cache")
    public boolean T1;

    @SerializedName("forest_download_engine")
    public String T2;

    @SerializedName("disable_host_jsb_method")
    public boolean V1;

    @SerializedName("web_forest_mode")
    public int V2;

    @SerializedName("disable_thread_spread")
    public boolean b2;

    @SerializedName("create_view_async")
    public boolean g2;

    @SerializedName("referer")
    public String o3;

    @SerializedName("enable_font_scale")
    public String p2;

    @SerializedName("enable_view_zoom")
    public boolean u2;

    @SerializedName("hide_poster")
    public boolean v2;

    @SerializedName(Scene.SCENE_SERVICE)
    public String x2;

    @SerializedName("enable_code_cache")
    public boolean y2;

    @Override // com.bytedance.android.annie.scheme.vo.refactor.HybridSchemaParam, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew, com.bytedance.android.annie.scheme.vo.refactor.HybridSchemaParam, android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.H1.name());
        out.writeInt(this.L1 ? 1 : 0);
        out.writeString(this.P1);
        out.writeInt(this.T1 ? 1 : 0);
        out.writeInt(this.V1 ? 1 : 0);
        out.writeInt(this.b2 ? 1 : 0);
        out.writeInt(this.g2 ? 1 : 0);
        out.writeString(this.p2);
        out.writeInt(this.u2 ? 1 : 0);
        out.writeInt(this.v2 ? 1 : 0);
        out.writeString(this.x2);
        out.writeInt(this.y2 ? 1 : 0);
        out.writeInt(this.C2 ? 1 : 0);
        out.writeString(this.G2);
        out.writeInt(this.H2 ? 1 : 0);
        out.writeString(this.P2);
        out.writeString(this.T2);
        out.writeInt(this.V2);
        out.writeString(this.o3);
        out.writeInt(this.C3 ? 1 : 0);
    }

    public final boolean LJJIJ() {
        return this.g2;
    }

    public final boolean LJJIJIIJI() {
        return this.V1;
    }

    public final boolean LJJIJIIJIL() {
        return this.b2;
    }

    public final boolean LJJIJIL() {
        return this.L1;
    }

    public final boolean LJJIJL() {
        return this.y2;
    }

    public final String LJJIJLIJ() {
        return this.p2;
    }

    public final boolean LJJIL() {
        return this.C2;
    }

    public final boolean LJJIZ() {
        return this.u2;
    }

    public final String LJJJ() {
        return this.T2;
    }

    public final String LJJJI() {
        return this.G2;
    }

    public final String LJJJIL() {
        return this.P1;
    }

    public final boolean LJJJJ() {
        return this.v2;
    }

    public final boolean LJJJJI() {
        return this.T1;
    }

    public final String LJJJJIZL() {
        return this.P2;
    }

    public final PageType LJJJJJ() {
        return this.H1;
    }

    public final String LJJJJJL() {
        return this.o3;
    }

    public final String LJJJJL() {
        return this.x2;
    }

    public final boolean LJJJJLL() {
        return this.C3;
    }

    public final int LJJJJZ() {
        return this.V2;
    }

    public final boolean LJJJJZI() {
        return this.H2;
    }

    public CardParamVoNew() {
        this(PageType.CARD, false, "", false, false, false, false, null, false, false, "", false, false, "", false, "", "", 0, "", false);
    }

    @Override // com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("\nCardParamVo(enableAppCache=");
        sb.append(this.L1);
        sb.append(", headStr=");
        sb.append(this.P1);
        sb.append(", loadNoCache=");
        sb.append(this.T1);
        sb.append(", offlineEnable=");
        sb.append(!this.f);
        sb.append(", disableHostJsbMethod=");
        sb.append(this.V1);
        sb.append(", referer=");
        sb.append(this.o3);
        sb.append(", disableThreadSpread=");
        sb.append(this.b2);
        sb.append(", presetWidth=");
        sb.append(this.y);
        sb.append(", createViewAsync=");
        sb.append(this.g2);
        sb.append(", isSetScreenSize=");
        sb.append(this.H2);
        sb.append(", monitorReportPerf=");
        sb.append(this.P2);
        sb.append(", enableFontScale=");
        sb.append(this.p2);
        sb.append(", enableViewZoom=");
        sb.append(this.u2);
        sb.append(", hidePoster=");
        sb.append(this.v2);
        sb.append(", enableCodeCache=");
        sb.append(this.y2);
        sb.append(", forestSessionID=");
        sb.append(this.G2);
        sb.append(", enableResourceLock=");
        sb.append(this.C2);
        sb.append(", useScreenHeight=");
        sb.append(this.C3);
        sb.append(')');
        return sb.toString();
    }

    public final void LJJJLIIL(boolean z) {
        this.g2 = z;
    }

    public final void LJJJLL(boolean z) {
        this.V1 = z;
    }

    public final void LJJJLZIJ(boolean z) {
        this.b2 = z;
    }

    public final void LJJJZ(boolean z) {
        this.L1 = z;
    }

    public final void LJJL(boolean z) {
        this.y2 = z;
    }

    public final void LJJLI(String str) {
        this.p2 = str;
    }

    public final void LJJLIIIIJ(boolean z) {
        this.C2 = z;
    }

    public final void LJJLIIIJ(boolean z) {
        this.u2 = z;
    }

    public final void LJJLIIIJILLIZJL(String str) {
        this.G2 = str;
    }

    public final void LJJLIIIJJI(String str) {
        this.P1 = str;
    }

    public final void LJJLIIIJJIZ(boolean z) {
        this.v2 = z;
    }

    public final void LJJLIIIJL(boolean z) {
        this.T1 = z;
    }

    public final void LJJLIIIJLJLI(String str) {
        this.P2 = str;
    }

    public final void LJJLIIJ(String str) {
        this.o3 = str;
    }

    public final void LJJLIL(String str) {
        this.x2 = str;
    }

    public final void LJJLJ(boolean z) {
        this.H2 = z;
    }

    public final void LJJLIIIJLLLLLLLZ(PageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "<set-?>");
        this.H1 = pageType;
    }

    @Override // com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew
    public void LJIIZILJ(C1538530q1w c1538530q1w) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        super.LJIIZILJ(c1538530q1w);
        C18DA c18da = this.C1;
        if (c18da != null) {
            String str = (String) c18da.LIZIZ("", "referer");
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) c18da.LIZIZ(bool, "bundle_enable_app_cache")).booleanValue();
            String str2 = (String) c18da.LIZIZ("", "wap_headers");
            boolean zBooleanValue2 = ((Boolean) c18da.LIZIZ(bool, "bundle_load_no_cache")).booleanValue();
            if (((Number) c18da.LIZIZ(0, "disable_host_jsb_method")).intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (((Number) c18da.LIZIZ(0, "disable_thread_spread")).intValue() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((Number) c18da.LIZIZ(0, "create_view_sync")).intValue() == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            String str3 = (String) c18da.LIZIZ("", "enable_font_scale");
            if (((Number) c18da.LIZIZ(0, "enable_view_zoom")).intValue() == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (((Number) c18da.LIZIZ(0, "hide_system_video_poster")).intValue() == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            String str4 = (String) c18da.LIZIZ("", "is_out_scene");
            if (((Number) c18da.LIZIZ(0, "enable_code_cache")).intValue() == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (((Number) c18da.LIZIZ(0, "lock_resource")).intValue() == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            String str5 = (String) c18da.LIZIZ("", "forest_session_id");
            boolean z9 = true;
            if (((Number) c18da.LIZIZ(0, "screen_size_adaptation")).intValue() != 1) {
                z9 = false;
            }
            String str6 = (String) c18da.LIZIZ("", "monitor_report_perf");
            String str7 = (String) c18da.LIZIZ("ttnet", "forest_download_engine");
            int iIntValue = ((Number) c18da.LIZIZ(0, "web_forest_mode")).intValue();
            if (((Number) c18da.LIZIZ(0, "use_screen_height")).intValue() == 1) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.L1 = zBooleanValue;
            this.P1 = str2;
            this.T1 = zBooleanValue2;
            this.V1 = z;
            this.b2 = z2;
            this.g2 = z3;
            this.p2 = str3;
            this.u2 = z4;
            this.v2 = z5;
            this.x2 = str4;
            this.y2 = z6;
            this.C2 = z7;
            this.G2 = str5;
            this.H2 = z9;
            this.P2 = str6;
            this.o3 = str;
            if (ResourceLoaderHelper.LJFF(getUrl())) {
                str7 = "downloader";
            }
            this.T2 = str7;
            this.V2 = iIntValue;
            this.C3 = z8;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardParamVoNew(PageType pageType, boolean z, String str, boolean z2, boolean z3, boolean z4, boolean z5, String str2, boolean z6, boolean z7, String str3, boolean z8, boolean z9, String str4, boolean z10, String str5, String forestDownloadEngine, int i, String str6, boolean z11) {
        super(false, false, false, false, false, Boolean.FALSE, "", false, "", "default", "", false, false, "all", "", "", 0, false);
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(forestDownloadEngine, "forestDownloadEngine");
        this.H1 = pageType;
        this.L1 = z;
        this.P1 = str;
        this.T1 = z2;
        this.V1 = z3;
        this.b2 = z4;
        this.g2 = z5;
        this.p2 = str2;
        this.u2 = z6;
        this.v2 = z7;
        this.x2 = str3;
        this.y2 = z8;
        this.C2 = z9;
        this.G2 = str4;
        this.H2 = z10;
        this.P2 = str5;
        this.T2 = forestDownloadEngine;
        this.V2 = i;
        this.o3 = str6;
        this.C3 = z11;
    }
}
