package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01H3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01H3 {

    @SerializedName("message")
    public final String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoginQrCodeSubmitResponse:%s", this.LIZ);
    }

    public C01H3(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01H3)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C01H3) obj).LIZ}, new Object[]{this.LIZ});
    }
}
