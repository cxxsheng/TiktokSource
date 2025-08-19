package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UP5, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UP5 {

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    @SerializedName("client_ai_pre_option_resp_data")
    public final C0UP6 LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UP5) {
            return CheckNpe.checkEqual(((C0UP5) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ServerResponse:%s,%s,%s", LIZJ());
    }

    public final C0UP6 LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        if (this.LIZ == 100000) {
            return true;
        }
        return false;
    }

    public C0UP5(int i, String message, C0UP6 clientAiPreOptionRespData) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(clientAiPreOptionRespData, "clientAiPreOptionRespData");
        this.LIZ = i;
        this.LIZIZ = message;
        this.LIZJ = clientAiPreOptionRespData;
    }
}
