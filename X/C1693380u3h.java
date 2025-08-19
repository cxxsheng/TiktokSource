package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayFirstVideoOpt;

/* renamed from: X.0u3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693380u3h {

    @SerializedName("min_duration")
    public final int LIZ = 30;

    @SerializedName("min_progress")
    public final int LIZIZ = 30;
    public final int LIZJ;

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C1693380u3h() {
        this.LIZJ = ((Boolean) ContinuePlayFirstVideoOpt.LIZ.getValue()).booleanValue() ? 31 : 30;
    }
}
