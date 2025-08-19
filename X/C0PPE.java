package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPE, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PPE {

    @SerializedName("forward")
    public C0PPF LIZ;

    @SerializedName("right")
    public C0PPF LIZIZ;

    @SerializedName("up")
    public C0PPF LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PPE)) {
            return false;
        }
        C0PPE c0ppe = (C0PPE) obj;
        return Intrinsics.areEqual(this.LIZ, c0ppe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ppe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ppe.LIZJ);
    }

    public final int hashCode() {
        C0PPF c0ppf = this.LIZ;
        int iHashCode = (c0ppf == null ? 0 : c0ppf.hashCode()) * 31;
        C0PPF c0ppf2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0ppf2 == null ? 0 : c0ppf2.hashCode())) * 31;
        C0PPF c0ppf3 = this.LIZJ;
        return iHashCode2 + (c0ppf3 != null ? c0ppf3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RevSpatialAudioHumanOrientation(forward=");
        sb.append(this.LIZ);
        sb.append(", right=");
        sb.append(this.LIZIZ);
        sb.append(", up=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0PPF LIZ() {
        return this.LIZ;
    }

    public final C0PPF LIZIZ() {
        return this.LIZIZ;
    }

    public final C0PPF LIZJ() {
        return this.LIZJ;
    }

    public C0PPE() {
        this(new C0PPF(1.0f, 0.0f, 0.0f), new C0PPF(0.0f, 1.0f, 0.0f), new C0PPF(0.0f, 0.0f, 1.0f));
    }

    public C0PPE(C0PPF c0ppf, C0PPF c0ppf2, C0PPF c0ppf3) {
        this.LIZ = c0ppf;
        this.LIZIZ = c0ppf2;
        this.LIZJ = c0ppf3;
    }
}
