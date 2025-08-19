package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.0siH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641660siH {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("max_count")
    public int LIZIZ = 3;

    @SerializedName("per_live_count")
    public int LIZJ = 1;

    @SerializedName("duration")
    public long LIZLLL = PageSessionHandleDelay.DEFAULT;

    @SerializedName("prefix")
    public String LJ = "不想收到";

    @SerializedName("suffix")
    public String LJFF = "礼物? ";

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJFF;
    }
}
