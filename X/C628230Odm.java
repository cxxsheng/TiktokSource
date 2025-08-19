package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Odm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628230Odm {

    @SerializedName("PushBase")
    public final C628220Odl LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C628230Odm) && Intrinsics.areEqual(this.LIZ, ((C628230Odm) obj).LIZ);
    }

    public final int hashCode() {
        C628220Odl c628220Odl = this.LIZ;
        if (c628220Odl == null) {
            return 0;
        }
        return c628220Odl.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServerConfig(pushBase=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C628220Odl LIZ() {
        return this.LIZ;
    }

    public C628230Odm() {
        this(null);
    }

    public C628230Odm(C628220Odl c628220Odl) {
        this.LIZ = c628220Odl;
    }
}
