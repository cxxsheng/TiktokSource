package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TLk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749490TLk {

    @SerializedName("enable_1080p_classics_mv")
    public final boolean LIZ;

    @SerializedName("1080p_ve_synthesis_settings")
    public final String LIZIZ;

    @SerializedName("720p_ve_synthesis_settings")
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C749490TLk) {
            return CheckNpe.checkEqual(((C749490TLk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClassicsMvResolutionConfig:%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C749490TLk() {
        this(false, "", "");
    }

    public C749490TLk(boolean z, String veSynthesisSetting1080P, String veSynthesisSetting720P) {
        Intrinsics.checkNotNullParameter(veSynthesisSetting1080P, "veSynthesisSetting1080P");
        Intrinsics.checkNotNullParameter(veSynthesisSetting720P, "veSynthesisSetting720P");
        this.LIZ = z;
        this.LIZIZ = veSynthesisSetting1080P;
        this.LIZJ = veSynthesisSetting720P;
    }
}
