package X;

import com.bytedance.scene.Scene;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;

/* renamed from: X.0yGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855220yGj {

    @SerializedName("relation")
    public ChatRelation LIZ;

    @SerializedName("progress")
    public C1855820yHh LIZJ;

    @SerializedName("inviter_identity_quota")
    public C1855750yHa LIZLLL;

    @SerializedName("invitee_identity_quota")
    public C1855750yHa LJ;

    @SerializedName("private_activity_info")
    public C1855180yGf LJFF;

    @SerializedName("group_activity_info")
    public C1855180yGf LJI;

    @SerializedName("private_ticket_data")
    public C1855120yGZ LJIIIIZZ;

    @SerializedName("popup_info")
    public JsonElement LJIIIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public int LIZIZ = -1;

    @SerializedName("biz_err_code")
    public int LJII = -1;

    public final int LIZ() {
        return this.LJII;
    }

    public final C1855180yGf LIZIZ() {
        return this.LJI;
    }

    public final C1855750yHa LIZJ() {
        return this.LJ;
    }

    public final C1855750yHa LIZLLL() {
        return this.LIZLLL;
    }

    public final JsonElement LJ() {
        return this.LJIIIZ;
    }

    public final C1855180yGf LJFF() {
        return this.LJFF;
    }

    public final C1855120yGZ LJI() {
        return this.LJIIIIZZ;
    }

    public final C1855820yHh LJII() {
        return this.LIZJ;
    }

    public final ChatRelation LJIIIIZZ() {
        return this.LIZ;
    }
}
