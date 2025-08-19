package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581570Mki {

    @SerializedName("modify_type")
    public final int LIZ;

    @SerializedName("to_user_sec_id")
    public final String LIZIZ;

    @SerializedName("suggest_answer_body")
    public final C581560Mkh LIZJ;

    @SerializedName("reply_body")
    public final C262330A9s LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C581570Mki)) {
            return false;
        }
        C581570Mki c581570Mki = (C581570Mki) obj;
        return this.LIZ == c581570Mki.LIZ && Intrinsics.areEqual(this.LIZIZ, c581570Mki.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c581570Mki.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c581570Mki.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C581560Mkh c581560Mkh = this.LIZJ;
        int iHashCode2 = (iHashCode + (c581560Mkh == null ? 0 : c581560Mkh.hashCode())) * 31;
        C262330A9s c262330A9s = this.LIZLLL;
        return iHashCode2 + (c262330A9s != null ? c262330A9s.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartAssistantModifyRequest(modifyType=");
        sb.append(this.LIZ);
        sb.append(", toUserSecUid=");
        sb.append(this.LIZIZ);
        sb.append(", suggestMsgRequest=");
        sb.append(this.LIZJ);
        sb.append(", quickReplyRequest=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C581570Mki() {
        this(0, null, null, null);
    }

    public C581570Mki(int i, String str, C581560Mkh c581560Mkh, C262330A9s c262330A9s) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c581560Mkh;
        this.LIZLLL = c262330A9s;
    }
}
