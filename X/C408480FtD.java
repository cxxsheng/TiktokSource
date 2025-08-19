package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FtD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408480FtD {

    @SerializedName("moment_double_camera_disable")
    public final Boolean LIZ;

    @SerializedName("moment_drag_view_scale")
    public final Float LIZIZ;

    @SerializedName("moment_shoot_and_mute_priority")
    public final C408030FsU LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408480FtD)) {
            return false;
        }
        C408480FtD c408480FtD = (C408480FtD) obj;
        return Intrinsics.areEqual(this.LIZ, c408480FtD.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c408480FtD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408480FtD.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        C408030FsU c408030FsU = this.LIZJ;
        return iHashCode2 + (c408030FsU != null ? c408030FsU.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentV2SettingsContent(momentDoubleCameraDisable=");
        sb.append(this.LIZ);
        sb.append(", momentDragViewScale=");
        sb.append(this.LIZIZ);
        sb.append(", momentShootAndMutePriority=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Float LIZIZ() {
        return this.LIZIZ;
    }

    public C408480FtD() {
        this(Boolean.FALSE, Float.valueOf(0.4f), new C408030FsU(0, 1));
    }

    public C408480FtD(Boolean bool, Float f, C408030FsU c408030FsU) {
        this.LIZ = bool;
        this.LIZIZ = f;
        this.LIZJ = c408030FsU;
    }
}
