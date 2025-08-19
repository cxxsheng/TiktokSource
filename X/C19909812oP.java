package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.experiment.CancelInvalidPreRenderSettings;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.12oP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19909812oP {

    @SerializedName("pre_render_jato")
    public final boolean LIZ;

    @SerializedName("skip_when_playing")
    public final boolean LIZIZ;

    public C19909812oP() {
        this(false, false, 3, null);
    }

    public C19909812oP(boolean z) {
        this(z, false, 2, null);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19909812oP) {
            return CheckNpe.checkEqual(((C19909812oP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoPrerenderConfig:%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C19909812oP(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C19909812oP(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i & 1) != 0 ? true : z;
        if ((i & 2) != 0) {
            Lazy lazy = CancelInvalidPreRenderSettings.LIZ;
            z2 = ((Boolean) CancelInvalidPreRenderSettings.LIZ.getValue()).booleanValue();
        }
        this(z, z2);
    }
}
