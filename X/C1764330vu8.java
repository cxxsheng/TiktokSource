package X;

import android.opengl.EGLContext;
import com.ss.android.vesdk.VERecorder;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vu8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764330vu8 implements InterfaceC1763630vt0, InterfaceC703850RcS {
    public final Function0<Boolean> LIZ;
    public final Function0<Boolean> LIZIZ;
    public final CopyOnWriteArrayList<InterfaceC1763630vt0> LIZJ;
    public final CopyOnWriteArrayList<InterfaceC703850RcS> LIZLLL;

    @Override // X.InterfaceC1762820vrh
    public final void LIZ() {
    }

    @Override // X.InterfaceC703850RcS
    public final void LIZJ() {
        if (this.LIZ.invoke().booleanValue()) {
            return;
        }
        Iterator<InterfaceC703850RcS> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
        if (this.LIZIZ.invoke().booleanValue()) {
            Iterator<InterfaceC1763630vt0> it2 = this.LIZJ.iterator();
            while (it2.hasNext()) {
                it2.next().LIZIZ(null, 0, 0, 0, 0, 0L, 0L);
            }
        }
    }

    public C1764330vu8(VERecorder recorder, Function0<Boolean> interceptCallbacks, Function0<Boolean> usingTitanFirstFrame) {
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(interceptCallbacks, "interceptCallbacks");
        Intrinsics.checkNotNullParameter(usingTitanFirstFrame, "usingTitanFirstFrame");
        this.LIZ = interceptCallbacks;
        this.LIZIZ = usingTitanFirstFrame;
        this.LIZJ = new CopyOnWriteArrayList<>();
        this.LIZLLL = new CopyOnWriteArrayList<>();
    }

    @Override // X.InterfaceC1762820vrh
    public final void LIZIZ(EGLContext eGLContext, int i, int i2, int i3, int i4, long j, long j2) {
        if (this.LIZ.invoke().booleanValue()) {
            return;
        }
        Iterator<InterfaceC1763630vt0> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(eGLContext, i, i2, i3, i4, j, j2);
        }
    }
}
