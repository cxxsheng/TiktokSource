package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.10Z6, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10Z6 {

    @SerializedName("enable")
    public Boolean LIZ = Boolean.FALSE;

    @SerializedName("text")
    public String LIZIZ = "非朋友可以查看最近 3 条朋友{social_brand}";

    @SerializedName("count")
    public Integer LIZJ = 1;

    @SerializedName("interval_days")
    public Integer LIZLLL = Integer.valueOf(UserPublishActiveness.INVALID_VALUE);

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return FamiliarFeedService.INSTANCE.replaceBrand(this.LIZIZ);
    }
}
