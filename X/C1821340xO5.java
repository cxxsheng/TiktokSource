package X;

import com.bytedance.android.xr.fusion.view.ModelUpdateReason;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xO5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821340xO5 {
    public final long LIZ;
    public final CallerState LIZIZ;
    public final C1828450xZY LIZJ;
    public final ModelUpdateReason LIZLLL;

    public C1821340xO5(long j, CallerState status, C1828450xZY c1828450xZY, ModelUpdateReason modelUpdateReason) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(modelUpdateReason, "modelUpdateReason");
        this.LIZ = j;
        this.LIZIZ = status;
        this.LIZJ = c1828450xZY;
        this.LIZLLL = modelUpdateReason;
    }
}
