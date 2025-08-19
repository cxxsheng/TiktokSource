package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eyg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113670eyg {

    @SerializedName("duration")
    public final long LIZ;

    @SerializedName("material_id")
    public final String LIZIZ;

    @SerializedName("video_width")
    public final int LIZJ;

    @SerializedName("video_height")
    public final int LIZLLL;

    @SerializedName("relation_video_group")
    public String LJ;

    @SerializedName("is_cartoon")
    public boolean LJFF;

    @SerializedName("cartoon_type")
    public int LJI;

    @SerializedName("gameplay_algorithm")
    public String LJII;

    @SerializedName("volume")
    public float LJIIIIZZ;

    @SerializedName("ai_matting")
    public int LJIIIZ;

    public final Object[] LJFF() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, Boolean.valueOf(this.LJFF), Integer.valueOf(this.LJI), this.LJII, Float.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1113670eyg) {
            return CheckNpe.checkEqual(((C1113670eyg) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoFragment:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final int LIZ() {
        return this.LJIIIZ;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final int LJII() {
        return this.LIZJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJFF;
    }

    public C1113670eyg() {
        this(0L, "", 0, 0, "", false, 0, "", 0.0f, 0);
    }

    public C1113670eyg(long j, String materialId, int i, int i2, String relationVideoGroup, boolean z, int i3, String gamePlayAlgorithm, float f, int i4) {
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        Intrinsics.checkNotNullParameter(relationVideoGroup, "relationVideoGroup");
        Intrinsics.checkNotNullParameter(gamePlayAlgorithm, "gamePlayAlgorithm");
        this.LIZ = j;
        this.LIZIZ = materialId;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = relationVideoGroup;
        this.LJFF = z;
        this.LJI = i3;
        this.LJII = gamePlayAlgorithm;
        this.LJIIIIZZ = f;
        this.LJIIIZ = i4;
    }
}
