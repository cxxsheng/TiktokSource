package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078990e4k {

    @SerializedName("reply_id")
    public int LIZ;

    @SerializedName("reply_type")
    public int LIZIZ;

    @SerializedName("reply_text")
    public String LIZJ;

    @SerializedName("keyword_list")
    public List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1078990e4k)) {
            return false;
        }
        C1078990e4k c1078990e4k = (C1078990e4k) obj;
        return this.LIZ == c1078990e4k.LIZ && this.LIZIZ == c1078990e4k.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1078990e4k.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1078990e4k.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyWordReplySavaRequestBody(replyId=");
        sb.append(this.LIZ);
        sb.append(", replyType=");
        sb.append(this.LIZIZ);
        sb.append(", replyText=");
        sb.append(this.LIZJ);
        sb.append(", keyWordList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1078990e4k() {
        this(0, 0, null, null);
    }

    public C1078990e4k(int i, int i2, String str, List<String> list) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = list;
    }
}
