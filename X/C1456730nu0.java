package X;

import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nu0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456730nu0 {

    @SerializedName("id")
    public String LIZ = "";

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String LIZIZ = "";

    @SerializedName("success")
    public int LIZJ;

    public final void LIZJ(int i) {
        this.LIZJ = i;
    }

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }
}
