package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0bVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980350bVe {

    @SerializedName("start_timeout")
    public int LIZ;

    @SerializedName("dns_timeout")
    public int LIZIZ;

    @SerializedName("ping_timeout")
    public int LIZJ;

    @SerializedName("tcp_timeout")
    public int LIZLLL;

    @SerializedName("black_timeout")
    public int LJ;

    @SerializedName("frequency_limit")
    public int LJFF;

    @SerializedName("target_list")
    public String[] LJI;

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final String[] LJFF() {
        return this.LJI;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public C980350bVe() {
        this.LIZ = 5000;
        this.LIZIZ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        this.LIZJ = 3000;
        this.LIZLLL = ReportExperiment.REPORT_RANDOM_MAX;
        this.LJ = 300000;
        this.LJFF = 4;
        this.LJI = new String[]{"8.8.8.8:443", "35.244.141.111:443", "graph.facebook.com:443"};
    }

    public C980350bVe(String[] strArr) {
        this.LIZ = 5000;
        this.LIZIZ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        this.LIZJ = 3000;
        this.LIZLLL = ReportExperiment.REPORT_RANDOM_MAX;
        this.LJ = 300000;
        this.LJFF = 4;
        this.LJI = strArr;
    }
}
