package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0xu4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1841170xu4 implements ByteXGenericLifecycleObserver {
    public InterfaceC1838040xp1 b;
    public final C1841160xu3 a = new C1841160xu3();
    public CoroutineScope c = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public C1841750xv0 LJIIIZ() {
        return this.a.LJIIIZ;
    }

    public InterfaceC1841320xuJ LJIIJ() {
        return this.a.LIZIZ;
    }

    public C0MR9 LJIIJJI() {
        return this.a.LJIIIIZZ.LIZIZ;
    }

    public C1841790xv4 LJIILIIL() {
        return this.a.LJII;
    }

    public C0MR6 LJIILJJIL() {
        return this.a.LJIIIIZZ.LIZLLL;
    }

    public C0MQR LJIILL() {
        return this.a.LJIIIIZZ.LIZJ;
    }

    public Map<String, String> LJIILLIIL() {
        return this.a.LJIIJ;
    }

    public C0MQE LJIIZILJ() {
        return this.a.LIZ;
    }

    public C1843580xxx LJIJ() {
        return this.a.LJI;
    }

    public C1841250xuC LJIJI() {
        return this.a.LIZJ;
    }

    public C1843620xy1 LJIJJ() {
        return this.a.LJ;
    }

    public C1841830xv8 LJIJJLI() {
        return this.a.LIZLLL;
    }

    public C1841770xv2 LJIL() {
        return this.a.LJFF;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        CoroutineScopeKt.cancel$default(this.c, null, 1, null);
    }

    public C1841760xv1 LJIIL() {
        C1841260xuD c1841260xuD = this.a.LJIIIIZZ;
        if (c1841260xuD != null) {
            return c1841260xuD.LIZ;
        }
        return null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        CoroutineScopeKt.cancel$default(this.c, null, 1, null);
        this.c = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    public final void LJIIIIZZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1841160xu3 c1841160xu3 = this.a;
        C1841250xuC styleParams = LJIJI();
        c1841160xu3.getClass();
        Intrinsics.checkNotNullParameter(styleParams, "styleParams");
        c1841160xu3.LIZJ = styleParams;
        c1841160xu3.LIZLLL = LJIJJLI();
        c1841160xu3.LJ = LJIJJ();
        c1841160xu3.LIZLLL = LJIJJLI();
        c1841160xu3.LJII = LJIILIIL();
        this.a.getClass();
        this.a.getClass();
        c1841160xu3.LJFF = LJIL();
        c1841160xu3.LJI = LJIJ();
        C1841330xuK c1841330xuK = new C1841330xuK();
        c1841330xuK.LIZ = LJIIL();
        C0MR9 cellRender = LJIIJJI();
        Intrinsics.checkNotNullParameter(cellRender, "cellRender");
        c1841330xuK.LIZIZ = cellRender;
        c1841330xuK.LIZJ = LJIILL();
        this.a.LJIIIIZZ.getClass();
        c1841330xuK.LIZLLL = LJIILJJIL();
        c1841160xu3.LJIIIIZZ = new C1841260xuD(c1841330xuK);
        c1841160xu3.LJIIIZ = LJIIIZ();
        C0MQE pageParams = LJIIZILJ();
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        c1841160xu3.LIZ = pageParams;
        c1841160xu3.LJIIJ = LJIILLIIL();
        final InterfaceC1841320xuJ interfaceC1841320xuJLJIIJ = LJIIJ();
        if (interfaceC1841320xuJLJIIJ == null) {
            interfaceC1841320xuJLJIIJ = new InterfaceC1841320xuJ() { // from class: X.0xud
                @Override // X.InterfaceC1841320xuJ
                public final InterfaceC1101400eet LIZIZ() {
                    return null;
                }

                @Override // X.InterfaceC1841320xuJ
                public final InterfaceC1841800xv5 LIZJ() {
                    return null;
                }

                @Override // X.InterfaceC1841320xuJ
                public final C0MQ5 LJ() {
                    return null;
                }

                @Override // X.InterfaceC1841320xuJ
                public final void LJFF(List<C1842120xvb> selectedDataList) {
                    Intrinsics.checkNotNullParameter(selectedDataList, "selectedDataList");
                }

                @Override // X.InterfaceC1841320xuJ
                public final void LJII(InterfaceC1838040xp1 pickerContext) {
                    Intrinsics.checkNotNullParameter(pickerContext, "pickerContext");
                }
            };
        }
        c1841160xu3.LIZIZ = new InterfaceC1841320xuJ(interfaceC1841320xuJLJIIJ, this) { // from class: X.0xuA
            public final InterfaceC1841320xuJ LIZ;
            public final C1841170xu4 LIZIZ;

            @Override // X.InterfaceC1841320xuJ
            public final InterfaceC1101400eet LIZIZ() {
                return this.LIZ.LIZIZ();
            }

            @Override // X.InterfaceC1841320xuJ
            public final InterfaceC1841800xv5 LIZJ() {
                return this.LIZ.LIZJ();
            }

            @Override // X.InterfaceC1841320xuJ
            public final C0MQ5 LJ() {
                return this.LIZ.LJ();
            }

            @Override // X.InterfaceC1841320xuJ
            public final void LJFF(List<C1842120xvb> selectedDataList) {
                Intrinsics.checkNotNullParameter(selectedDataList, "selectedDataList");
                this.LIZ.LJFF(selectedDataList);
            }

            @Override // X.InterfaceC1841320xuJ
            public final void LJII(InterfaceC1838040xp1 pickerContext) {
                Lifecycle lifecycle;
                Intrinsics.checkNotNullParameter(pickerContext, "pickerContext");
                this.LIZIZ.b = pickerContext;
                LifecycleOwner lifecycleOwner = pickerContext.lifecycleOwner();
                if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.addObserver(this.LIZIZ);
                }
                this.LIZ.LJII(pickerContext);
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1841320xuJLJIIJ, "rawCallback");
                Intrinsics.checkNotNullParameter(this, "launcher");
                this.LIZ = interfaceC1841320xuJLJIIJ;
                this.LIZIZ = this;
            }
        };
        C1841160xu3 c1841160xu32 = this.a;
        c1841160xu32.getClass();
        C0MRH.LIZ(context, new C1841180xu5(c1841160xu32));
    }
}
