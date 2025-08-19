package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KA0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KA0 {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("prompts")
    public final String LIZIZ;

    @SerializedName("chat_relation")
    public final ChatRelation LIZJ;

    @SerializedName("private_activity_info")
    public final C1855180yGf LIZLLL;

    @SerializedName("group_activity_info")
    public final C1855180yGf LJ;

    @SerializedName("invitee_identity_quota")
    public final C1855750yHa LJFF;

    @SerializedName("inviter_identity_quota")
    public final C1855750yHa LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KA0)) {
            return false;
        }
        C0KA0 c0ka0 = (C0KA0) obj;
        return Intrinsics.areEqual(this.LIZ, c0ka0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ka0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ka0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ka0.LIZLLL) && Intrinsics.areEqual(this.LJ, c0ka0.LJ) && Intrinsics.areEqual(this.LJFF, c0ka0.LJFF) && Intrinsics.areEqual(this.LJI, c0ka0.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ChatRelation chatRelation = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (chatRelation == null ? 0 : chatRelation.hashCode())) * 31;
        C1855180yGf c1855180yGf = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1855180yGf == null ? 0 : c1855180yGf.hashCode())) * 31;
        C1855180yGf c1855180yGf2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1855180yGf2 == null ? 0 : c1855180yGf2.hashCode())) * 31;
        C1855750yHa c1855750yHa = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1855750yHa == null ? 0 : c1855750yHa.hashCode())) * 31;
        C1855750yHa c1855750yHa2 = this.LJI;
        return iHashCode6 + (c1855750yHa2 != null ? c1855750yHa2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApproveIncentiveData(message=");
        sb.append(this.LIZ);
        sb.append(", prompts=");
        sb.append(this.LIZIZ);
        sb.append(", chatRelation=");
        sb.append(this.LIZJ);
        sb.append(", privateActivityInfo=");
        sb.append(this.LIZLLL);
        sb.append(", groupActivityInfo=");
        sb.append(this.LJ);
        sb.append(", inviteeIdentityQuota=");
        sb.append(this.LJFF);
        sb.append(", inviterIdentityQuota=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ChatRelation LIZ() {
        return this.LIZJ;
    }

    public final C1855180yGf LIZIZ() {
        return this.LJ;
    }

    public final C1855750yHa LIZJ() {
        return this.LJFF;
    }

    public final C1855750yHa LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final C1855180yGf LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public C0KA0() {
        this(null, null, null, null, null, null, null);
    }

    public C0KA0(String str, String str2, ChatRelation chatRelation, C1855180yGf c1855180yGf, C1855180yGf c1855180yGf2, C1855750yHa c1855750yHa, C1855750yHa c1855750yHa2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = chatRelation;
        this.LIZLLL = c1855180yGf;
        this.LJ = c1855180yGf2;
        this.LJFF = c1855750yHa;
        this.LJI = c1855750yHa2;
    }
}
