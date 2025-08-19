package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.10Dr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19252810Dr {

    @SerializedName("status_code")
    public Integer LIZ;

    @SerializedName("status_msg")
    public String LIZIZ = "";

    @SerializedName("message")
    public String LIZJ = "";

    @SerializedName("cursor")
    public long LIZLLL;

    @SerializedName("has_more")
    public boolean LJ;

    @SerializedName("collect_success")
    public Boolean LJFF;

    @SerializedName("collects_list")
    public List<FavoritesFolderInfo> LJI;

    @SerializedName("collects_info")
    public FavoritesFolderInfo LJII;

    @SerializedName("image_url")
    public FavoritesFolderInfo.UrlStruct LJIIIIZZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra LJIIIZ;

    @SerializedName("existed_item_ids")
    public List<Long> LJIIJ;

    @SerializedName("total_number")
    public int LJIIJJI;

    public final FavoritesFolderInfo.UrlStruct LIZ() {
        return this.LJIIIIZZ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final List<Long> LIZJ() {
        return this.LJIIJ;
    }

    public final Extra LIZLLL() {
        return this.LJIIIZ;
    }

    public final FavoritesFolderInfo LJ() {
        return this.LJII;
    }

    public final List<FavoritesFolderInfo> LJFF() {
        return this.LJI;
    }

    public final int LJI() {
        return this.LJIIJJI;
    }

    public final boolean LJII() {
        return this.LJ;
    }

    public final Integer LJIIIZ() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        String str;
        if (StringUtilsKt.isNonNullOrEmpty(this.LIZIZ)) {
            str = this.LIZIZ;
            if (str == null) {
                return "";
            }
        } else {
            str = this.LIZJ;
            if (str == null) {
                return "";
            }
        }
        return str;
    }
}
