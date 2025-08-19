package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.closefriends.service.MomentVersionScene;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0bJF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972660bJF {

    @SerializedName("to_uid")
    public String LIZ;

    @SerializedName("max_timestamp")
    public long LIZIZ;

    @SerializedName("min_timestamp")
    public long LIZJ;

    @SerializedName("count")
    public int LIZLLL = 20;

    @SerializedName("after_relation_change")
    public boolean LJ;

    @SerializedName("is_mate")
    public boolean LJFF;

    @SerializedName("source")
    public Integer LJI;

    @SerializedName("pull_type")
    public Integer LJII;

    @SerializedName("cf_boarding_timestamp")
    public Long LJIIIIZZ;

    @SerializedName("moment_version")
    public Integer LJIIIZ;

    public final boolean LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public C972660bJF() {
        Integer numValueOf;
        if (MomentService.INSTANCE.LJFF()) {
            numValueOf = Integer.valueOf(C1ISK.LIZIZ.LJIIJ().LIZ(MomentVersionScene.PATH_CF_FEED));
        } else {
            numValueOf = null;
        }
        this.LJIIIZ = numValueOf;
    }

    public final Map<String, String> LJIILIIL() {
        Pair[] pairArr = new Pair[4];
        String str = this.LIZ;
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("to_uid", str);
        pairArr[1] = TuplesKt.to("count", String.valueOf(this.LIZLLL));
        pairArr[2] = TuplesKt.to("after_relation_change", String.valueOf(this.LJ));
        pairArr[3] = TuplesKt.to("is_mate", String.valueOf(this.LJFF));
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        long j = this.LIZIZ;
        if (j != 0) {
            mapMutableMapOf.put("max_timestamp", String.valueOf(j));
        }
        Integer num = this.LJI;
        if (num != null) {
            mapMutableMapOf.put("source", String.valueOf(num.intValue()));
        }
        Integer num2 = this.LJII;
        if (num2 != null) {
            mapMutableMapOf.put("pull_type", String.valueOf(num2.intValue()));
        }
        Long l = this.LJIIIIZZ;
        if (l != null) {
            mapMutableMapOf.put("cf_boarding_timestamp", String.valueOf(l.longValue()));
        }
        Integer num3 = this.LJIIIZ;
        if (num3 != null) {
            mapMutableMapOf.put("moment_version", String.valueOf(num3.intValue()));
        }
        return mapMutableMapOf;
    }

    public final void LJFF(boolean z) {
        this.LJ = z;
    }

    public final void LJI(int i) {
        this.LIZLLL = i;
    }

    public final void LJII(boolean z) {
        this.LJFF = z;
    }

    public final void LJIIIIZZ(long j) {
        this.LIZIZ = j;
    }

    public final void LJIIIZ(long j) {
        this.LIZJ = j;
    }

    public final void LJIIJ(Integer num) {
        this.LJII = num;
    }

    public final void LJIIJJI(Integer num) {
        this.LJI = num;
    }

    public final void LJIIL(String str) {
        this.LIZ = str;
    }
}
