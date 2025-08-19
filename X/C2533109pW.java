package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09pW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2533109pW {

    @SerializedName("show_legal_text")
    public final int LIZ;

    @SerializedName("legal_text")
    public final String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C2533109pW(int i, String legalText) {
        Intrinsics.checkNotNullParameter(legalText, "legalText");
        this.LIZ = i;
        this.LIZIZ = legalText;
    }
}
