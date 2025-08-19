package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C361801Lx {

    @SerializedName("tags")
    public final List<C01M0> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C361801Lx) && Intrinsics.areEqual(this.LIZ, ((C361801Lx) obj).LIZ);
    }

    public final int hashCode() {
        List<C01M0> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BatchTags(tagList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C01M0> LIZ() {
        return this.LIZ;
    }

    public C361801Lx() {
        this(new ArrayList());
    }

    public C361801Lx(List<C01M0> list) {
        this.LIZ = list;
    }
}
