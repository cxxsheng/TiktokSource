package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.Collections;
import java.util.List;

/* renamed from: X.17zh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21253817zh {

    @SerializedName("vendor")
    public String LIZ;

    @SerializedName(MicroConstants.Key.VERSION)
    public int LIZIZ;

    @SerializedName("style")
    public int LIZJ;

    @SerializedName("timestamp")
    public long LIZLLL;

    @SerializedName("channel_id")
    public String LJ;

    @SerializedName("grids")
    public List<C21253617zf> LJFF;

    @SerializedName("count")
    public long LJI;

    @SerializedName("canvas")
    public C21253917zi LJII;

    @SerializedName("sub_scene")
    public int LJIIIIZZ;

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C21253617zf> LIZ() {
        List<C21253617zf> list = this.LJFF;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public final void LIZJ(C21253917zi c21253917zi) {
        this.LJII = c21253917zi;
    }

    public final void LIZLLL(String str) {
        this.LJ = str;
    }

    @SerializedName("count")
    public final void LJ(long j) {
        this.LJI = j;
    }

    @SerializedName("grids")
    public final void LJFF(List<C21253617zf> list) {
        this.LJFF = list;
    }

    public final void LJI(int i) {
        this.LIZJ = i;
    }

    public final void LJII(int i) {
        this.LJIIIIZZ = i;
    }

    @SerializedName("timestamp")
    public final void LJIIIIZZ(long j) {
        this.LIZLLL = j;
    }

    @SerializedName("vendor")
    public final void LJIIIZ(String str) {
        this.LIZ = str;
    }

    @SerializedName(MicroConstants.Key.VERSION)
    public final void LJIIJ(int i) {
        this.LIZIZ = i;
    }
}
