package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194970h5o {
    public final RequestType LIZ;
    public final C1183850gns<?> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1194970h5o) {
            return CheckNpe.checkEqual(((C1194970h5o) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestAction:%s,%s", LIZ());
    }

    public C1194970h5o(RequestType type, C1183850gns<?> request) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = type;
        this.LIZIZ = request;
    }
}
