package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ltu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561790Ltu {

    @SerializedName("group_category")
    public final List<String> LIZ;

    @SerializedName("member_role")
    public final List<String> LIZIZ;

    @SerializedName("entrance_long_click")
    public final String LIZJ;

    @SerializedName("entrance_multi_select")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C561790Ltu)) {
            return false;
        }
        C561790Ltu c561790Ltu = (C561790Ltu) obj;
        return Intrinsics.areEqual(this.LIZ, c561790Ltu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c561790Ltu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c561790Ltu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c561790Ltu.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupMsgPublishConfig(category=");
        sb.append(this.LIZ);
        sb.append(", role=");
        sb.append(this.LIZIZ);
        sb.append(", longClickEntrance=");
        sb.append(this.LIZJ);
        sb.append(", multiSelectEntrance=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C561790Ltu() {
        this(new ArrayList(), new ArrayList(), "0", "0");
    }

    public final boolean LIZIZ(String str) {
        if (str == null || !LIZ(str) || !Intrinsics.areEqual(this.LIZJ, ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    public final boolean LIZJ(String str) {
        if (str == null || !LIZ(str) || !Intrinsics.areEqual(this.LIZLLL, ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    public final boolean LIZ(String str) {
        Integer numValueOf;
        List<String> list;
        List<String> list2;
        if (str == null) {
            return false;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        String strLJJJI = null;
        if (conversationLJII == null) {
            return false;
        }
        Member member = conversationLJII.getMember();
        if (member != null) {
            numValueOf = Integer.valueOf(member.getRole());
        } else {
            numValueOf = null;
            if (conversationLJII != null) {
            }
            if (numValueOf != null || (list = this.LIZIZ) == null || !list.contains(numValueOf.toString()) || strLJJJI == null || (list2 = this.LIZ) == null || !list2.contains(strLJJJI)) {
                return false;
            }
            return true;
        }
        strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
        return numValueOf != null ? false : false;
    }

    public C561790Ltu(List<String> list, List<String> list2, String str, String str2) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
