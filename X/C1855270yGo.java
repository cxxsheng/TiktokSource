package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import java.util.List;

/* renamed from: X.0yGo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855270yGo {

    @SerializedName("identity_quota")
    public C1855750yHa LIZ;

    @SerializedName("inviting_relations")
    public List<ChatRelation> LIZIZ;

    @SerializedName("established_relations")
    public List<ChatRelation> LIZJ;

    public final List<ChatRelation> LIZ() {
        return this.LIZJ;
    }

    public final C1855750yHa LIZIZ() {
        return this.LIZ;
    }

    public final List<ChatRelation> LIZJ() {
        return this.LIZIZ;
    }
}
