package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.13OO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13OO {

    @SerializedName("high_qlty_param")
    public C13OK LIZ;

    @SerializedName("lower_qlty_curv_param")
    public C13OK LIZIZ;

    public final C13OK LIZIZ() {
        return this.LIZIZ;
    }

    public final C13OK LIZ() {
        C13OK c13ok = this.LIZ;
        if (c13ok != null && TextUtils.equals("none", c13ok.LIZ())) {
            this.LIZ.LJFF("high");
        }
        return this.LIZ;
    }
}
