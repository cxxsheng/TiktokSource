package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FDS, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FDS {

    @SerializedName("alg")
    public ArrayList<String> LIZ;

    @SerializedName("relation")
    public String LIZIZ;

    @SerializedName("imgK")
    public String LIZJ;

    @SerializedName("loading")
    public boolean LIZLLL;

    @SerializedName("guide")
    public boolean LJ;

    @SerializedName("albumFilter")
    public int LJFF;

    @SerializedName("face_count_min")
    public int LJI;

    @SerializedName("face_count_max")
    public int LJII;

    @SerializedName("min_count")
    public int LJIIIIZZ;

    @SerializedName("max_count")
    public int LJIIIZ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public C1FDS() {
        this(new ArrayList(), null, null, true, true, 0, 2, 5, -1, -1);
    }

    public C1FDS(ArrayList<String> alg, String str, String str2, boolean z, boolean z2, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(alg, "alg");
        this.LIZ = alg;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = i5;
    }
}
