package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;

/* renamed from: X.0KOJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KOJ {

    @SerializedName(Scene.SCENE_SERVICE)
    public int LIZ;

    @SerializedName("relation")
    public ChatRelation LIZIZ;

    @SerializedName("relation_progress")
    public C1855820yHh LIZJ;

    @SerializedName("inviter_identity_quota")
    public C1855750yHa LIZLLL;

    @SerializedName("invitee_identity_quota")
    public C1855750yHa LJ;

    @SerializedName("group_activity_info")
    public final C1855180yGf LJFF;

    @SerializedName("private_activity_info")
    public final C1855180yGf LJI;

    public final ChatRelation LIZ() {
        return this.LIZIZ;
    }

    public final C1855180yGf LIZIZ() {
        return this.LJFF;
    }

    public final C1855750yHa LIZJ() {
        return this.LJ;
    }

    public final C1855750yHa LIZLLL() {
        return this.LIZLLL;
    }

    public final C1855180yGf LJ() {
        return this.LJI;
    }

    public final C1855820yHh LJFF() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        if (this.LIZ == 2) {
            return true;
        }
        return false;
    }
}
