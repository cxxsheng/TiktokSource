package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import com.ss.android.ugc.aweme.notice.api.bean.FollowLiveActivityInfo;

/* renamed from: X.1D7I, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D7I {

    @SerializedName("level")
    public Integer LIZ;

    @SerializedName("publish_item_id")
    public Long LIZIZ;

    @SerializedName("publish_friend")
    public SimpleUser LIZJ;

    @SerializedName("live_activity_info")
    public FollowLiveActivityInfo LIZLLL;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final FollowLiveActivityInfo LIZIZ() {
        return this.LIZLLL;
    }

    public C1D7I(Integer num, Long l, SimpleUser simpleUser, FollowLiveActivityInfo followLiveActivityInfo) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = simpleUser;
        this.LIZLLL = followLiveActivityInfo;
    }
}
