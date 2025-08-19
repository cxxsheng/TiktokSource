package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.0a2F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923680a2F {

    @SerializedName("target")
    public String LIZ;

    @SerializedName("switch_mode")
    public int LIZIZ = 2;

    @SerializedName("interval")
    public long LIZJ = -1;

    @SerializedName("result_check_interval")
    public long LIZLLL = PageSessionHandleDelay.DEFAULT;

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }
}
