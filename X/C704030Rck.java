package X;

import Y.AObjectS307S0100000_16;
import Y.AObjectS496S0100000_16;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704030Rck {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<Pair<? extends C0RA8<?>, ICaptureSessionContext>, Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C704030Rck) {
            return CheckNpe.checkEqual(((C704030Rck) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ObserverConfig:%s,%s,%s", LIZ());
    }

    public C704030Rck(AObjectS496S0100000_16 onCloseCameraEvent, AObjectS496S0100000_16 mayEnableReverseCamera, AObjectS307S0100000_16 sessionContextChanged) {
        Intrinsics.checkNotNullParameter(onCloseCameraEvent, "onCloseCameraEvent");
        Intrinsics.checkNotNullParameter(mayEnableReverseCamera, "mayEnableReverseCamera");
        Intrinsics.checkNotNullParameter(sessionContextChanged, "sessionContextChanged");
        this.LIZ = onCloseCameraEvent;
        this.LIZIZ = mayEnableReverseCamera;
        this.LIZJ = sessionContextChanged;
    }
}
