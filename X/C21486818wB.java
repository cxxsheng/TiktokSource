package X;

import com.bytedance.android.ad.sdk.utils.JsonToStringAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.model.AppDownloadInfo;
import com.ss.android.excitingvideo.model.AppPkgInfo;
import com.ss.android.excitingvideo.model.data.onestop.ComponentType;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;

@ComponentType(type = "1407")
/* renamed from: X.18wB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21486818wB implements InterfaceC891803Tt {

    @SerializedName("app_data")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String a;

    @SerializedName("app_download_info")
    public final AppDownloadInfo b;

    @SerializedName("app_pkg_info")
    public final AppPkgInfo c;

    @SerializedName("download_mode")
    public int d;

    @SerializedName("download_url")
    public final String e;

    public final String LIZIZ() {
        return this.a;
    }

    public final AppDownloadInfo LIZJ() {
        return this.b;
    }

    public final AppPkgInfo LIZLLL() {
        return this.c;
    }

    public final int LJ() {
        return this.d;
    }

    public final C19587611dX LIZ() {
        return (C19587611dX) GsonUtilKt.LIZ(GsonUtil.INSTANCE.getGson(), this.a, C19587611dX.class);
    }
}
