package X;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.data.CommentWallInfo")
/* renamed from: X.0AOS, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AOS {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZ;

    @SerializedName("id")
    public long LIZIZ;

    @SerializedName("comment_msg_id")
    public long LIZJ;

    @SerializedName("commenter_nickname")
    public String LIZLLL;

    @SerializedName("event_time")
    public long LJ;

    @SerializedName("msg_time")
    public long LJFF;

    @SerializedName("end_time")
    public long LJI;

    @SerializedName("countdown_style")
    public int LJII;
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";

    @SerializedName("commenter_id")
    public long LJIIJ;

    @SerializedName("operator_id")
    public long LJIIJJI;

    @SerializedName("commenter_open_id")
    public String LJIIL;

    @SerializedName("operator_openid")
    public String LJIILIIL;

    public final String LIZ() {
        return UserIdCompat.CC.userId(Long.valueOf(this.LJIIJ), this.LJIIL);
    }

    public final void LIZIZ(String str) {
        this.LJIIJ = UserIdCompat.CC.toAwemeUserId(str);
        this.LJIIL = str;
    }
}
