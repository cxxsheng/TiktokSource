package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962900b3V {

    @SerializedName("confirm_dynmamic_url")
    public final C962880b3T LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C962900b3V) && Intrinsics.areEqual(this.LIZ, ((C962900b3V) obj).LIZ);
    }

    public final int hashCode() {
        C962880b3T c962880b3T = this.LIZ;
        if (c962880b3T == null) {
            return 0;
        }
        return c962880b3T.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiOrderSettingEntity(confirmDynamicUrl=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C962880b3T LIZ() {
        return this.LIZ;
    }

    public C962900b3V() {
        this(null);
    }

    public C962900b3V(C962880b3T c962880b3T) {
        this.LIZ = c962880b3T;
    }
}
