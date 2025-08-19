package X;

import android.net.Uri;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c3D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001160c3D {
    public final LynxViewBuilderParams LIZ;
    public final Uri LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1001160c3D) {
            return CheckNpe.checkEqual(((C1001160c3D) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxViewBuilderParamsInfo:%s,%s", LIZ());
    }

    public C1001160c3D(LynxViewBuilderParams lynxViewBuilderParams, Uri uri) {
        Intrinsics.checkNotNullParameter(lynxViewBuilderParams, "lynxViewBuilderParams");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = lynxViewBuilderParams;
        this.LIZIZ = uri;
    }
}
