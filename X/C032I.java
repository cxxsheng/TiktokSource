package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.032I, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C032I {

    @SerializedName("reverse_emojies")
    public List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C032I) && Intrinsics.areEqual(this.LIZ, ((C032I) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReverseEmojies(reverseEmojies=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C032I() {
        this(null);
    }

    public final void LIZIZ(List<String> list) {
        this.LIZ = list;
    }

    public C032I(List<String> list) {
        this.LIZ = list;
    }
}
