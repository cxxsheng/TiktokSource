package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s7N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618780s7N {

    @SerializedName("shelf_from_position")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1618780s7N) && Intrinsics.areEqual(this.LIZ, ((C1618780s7N) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenLiveLifeShelfTracker(shelfFromPosition=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1618780s7N() {
        this(null);
    }

    public C1618780s7N(String str) {
        this.LIZ = str;
    }
}
