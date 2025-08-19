package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087F, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087F {

    @SerializedName("enable_scene")
    public final String[] LIZ;

    @SerializedName("enable_force_do_frame_scene")
    public final String[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C087F)) {
            return false;
        }
        C087F c087f = (C087F) obj;
        return Intrinsics.areEqual(this.LIZ, c087f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c087f.LIZIZ);
    }

    public final int hashCode() {
        String[] strArr = this.LIZ;
        int iHashCode = (strArr == null ? 0 : Arrays.hashCode(strArr)) * 31;
        String[] strArr2 = this.LIZIZ;
        return iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderPriorityBoostConfig(enableScene=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", enableForceDoFrameScene=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZ;
    }

    public C087F() {
        this(null, null);
    }

    public C087F(String[] strArr, String[] strArr2) {
        this.LIZ = strArr;
        this.LIZIZ = strArr2;
    }
}
