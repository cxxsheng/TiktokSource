package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q69, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541140q69 {

    @SerializedName("enable_hardware_acceleration")
    public final boolean LIZ;

    @SerializedName("is_cutout_android")
    public final List<String> LIZIZ;

    @SerializedName("allow_file_access")
    public final boolean LIZJ;

    public C1541140q69() {
        this(false, null, false, 7, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1541140q69)) {
            return false;
        }
        C1541140q69 c1541140q69 = (C1541140q69) obj;
        return this.LIZ == c1541140q69.LIZ && Intrinsics.areEqual(this.LIZIZ, c1541140q69.LIZIZ) && this.LIZJ == c1541140q69.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        List<String> list = this.LIZIZ;
        return ((i + (list == null ? 0 : list.hashCode())) * 31) + (this.LIZJ ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SifWebViewSettings(enableHardwareAcceleration=");
        sb.append(this.LIZ);
        sb.append(", cutOutDeviceArray=");
        sb.append(this.LIZIZ);
        sb.append(", isAllowFileAccess=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public C1541140q69(boolean z, List<String> list, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = z2;
    }

    public C1541140q69(boolean z, List list, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? C2397551Imc.LIZ : list, (i & 4) != 0 ? false : z2);
    }
}
