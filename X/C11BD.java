package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.11BD, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11BD {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ = "{social_brand}仅朋友可见";

    @SerializedName("subtitle")
    public String LIZIZ = "成为朋友需要申请并通过验证";

    @SerializedName("btn_text")
    public String LIZJ = "去加朋友";

    @SerializedName("display_max_friend_count")
    public int LIZLLL = 10000;

    @SerializedName("exit_display_count")
    public int LJ = 3;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return BrandService.INSTANCE.getString(this.LIZ);
    }
}
