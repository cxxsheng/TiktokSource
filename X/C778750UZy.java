package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778750UZy {

    @SerializedName("loudness")
    public final Float LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C778750UZy) && Intrinsics.areEqual((Object) this.LIZ, (Object) ((C778750UZy) obj).LIZ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        if (f == null) {
            return 0;
        }
        return f.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VolumeModel(loudness=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZ;
    }

    public C778750UZy() {
        this(null);
    }

    public C778750UZy(Float f) {
        this.LIZ = f;
    }
}
