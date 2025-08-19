package X;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1FkR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2319761FkR extends AbstractC2319011FjE {

    @SerializedName("phase")
    @Expose
    public final String LIZIZ;

    @SerializedName("version_code")
    @Expose
    public Integer LIZJ;

    @SerializedName("size")
    @Expose
    public Long LIZLLL;

    @SerializedName("net_type")
    @Expose
    public Integer LJ;

    @SerializedName("call_back_time")
    @Expose
    public Integer LJFF;

    @SerializedName("call_back_durations")
    @Expose
    public String LJI;

    @SerializedName("max_download_duration")
    @Expose
    public Long LJII;

    @SerializedName("start_download_duration")
    @Expose
    public Long LJIIIIZZ;

    public final void LIZ(String str) {
        this.LJI = str;
    }

    public final void LIZIZ(Long l) {
        this.LJII = l;
    }

    public final void LIZJ(Integer num) {
        this.LJ = num;
    }

    public final void LIZLLL(Long l) {
        this.LIZLLL = l;
    }

    public final void LJ(Long l) {
        this.LJIIIIZZ = l;
    }

    public final void LJFF(Integer num) {
        this.LIZJ = num;
    }

    public AbstractC2319761FkR(int i, String str) {
        super(i);
        this.LIZIZ = str;
    }
}
