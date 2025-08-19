package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07qT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2029407qT {

    @SerializedName("locations")
    public List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2029407qT) && Intrinsics.areEqual(this.LIZ, ((C2029407qT) obj).LIZ);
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
        sb.append("PintopLocationsConfig(locations=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C2029407qT() {
        this(null);
    }

    public C2029407qT(List<String> list) {
        this.LIZ = list;
    }
}
