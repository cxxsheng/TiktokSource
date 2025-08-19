package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nVF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441380nVF extends C1441350nVC {

    @SerializedName("id")
    public Long LIZ;

    @SerializedName("open_id")
    public String LIZIZ;

    @SerializedName("nickname")
    public String LIZJ;

    @SerializedName("avatar_thumb")
    public ImageModel LIZLLL;

    @SerializedName("avatar_medium")
    public ImageModel LJ;

    @SerializedName("avatar_large")
    public ImageModel LJFF;

    @SerializedName("follow_info")
    public FollowInfo LJI;

    public final ImageModel LIZ() {
        return this.LIZLLL;
    }

    public final FollowInfo LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return UserIdCompat.Companion.userId(this.LIZ, this.LIZIZ);
    }
}
