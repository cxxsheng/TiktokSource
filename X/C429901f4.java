package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01f4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C429901f4 {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("user_id")
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C429901f4)) {
            return false;
        }
        C429901f4 c429901f4 = (C429901f4) obj;
        return Intrinsics.areEqual(this.LIZ, c429901f4.LIZ) && this.LIZIZ == c429901f4.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveMsgChatReq(text=");
        sb.append(this.LIZ);
        sb.append(", userId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C429901f4() {
        this(null, 0L);
    }

    public C429901f4(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
