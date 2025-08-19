package X;

import android.opengl.EGLContext;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.vesdk.VERecorder;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762830vri implements InterfaceC1763540vsr {
    public final VERecorder LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Function0<ICameraController> LIZJ;
    public final CopyOnWriteArrayList<InterfaceC1763540vsr> LIZLLL;

    @Override // X.InterfaceC1762820vrh
    public final void LIZ() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1762830vri(VERecorder actualRecorder, Function0<Boolean> interceptCallback, Function0<? extends ICameraController> cameraControllerProvider) {
        Intrinsics.checkNotNullParameter(actualRecorder, "actualRecorder");
        Intrinsics.checkNotNullParameter(interceptCallback, "interceptCallback");
        Intrinsics.checkNotNullParameter(cameraControllerProvider, "cameraControllerProvider");
        this.LIZ = actualRecorder;
        this.LIZIZ = interceptCallback;
        this.LIZJ = cameraControllerProvider;
        this.LIZLLL = new CopyOnWriteArrayList<>();
    }

    @Override // X.InterfaceC1762820vrh
    public final void LIZIZ(EGLContext eGLContext, int i, int i2, int i3, int i4, long j, long j2) {
        if (this.LIZIZ.invoke().booleanValue()) {
            return;
        }
        Iterator<InterfaceC1763540vsr> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(eGLContext, i, i2, i3, i4, j, j2);
        }
    }
}
