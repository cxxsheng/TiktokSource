package X;

import com.bytedance.android.live.revenue.platform.trace.api.ProductId;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0skI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642910skI {
    public final C1642920skJ LIZ;

    public final void LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.LJII = id;
    }

    public final void LIZIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.LIZLLL = id;
    }

    public final void LIZJ(ProductId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.LJ = id.getString();
    }

    public final void LIZLLL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.LJI = id;
    }

    public final void LJ(String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ.LJFF = step;
    }

    public final void LJFF(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.LIZJ = id;
    }

    public final void LJI(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.LJIIIIZZ = id;
    }

    public C1642910skI(String eventName, String businessType) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        this.LIZ = new C1642920skJ(eventName, businessType);
    }
}
