package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132820fTZ {

    @SerializedName("callback_url")
    public final String LIZ;

    @SerializedName("enter_from")
    public final String LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1132820fTZ() {
        this("", "");
    }

    public C1132820fTZ(String calbackUrl, String enterFrom) {
        Intrinsics.checkNotNullParameter(calbackUrl, "calbackUrl");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = calbackUrl;
        this.LIZIZ = enterFrom;
    }
}
