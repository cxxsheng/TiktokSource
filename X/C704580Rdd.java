package X;

import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rdd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704580Rdd {
    public final C0RSH LIZ;
    public final IRecorder LIZIZ;
    public final C703910RcY LIZJ;
    public final C704310RdC LIZLLL;
    public final Function0<ICaptureSessionContext> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C704580Rdd) {
            return CheckNpe.checkEqual(((C704580Rdd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CaptureSessionConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C704580Rdd(C0RSH globalContext, IRecorder recorder, C703910RcY shakeFreeManager, C704310RdC sessionEventDispatcher, Function0<ICaptureSessionContext> sessionContextProvider) {
        Intrinsics.checkNotNullParameter(globalContext, "globalContext");
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(shakeFreeManager, "shakeFreeManager");
        Intrinsics.checkNotNullParameter(sessionEventDispatcher, "sessionEventDispatcher");
        Intrinsics.checkNotNullParameter(sessionContextProvider, "sessionContextProvider");
        this.LIZ = globalContext;
        this.LIZIZ = recorder;
        this.LIZJ = shakeFreeManager;
        this.LIZLLL = sessionEventDispatcher;
        this.LJ = sessionContextProvider;
    }
}
