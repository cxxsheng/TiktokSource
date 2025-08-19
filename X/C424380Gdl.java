package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gdl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424380Gdl {

    @SerializedName("panel")
    public final String LIZ;

    @SerializedName("first_category_id")
    public final int LIZIZ;

    @SerializedName("collection_category_id")
    public final int LIZJ;

    @SerializedName("recommend_category_id")
    public final int LIZLLL;

    @SerializedName("aigc_category_id")
    public final int LJ;

    @SerializedName("aigc_lora_ugc_category_id")
    public final int LJFF;

    @SerializedName("search_category_id")
    public final int LJI;

    @SerializedName("fetch_page_count")
    public final int LJII;

    @SerializedName("preload_page_count")
    public final int LJIIIIZZ;

    public final Object[] LJFF() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C424380Gdl) {
            return CheckNpe.checkEqual(((C424380Gdl) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordInspireApiConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJII;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final int LJII() {
        return this.LJIIIIZZ;
    }

    public final int LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final int LJIIIZ() {
        return this.LJI;
    }

    public C424380Gdl() {
        this("mix", 43034, 43017, 43018, 43019, 43334, 43335, 8, 12);
    }

    public C424380Gdl(String panel, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZ = panel;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
        this.LJIIIIZZ = i8;
    }
}
