package X;

import com.bytedance.locallife.model.album.AlbumPageInfo;
import com.bytedance.locallife.model.album.TabInfo;
import com.bytedance.locallife.model.response.BaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16H8, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16H8 extends BaseResponse {

    @SerializedName("tab_info")
    public final List<TabInfo> a;

    @SerializedName("category_info")
    public final AlbumPageInfo b;

    @SerializedName("photos_report_schema")
    public final String c;

    @SerializedName("gallery_header_lynx_schema")
    public final String d;

    @SerializedName("gallery_bottom_lynx_schema")
    public final String e;

    @SerializedName("max_report_number")
    public Integer f;

    @SerializedName("lynx_top_bar_url")
    public String g;

    @SerializedName("lynx_top_bar_data")
    public String h;

    @SerializedName("lynx_bottom_bar_url")
    public String i;

    @SerializedName("lynx_bottom_bar_data")
    public String j;

    @SerializedName("hide_album_upload_button")
    public boolean k;

    @SerializedName("page_type_info")
    public List<Object> l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("video_struct")
    public List<Object> f4276m;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16H8)) {
            return false;
        }
        C16H8 c16h8 = (C16H8) obj;
        return Intrinsics.areEqual(this.a, c16h8.a) && Intrinsics.areEqual(this.b, c16h8.b) && Intrinsics.areEqual(this.c, c16h8.c) && Intrinsics.areEqual(this.d, c16h8.d) && Intrinsics.areEqual(this.e, c16h8.e) && Intrinsics.areEqual(this.f, c16h8.f) && Intrinsics.areEqual(this.g, c16h8.g) && Intrinsics.areEqual(this.h, c16h8.h) && Intrinsics.areEqual(this.i, c16h8.i) && Intrinsics.areEqual(this.j, c16h8.j) && this.k == c16h8.k && Intrinsics.areEqual(this.l, c16h8.l) && Intrinsics.areEqual(this.f4276m, c16h8.f4276m);
    }

    public final int hashCode() {
        List<TabInfo> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        AlbumPageInfo albumPageInfo = this.b;
        int iHashCode2 = (iHashCode + (albumPageInfo == null ? 0 : albumPageInfo.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.j;
        int iHashCode10 = (((iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.k ? 1231 : 1237)) * 31;
        List<Object> list2 = this.l;
        int iHashCode11 = (iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Object> list3 = this.f4276m;
        return iHashCode11 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // com.bytedance.locallife.model.response.BaseResponse
    public final String toString() {
        return "AlbumStruct(tabInfo=" + this.a + ", albumInfo=" + this.b + ", photosReportSchema=" + this.c + ", galleryHeaderLynx=" + this.d + ", galleryBottomLynx=" + this.e + ", maxErrorPhotoNum=" + this.f + ", topLynxUrl=" + this.g + ", topLynxData=" + this.h + ", bottomLynxUrl=" + this.i + ", bottomLynxData=" + this.j + ", hideAlbumUploadButton=" + this.k + ", pageTypeInfo=" + this.l + ", videoStruct=" + this.f4276m + ')';
    }

    public final AlbumPageInfo LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.j;
    }

    public final String LIZJ() {
        return this.i;
    }

    public final String LIZLLL() {
        return this.e;
    }

    public final String LJ() {
        return this.d;
    }

    public final List<TabInfo> LJFF() {
        return this.a;
    }

    public final String LJI() {
        return this.h;
    }

    public final String LJII() {
        return this.g;
    }

    public C16H8() {
        this(null, null, null, null, null, 5, null, null, null, null, false, null, null);
    }

    public C16H8(List<TabInfo> list, AlbumPageInfo albumPageInfo, String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, boolean z, List<Object> list2, List<Object> list3) {
        this.a = list;
        this.b = albumPageInfo;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = num;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = str7;
        this.k = z;
        this.l = list2;
        this.f4276m = list3;
    }
}
