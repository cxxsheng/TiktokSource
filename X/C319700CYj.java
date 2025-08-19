package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319700CYj {

    @SerializedName("emoji_types")
    public Set<Integer> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C319700CYj) && Intrinsics.areEqual(this.LIZ, ((C319700CYj) obj).LIZ);
    }

    public final int hashCode() {
        Set<Integer> set = this.LIZ;
        if (set == null) {
            return 0;
        }
        return set.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmojiType(emojiTypes=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<Integer> LIZ() {
        return this.LIZ;
    }

    public C319700CYj() {
        this(null);
    }

    public final void LIZIZ(Set<Integer> set) {
        this.LIZ = set;
    }

    public C319700CYj(Set<Integer> set) {
        this.LIZ = set;
    }
}
