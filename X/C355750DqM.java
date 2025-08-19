package X;

import com.bytedance.android.ec.model.api.LogPbData;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0DqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355750DqM {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("st")
    public final Integer LIZIZ;

    @SerializedName("msg")
    public final String LIZJ;

    @SerializedName("data")
    public final C355790DqQ LIZLLL;

    @SerializedName("log_pb")
    public final LogPbData LJ;

    public final C355790DqQ LIZ() {
        return this.LIZLLL;
    }

    public C355750DqM() {
        this(null, null, null, null, null);
    }

    public final boolean LIZIZ() {
        Integer num = this.LIZ;
        if (num == null || num.intValue() != 0) {
            Integer num2 = this.LIZIZ;
            if (num2 != null && num2.intValue() == 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    public C355750DqM(Integer num, Integer num2, String str, C355790DqQ c355790DqQ, LogPbData logPbData) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = c355790DqQ;
        this.LJ = logPbData;
    }
}
