package X;

import com.bytedance.android.ec.model.api.LogPbData;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0DqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355860DqX extends C02MT {

    @SerializedName("error_form")
    public final C356350DrK LJ;

    @SerializedName("log_pb")
    public final LogPbData LJFF;

    public final C356350DrK LJI() {
        return this.LJ;
    }

    public final LogPbData LJII() {
        return this.LJFF;
    }

    public C355860DqX() {
        this(null, null);
    }

    public C355860DqX(C356350DrK c356350DrK, LogPbData logPbData) {
        super(null);
        this.LJ = c356350DrK;
        this.LJFF = logPbData;
    }
}
