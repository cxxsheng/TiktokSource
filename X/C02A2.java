package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02A2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02A2 {

    @SerializedName("thumb_extra_support")
    public final HashSet<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C02A2) && Intrinsics.areEqual(this.LIZ, ((C02A2) obj).LIZ);
    }

    public final int hashCode() {
        HashSet<String> hashSet = this.LIZ;
        if (hashSet == null) {
            return 0;
        }
        return hashSet.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SupportTemplates(thumbExtraSupport=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashSet<String> LIZ() {
        return this.LIZ;
    }

    public C02A2() {
        this(null);
    }

    public C02A2(HashSet<String> hashSet) {
        this.LIZ = hashSet;
    }
}
