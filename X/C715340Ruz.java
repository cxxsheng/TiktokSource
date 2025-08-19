package X;

import android.view.SurfaceView;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ruz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715340Ruz {
    public VEEditor LIZ;
    public final AtomicBoolean LIZIZ;
    public InterfaceC730870Sew LIZJ;
    public volatile VECommonCallback LIZLLL;
    public volatile VECommonCallback LJ;

    public C715340Ruz(String workSpace, SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        this.LIZIZ = new AtomicBoolean(false);
        new InterfaceC730870Sew() { // from class: X.0Rv0
            @Override // X.InterfaceC730870Sew
            public final void LJIILLIIL() {
                InterfaceC730870Sew interfaceC730870Sew;
                if (this.LIZ.LIZIZ.compareAndSet(false, true) && (interfaceC730870Sew = this.LIZ.LIZJ) != null) {
                    interfaceC730870Sew.LJIILLIIL();
                }
            }
        };
    }
}
