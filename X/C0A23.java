package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A23, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A23 {

    @SerializedName("camera_id")
    public final Long LIZ;

    @SerializedName("camera_name")
    public final String LIZIZ;

    @SerializedName("preset_param")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A23)) {
            return false;
        }
        C0A23 c0a23 = (C0A23) obj;
        return Intrinsics.areEqual(this.LIZ, c0a23.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0a23.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0a23.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraCreateOrUpdate(cameraId=");
        sb.append(this.LIZ);
        sb.append(", cameraName=");
        sb.append(this.LIZIZ);
        sb.append(", presetParam=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0A23() {
        this(null, null, null);
    }

    public C0A23(Long l, String str, String str2) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
