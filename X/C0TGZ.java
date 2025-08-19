package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TGZ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TGZ {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniCoverTextImageUploadResult:%s", this.LIZ);
    }

    public C0TGZ(String imageTosKey) {
        Intrinsics.checkNotNullParameter(imageTosKey, "imageTosKey");
        this.LIZ = imageTosKey;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TGZ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0TGZ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
