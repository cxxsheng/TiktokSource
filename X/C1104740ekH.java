package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104740ekH {

    @SerializedName("data")
    public final C1104750ekI LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1104740ekH) && Intrinsics.areEqual(this.LIZ, ((C1104740ekH) obj).LIZ);
    }

    public final int hashCode() {
        C1104750ekI c1104750ekI = this.LIZ;
        if (c1104750ekI == null) {
            return 0;
        }
        return c1104750ekI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshTaskResponse(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1104750ekI LIZ() {
        return this.LIZ;
    }

    public C1104740ekH() {
        this(null);
    }

    public C1104740ekH(C1104750ekI c1104750ekI) {
        this.LIZ = c1104750ekI;
    }
}
