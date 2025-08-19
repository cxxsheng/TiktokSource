package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084W, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C084W {

    @SerializedName("data")
    public final C084V LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C084W) && Intrinsics.areEqual(this.LIZ, ((C084W) obj).LIZ);
    }

    public final int hashCode() {
        C084V c084v = this.LIZ;
        if (c084v == null) {
            return 0;
        }
        return c084v.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileHelpDeskSchemaBean(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C084V LIZ() {
        return this.LIZ;
    }

    public C084W() {
        this(null);
    }

    public C084W(C084V c084v) {
        this.LIZ = c084v;
    }
}
