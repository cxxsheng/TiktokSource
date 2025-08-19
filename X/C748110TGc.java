package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748110TGc {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaymentVideoCoverUploadResult:%s", this.LIZ);
    }

    public C748110TGc(String imageTosKey) {
        Intrinsics.checkNotNullParameter(imageTosKey, "imageTosKey");
        this.LIZ = imageTosKey;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C748110TGc)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C748110TGc) obj).LIZ}, new Object[]{this.LIZ});
    }
}
