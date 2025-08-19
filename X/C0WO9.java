package X;

import com.bytedance.android.ec.store.status.StructType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WO9, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WO9 {
    public final StructType LIZ;
    public final C0WOA LIZIZ;
    public final C0WOA LIZJ;

    public C0WO9(StructType type, C0WOA marginParams, int i) {
        C0WOA paddingParams;
        if ((i & 2) != 0) {
            paddingParams = new C0WOA(0, 0, 0, 0);
        } else {
            paddingParams = null;
        }
        marginParams = (i & 4) != 0 ? new C0WOA(0, 0, 0, 0) : marginParams;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(paddingParams, "paddingParams");
        Intrinsics.checkNotNullParameter(marginParams, "marginParams");
        this.LIZ = type;
        this.LIZIZ = paddingParams;
        this.LIZJ = marginParams;
    }
}
