package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GYJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GYJ {

    @SerializedName("creation_id")
    public final String LIZ;

    @SerializedName("config")
    public final C0GFD LIZIZ;

    @SerializedName("slots")
    public final List<AigcSlotParams> LIZJ;

    @SerializedName("async")
    public final boolean LIZLLL;

    @SerializedName("async_in_cloud_edit")
    public final boolean LJ;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GYJ) {
            return CheckNpe.checkEqual(((C0GYJ) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcTemplateInput:%s,%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final C0GFD LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final List<AigcSlotParams> LJFF() {
        return this.LIZJ;
    }

    public C0GYJ(String creationId, C0GFD config, List<AigcSlotParams> slots, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(slots, "slots");
        this.LIZ = creationId;
        this.LIZIZ = config;
        this.LIZJ = slots;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
