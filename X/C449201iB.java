package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01iB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C449201iB {

    @SerializedName("aweme_ids")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C449201iB) && Intrinsics.areEqual(this.LIZ, ((C449201iB) obj).LIZ);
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
        sb.append("VideoAction(awemeIds=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C449201iB() {
        this(null);
    }

    public C449201iB(List<String> list) {
        this.LIZ = list;
    }
}
