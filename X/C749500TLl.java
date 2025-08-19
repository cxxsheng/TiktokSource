package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TLl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749500TLl {

    @SerializedName("resolution_config")
    public final int LIZ;

    @SerializedName("1080p_compile_settings")
    public final String LIZIZ;

    @SerializedName("720p_compile_settings")
    public final String LIZJ;

    @SerializedName("1080p_bitrate_of_recode_threshold")
    public final int LIZLLL;

    @SerializedName("720p_bitrate_of_recode_threshold")
    public final int LJ;

    @SerializedName("1080p_ve_synthesis_settings")
    public final String LJFF;

    @SerializedName("720p_ve_synthesis_settings")
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C749500TLl) {
            return CheckNpe.checkEqual(((C749500TLl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MomentStoryResolutionConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public C749500TLl() {
        this(0, "", "", 25000000, 25000000, "", "");
    }

    public C749500TLl(int i, String compileSettings1080P, String compileSettings720P, int i2, int i3, String veSynthesisSetting1080P, String veSynthesisSetting720P) {
        Intrinsics.checkNotNullParameter(compileSettings1080P, "compileSettings1080P");
        Intrinsics.checkNotNullParameter(compileSettings720P, "compileSettings720P");
        Intrinsics.checkNotNullParameter(veSynthesisSetting1080P, "veSynthesisSetting1080P");
        Intrinsics.checkNotNullParameter(veSynthesisSetting720P, "veSynthesisSetting720P");
        this.LIZ = i;
        this.LIZIZ = compileSettings1080P;
        this.LIZJ = compileSettings720P;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = veSynthesisSetting1080P;
        this.LJI = veSynthesisSetting720P;
    }
}
