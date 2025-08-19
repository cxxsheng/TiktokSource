package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EdL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373160EdL {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("feedback_id")
    public final int LIZIZ;

    @SerializedName("err_code")
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C373160EdL) {
            return CheckNpe.checkEqual(((C373160EdL) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedbackApi$FeedbackResponse:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public C373160EdL(String message, int i, int i2) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
