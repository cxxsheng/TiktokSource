package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FsV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408040FsV {

    @SerializedName("bot_uid")
    public final Long LIZ;

    @SerializedName("conversation_id")
    public final String LIZIZ;

    @SerializedName("conversation_short_id")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408040FsV)) {
            return false;
        }
        C408040FsV c408040FsV = (C408040FsV) obj;
        return Intrinsics.areEqual(this.LIZ, c408040FsV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408040FsV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408040FsV.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.LIZJ;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyFeedBackPopup(botUid=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(", conversationShortId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408040FsV() {
        this(null, null, null);
    }

    public C408040FsV(Long l, String str, Long l2) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = l2;
    }
}
