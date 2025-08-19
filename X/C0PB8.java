package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PB8, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PB8 {

    @SerializedName("userId")
    public String LIZ;

    @SerializedName("midi")
    public float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PB8)) {
            return false;
        }
        C0PB8 c0pb8 = (C0PB8) obj;
        return Intrinsics.areEqual(this.LIZ, c0pb8.LIZ) && Float.compare(this.LIZIZ, c0pb8.LIZIZ) == 0;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + Float.floatToIntBits(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MidiScoreData(userId=");
        sb.append(this.LIZ);
        sb.append(", midi=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0PB8() {
        this(null, 0.0f);
    }

    public final void LIZJ(float f) {
        this.LIZIZ = f;
    }

    public C0PB8(String str, float f) {
        this.LIZ = str;
        this.LIZIZ = f;
    }
}
