package X;

import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cuw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333110Cuw {
    public final State LIZ;
    public final C333090Cuu LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C333110Cuw) {
            return CheckNpe.checkEqual(((C333110Cuw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GalleryAnchorContainerData:%s,%s", LIZ());
    }

    public C333110Cuw(State state, C333090Cuu rect) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.LIZ = state;
        this.LIZIZ = rect;
    }
}
