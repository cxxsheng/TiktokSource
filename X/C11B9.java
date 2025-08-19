package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.11B9, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11B9 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ = "{social_brand}权限有更新✨";

    @SerializedName("subtitle")
    public String LIZIZ = "非朋友可以查看最近 3 条{social_brand}";

    @SerializedName("btn_text")
    public String LIZJ = "去设置";

    @SerializedName("exit_display_count")
    public int LIZLLL = 3;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return BrandService.INSTANCE.getString(this.LIZIZ);
    }

    public final String LIZLLL() {
        return BrandService.INSTANCE.getString(this.LIZ);
    }
}
