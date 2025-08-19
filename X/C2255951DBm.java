package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.1DBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255951DBm {

    @SerializedName("icon_light")
    public String LIZ;

    @SerializedName("icon_dark")
    public String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ;

    @SerializedName("subtitle")
    public String LIZLLL;

    @SerializedName("subtitle_empty")
    public String LJ;

    @SerializedName("subtitle_only_mate_can_see")
    public String LJFF = "已设置为仅朋友可见";

    @SerializedName("subtitle_not_mate_can_see")
    public String LJI = "设置谁可以看我的{social_brand}";

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final String LJ() {
        return BrandService.INSTANCE.getString(this.LJI);
    }
}
