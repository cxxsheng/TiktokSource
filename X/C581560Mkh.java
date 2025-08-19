package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mkh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581560Mkh {

    @SerializedName("answer")
    public final String LIZ;

    @SerializedName("question_id")
    public final long LIZIZ;

    @SerializedName("knowledge_base_id")
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C581560Mkh)) {
            return false;
        }
        C581560Mkh c581560Mkh = (C581560Mkh) obj;
        return Intrinsics.areEqual(this.LIZ, c581560Mkh.LIZ) && this.LIZIZ == c581560Mkh.LIZIZ && this.LIZJ == c581560Mkh.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuggestMsgModifyRequest(answer=");
        sb.append(this.LIZ);
        sb.append(", questionId=");
        sb.append(this.LIZIZ);
        sb.append(", knowledgeBaseId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C581560Mkh() {
        this(null, 0L, 0L);
    }

    public C581560Mkh(String str, long j, long j2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
