package X;

import com.bytedance.android.ec.model.api.LogPbData;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0DnN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C353900DnN {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("st")
    public final Integer LIZIZ;

    @SerializedName("msg")
    public final String LIZJ;

    @SerializedName("data")
    public final C354080Dnf LIZLLL;

    @SerializedName("log_pb")
    public final LogPbData LJ;

    public final C354080Dnf LIZ() {
        return this.LIZLLL;
    }

    public final LogPbData LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public C353900DnN() {
        this(null, null, null, null, null);
    }

    public C353900DnN(Integer num, Integer num2, String str, C354080Dnf c354080Dnf, LogPbData logPbData) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = c354080Dnf;
        this.LJ = logPbData;
    }
}
