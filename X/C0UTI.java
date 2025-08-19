package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTI, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTI {

    @SerializedName("unread")
    public final Boolean LIZ;

    @SerializedName("has_feedback_entry")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTI)) {
            return false;
        }
        C0UTI c0uti = (C0UTI) obj;
        return Intrinsics.areEqual(this.LIZ, c0uti.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uti.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetLinkChatUnreadMsgResponse(unread=");
        sb.append(this.LIZ);
        sb.append(", showEntry=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C0UTI() {
        this(Boolean.FALSE, Boolean.FALSE);
    }

    public C0UTI(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
