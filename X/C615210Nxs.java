package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nxs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615210Nxs {
    public final ECUrlModel LIZ;
    public final C615160Nxn LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C615210Nxs) {
            return CheckNpe.checkEqual(((C615210Nxs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WindowUIConfig$ImageExtra:%s,%s", LIZ());
    }

    public C615210Nxs(ECUrlModel url, C615160Nxn imageCornerRadius) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(imageCornerRadius, "imageCornerRadius");
        this.LIZ = url;
        this.LIZIZ = imageCornerRadius;
    }
}
