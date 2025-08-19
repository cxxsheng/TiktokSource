package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LW9, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LW9 {

    @SerializedName("time")
    public float[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0LW9) && Intrinsics.areEqual(this.LIZ, ((C0LW9) obj).LIZ);
    }

    public final int hashCode() {
        float[] fArr = this.LIZ;
        if (fArr == null) {
            return 0;
        }
        return Arrays.hashCode(fArr);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicBeatsResponse(time=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float[] LIZ() {
        return this.LIZ;
    }

    public C0LW9() {
        this(null);
    }

    public C0LW9(float[] fArr) {
        this.LIZ = fArr;
    }
}
