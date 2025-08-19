package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;

/* renamed from: X.0yFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854740yFx {
    public final Integer LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    @SerializedName("prompts")
    public final String LIZJ;

    @SerializedName("chat_relation")
    public final ChatRelation LIZLLL;

    @SerializedName("private_activity_info")
    public final C1855180yGf LJ;

    @SerializedName("group_activity_info")
    public final C1855180yGf LJFF;

    @SerializedName("invitee_identity_quota")
    public final C1855750yHa LJI;

    @SerializedName("inviter_identity_quota")
    public final C1855750yHa LJII;

    public final ChatRelation LIZ() {
        return this.LIZLLL;
    }

    public final C1855180yGf LIZIZ() {
        return this.LJFF;
    }

    public final C1855750yHa LIZJ() {
        return this.LJI;
    }

    public final C1855750yHa LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final C1855180yGf LJFF() {
        return this.LJ;
    }

    public C1854740yFx() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C1854740yFx(Integer num, Integer num2, String str, String str2, ChatRelation chatRelation, C1855180yGf c1855180yGf, C1855180yGf c1855180yGf2, C1855750yHa c1855750yHa, C1855750yHa c1855750yHa2) {
        this.LIZ = num2;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = chatRelation;
        this.LJ = c1855180yGf;
        this.LJFF = c1855180yGf2;
        this.LJI = c1855750yHa;
        this.LJII = c1855750yHa2;
    }
}
