package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mkg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581550Mkg {

    @SerializedName("suggest_msg_modify")
    public final String LIZ;

    @SerializedName("keyword_reply_modify")
    public final String LIZIZ;

    @SerializedName("quick_reply_modify")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C581550Mkg)) {
            return false;
        }
        C581550Mkg c581550Mkg = (C581550Mkg) obj;
        return Intrinsics.areEqual(this.LIZ, c581550Mkg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c581550Mkg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c581550Mkg.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(suggestMsgUrl=");
        sb.append(this.LIZ);
        sb.append(", keywordReplyUrl=");
        sb.append(this.LIZIZ);
        sb.append(", quickReplyUrl=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C581550Mkg() {
        this(null, null, null);
    }

    public C581550Mkg(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
