package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C361501Lu {

    @SerializedName("tags")
    public final List<C362001Lz> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C361501Lu) && Intrinsics.areEqual(this.LIZ, ((C361501Lu) obj).LIZ);
    }

    public final int hashCode() {
        List<C362001Lz> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BatchTagsV4(tagList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C362001Lz> LIZ() {
        return this.LIZ;
    }

    public C361501Lu() {
        this(new ArrayList());
    }

    public C361501Lu(List<C362001Lz> list) {
        this.LIZ = list;
    }
}
