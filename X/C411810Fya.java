package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411810Fya {

    @SerializedName("data")
    public final C1104230ejS LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C411810Fya) && Intrinsics.areEqual(this.LIZ, ((C411810Fya) obj).LIZ);
    }

    public final int hashCode() {
        C1104230ejS c1104230ejS = this.LIZ;
        if (c1104230ejS == null) {
            return 0;
        }
        return c1104230ejS.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeTaskActResponse(timeInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1104230ejS LIZ() {
        return this.LIZ;
    }

    public C411810Fya() {
        this(null);
    }

    public C411810Fya(C1104230ejS c1104230ejS) {
        this.LIZ = c1104230ejS;
    }
}
