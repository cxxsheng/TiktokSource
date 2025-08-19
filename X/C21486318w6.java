package X;

import com.bytedance.android.ad.sdk.utils.JsonToStringAdapter;
import com.bytedance.android.ad.sdk.utils.StringToJsonAdapterFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.model.AppDownloadInfo;
import com.ss.android.excitingvideo.model.AppPkgInfo;
import com.ss.android.excitingvideo.model.ImageInfo;
import com.ss.android.excitingvideo.model.RawLive;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.ShareInfo;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.18w6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21486318w6 {

    @SerializedName("id")
    public long LIZ;

    @SerializedName("log_extra")
    public String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ;

    @SerializedName("source")
    public String LIZLLL;

    @SerializedName("sdk_abtest_params")
    @JsonAdapter(StringToJsonAdapterFactory.class)
    public SdkAbTestParams LJ;

    @SerializedName("type")
    public String LJFF;

    @SerializedName("avatar_url")
    public String LJI;

    @SerializedName("open_url")
    public String LJII;

    @SerializedName(alternate = {"microapp_open_url"}, value = "mp_url")
    public String LJIIIIZZ;

    @SerializedName("web_url")
    public String LJIIIZ;

    @SerializedName("web_title")
    public String LJIIJ;

    @SerializedName("web_url_type")
    public int LJIIJJI;

    @SerializedName("app_pkg_info")
    public AppPkgInfo LJIIL;

    @SerializedName("app_download_info")
    public AppDownloadInfo LJIILIIL;

    @SerializedName(alternate = {Constants.PACKAGE_NAME}, value = "package")
    public String LJIILJJIL;

    @SerializedName("app_name")
    public String LJIILL;

    @SerializedName("download_url")
    public String LJIILLIIL;

    @SerializedName("download_mode")
    public int LJIIZILJ;

    @SerializedName("use_goods_detail")
    public boolean LJIJ;

    @SerializedName("track_url_list")
    public List<String> LJIJI;

    @SerializedName("click_track_url_list")
    public List<String> LJIJJ;

    @SerializedName("auto_open")
    public int LJIJJLI;

    @SerializedName(alternate = {"display_type"}, value = "image_mode")
    public int LJIL;

    @SerializedName(alternate = {"share"}, value = "share_info")
    public ShareInfo LJJ;

    @SerializedName("intercept_flag")
    public int LJJI;

    @SerializedName("ad_lp_style")
    public int LJJIFFI;

    @SerializedName("play_over_action")
    public int LJJII;

    @SerializedName("display_time")
    public int LJJIII;

    @SerializedName("image_list")
    public List<ImageInfo> LJJIIJ;

    @SerializedName(alternate = {UGCMonitor.TYPE_VIDEO}, value = "video_info")
    public C21486418w7 LJJIIJZLJL;

    @SerializedName("live_room")
    public C21484718vq LJJIIZ;

    @SerializedName("live_action_extra")
    public String LJJIIZI;

    @SerializedName("raw_live")
    @JsonAdapter(JsonToStringAdapter.class)
    public String LJJIJ;

    public final int LIZ() {
        return this.LJJIFFI;
    }

    public final AppDownloadInfo LIZIZ() {
        return this.LJIILIIL;
    }

    public final AppPkgInfo LIZLLL() {
        return this.LJIIL;
    }

    public final int LJ() {
        return this.LJIJJLI;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final List<String> LJI() {
        return this.LJIJJ;
    }

    public final int LJII() {
        return this.LJJIII;
    }

    public final int LJIIIIZZ() {
        return this.LJIIZILJ;
    }

    public final String LJIIIZ() {
        return this.LJIILLIIL;
    }

    public final long LJIIJ() {
        return this.LIZ;
    }

    public final List<ImageInfo> LJIIJJI() {
        return this.LJJIIJ;
    }

    public final int LJIIL() {
        return this.LJIL;
    }

    public final int LJIILIIL() {
        return this.LJJI;
    }

    public final String LJIILJJIL() {
        return this.LJJIIZI;
    }

    public final C21484718vq LJIILL() {
        return this.LJJIIZ;
    }

    public final String LJIIZILJ() {
        return this.LIZIZ;
    }

    public final String LJIJ() {
        return this.LJIIIIZZ;
    }

    public final String LJIJI() {
        return this.LJII;
    }

    public final String LJIJJ() {
        return this.LJIILJJIL;
    }

    public final int LJIJJLI() {
        return this.LJJII;
    }

    public final String LJJ() {
        return this.LJJIJ;
    }

    public final SdkAbTestParams LJJI() {
        return this.LJ;
    }

    public final ShareInfo LJJIFFI() {
        return this.LJJ;
    }

    public final String LJJII() {
        return this.LIZLLL;
    }

    public final String LJJIII() {
        return this.LIZJ;
    }

    public final List<String> LJJIIJ() {
        return this.LJIJI;
    }

    public final String LJJIIJZLJL() {
        return this.LJFF;
    }

    public final boolean LJJIIZ() {
        return this.LJIJ;
    }

    public final C21486418w7 LJJIIZI() {
        return this.LJJIIJZLJL;
    }

    public final String LJJIJ() {
        return this.LJIIJ;
    }

    public final String LJJIJIIJI() {
        return this.LJIIIZ;
    }

    public final int LJJIJIIJIL() {
        return this.LJIIJJI;
    }

    public final String LIZJ() {
        String str = this.LJIILL;
        if (str == null) {
            return this.LIZLLL;
        }
        return str;
    }

    public final C20303514Pu LJIILLIIL() {
        String str = this.LIZIZ;
        if (str != null && str.length() != 0) {
            return (C20303514Pu) GsonProtectorUtils.fromJson(GsonUtil.INSTANCE.getGson(), str, C20303514Pu.class);
        }
        return null;
    }

    public final RawLive LJIL() {
        return (RawLive) GsonUtilKt.LIZ(GsonUtil.INSTANCE.getGson(), this.LJJIJ, RawLive.class);
    }
}
