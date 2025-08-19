package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262330A9s {

    @SerializedName("id")
    public final long LIZ;

    @SerializedName("reply")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C262330A9s)) {
            return false;
        }
        C262330A9s c262330A9s = (C262330A9s) obj;
        return this.LIZ == c262330A9s.LIZ && Intrinsics.areEqual(this.LIZIZ, c262330A9s.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuickReplyModifyRequest(id=");
        sb.append(this.LIZ);
        sb.append(", reply=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C262330A9s() {
        this(0L, null);
    }

    public C262330A9s(long j, String str) {
        this.LIZ = j;
        this.LIZIZ = str;
    }
}
