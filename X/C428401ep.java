package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C428401ep {

    @SerializedName("list")
    public final List<C1790350wa6> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C428401ep) && Intrinsics.areEqual(this.LIZ, ((C428401ep) obj).LIZ);
    }

    public final int hashCode() {
        List<C1790350wa6> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PzDomainsConfigModel(domains=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1790350wa6> LIZ() {
        return this.LIZ;
    }

    public C428401ep() {
        this(null);
    }

    public C428401ep(List<C1790350wa6> list) {
        this.LIZ = list;
    }
}
