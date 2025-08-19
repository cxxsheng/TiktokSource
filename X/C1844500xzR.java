package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xzR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844500xzR {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("prompts")
    public final String LIZIZ;

    @SerializedName("incentive_chat_info")
    public final C1855210yGi LIZJ;

    @SerializedName("incentive_share_info")
    public final C1855880yHn LIZLLL;

    @SerializedName("private_chat_relation")
    public final ChatRelation LJ;

    @SerializedName("group_chat_relation")
    public final ChatRelation LJFF;

    @SerializedName("chat_relation")
    public final ChatRelation LJI;

    @SerializedName("reward_info")
    public final C960830b0A LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1844500xzR)) {
            return false;
        }
        C1844500xzR c1844500xzR = (C1844500xzR) obj;
        return Intrinsics.areEqual(this.LIZ, c1844500xzR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1844500xzR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1844500xzR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1844500xzR.LIZLLL) && Intrinsics.areEqual(this.LJ, c1844500xzR.LJ) && Intrinsics.areEqual(this.LJFF, c1844500xzR.LJFF) && Intrinsics.areEqual(this.LJI, c1844500xzR.LJI) && Intrinsics.areEqual(this.LJII, c1844500xzR.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1855210yGi c1855210yGi = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1855210yGi == null ? 0 : c1855210yGi.hashCode())) * 31;
        C1855880yHn c1855880yHn = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1855880yHn == null ? 0 : c1855880yHn.hashCode())) * 31;
        ChatRelation chatRelation = this.LJ;
        int iHashCode5 = (iHashCode4 + (chatRelation == null ? 0 : chatRelation.hashCode())) * 31;
        ChatRelation chatRelation2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (chatRelation2 == null ? 0 : chatRelation2.hashCode())) * 31;
        ChatRelation chatRelation3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (chatRelation3 == null ? 0 : chatRelation3.hashCode())) * 31;
        C960830b0A c960830b0A = this.LJII;
        return iHashCode7 + (c960830b0A != null ? c960830b0A.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveData(message=");
        sb.append(this.LIZ);
        sb.append(", prompts=");
        sb.append(this.LIZIZ);
        sb.append(", incentiveChatInfo=");
        sb.append(this.LIZJ);
        sb.append(", incentiveShareInfo=");
        sb.append(this.LIZLLL);
        sb.append(", privateChatRelation=");
        sb.append(this.LJ);
        sb.append(", groupChatRelation=");
        sb.append(this.LJFF);
        sb.append(", chatRelation=");
        sb.append(this.LJI);
        sb.append(", rewardInfo=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1855210yGi LIZ() {
        return this.LIZJ;
    }

    public final C1855880yHn LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final ChatRelation LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final C960830b0A LJFF() {
        return this.LJII;
    }

    public C1844500xzR() {
        this(null, null, null, null, null, null, null, null);
    }

    public C1844500xzR(String str, String str2, C1855210yGi c1855210yGi, C1855880yHn c1855880yHn, ChatRelation chatRelation, ChatRelation chatRelation2, ChatRelation chatRelation3, C960830b0A c960830b0A) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1855210yGi;
        this.LIZLLL = c1855880yHn;
        this.LJ = chatRelation;
        this.LJFF = chatRelation2;
        this.LJI = chatRelation3;
        this.LJII = c960830b0A;
    }
}
