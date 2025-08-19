package X;

import Y.AActionS415S0200000_32;
import android.view.View;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.arch.lifecycle.ITbLifecycle;
import com.bytedance.android.livesdk.arch.task.TbTaskFlower;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sD6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1622330sD6 implements ITbLifecycle {
    public final InterfaceC1621930sCS LIZ;
    public final List<InterfaceC1622790sDq> LIZIZ;
    public final List<InterfaceC1622660sDd> LIZJ;
    public View LIZLLL;
    public boolean LJ;
    public final PropertyOwner<ITbLifecycle.State> LJFF;

    public abstract AbstractC1941107cE LIZJ();

    public abstract ToolbarMatchInterface LIZLLL();

    public void LJII() {
    }

    public void LJIIIIZZ() {
        this.LJ = false;
    }

    public void LJIIIZ() {
    }

    public abstract void LJIILJJIL(ToolbarMatchInterface toolbarMatchInterface);

    public final C1606520rnb<C1622310sD4> LJ() {
        C1606520rnb<C1622310sD4> c1606520rnbLifecycle;
        InterfaceC1622450sDI interfaceC1622450sDIUd;
        InterfaceC1622060sCf interfaceC1622060sCfLJFF = LJFF();
        if (interfaceC1622060sCfLJFF != null && (interfaceC1622450sDIUd = interfaceC1622060sCfLJFF.Ud()) != null) {
            c1606520rnbLifecycle = interfaceC1622450sDIUd.lifecycle();
        } else {
            c1606520rnbLifecycle = null;
        }
        if (!(c1606520rnbLifecycle instanceof C1606520rnb)) {
            return null;
        }
        return c1606520rnbLifecycle;
    }

    public final InterfaceC1622060sCf LJFF() {
        IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
        if (iToolbarService != null) {
            return iToolbarService.getTbContext(this.LIZ.LIZ(), this.LIZ.getDataCenter());
        }
        return null;
    }

    public final boolean LJI() {
        if (this.LJFF.c.compareTo(ITbLifecycle.State.Showed) >= 0 && this.LJFF.c.compareTo(ITbLifecycle.State.Hidden) < 0) {
            return true;
        }
        return false;
    }

    public final void LJIILIIL() {
        TbTaskFlower tbTaskFlowerIa1;
        InterfaceC1622060sCf interfaceC1622060sCfLJFF = LJFF();
        if (interfaceC1622060sCfLJFF != null && (tbTaskFlowerIa1 = interfaceC1622060sCfLJFF.Ia1()) != null) {
            tbTaskFlowerIa1.LIZIZ(new C1622880sDz(C1622400sDD.LIZIZ, this));
        }
    }

    public final void LIZIZ() {
        TbTaskFlower tbTaskFlowerIa1;
        InterfaceC1622060sCf interfaceC1622060sCfLJFF = LJFF();
        if (interfaceC1622060sCfLJFF != null && (tbTaskFlowerIa1 = interfaceC1622060sCfLJFF.Ia1()) != null) {
            C1622880sDz c1622880sDz = new C1622880sDz(C1622390sDC.LIZIZ, this);
            AbstractC1621970sCW abstractC1621970sCWLJIILL = ((C1622070sCg) this).LJIILL();
            Intrinsics.checkNotNullParameter(abstractC1621970sCWLJIILL, "<this>");
            c1622880sDz.LIZLLL = Intrinsics.areEqual(abstractC1621970sCWLJIILL, C1621960sCV.LIZJ);
            tbTaskFlowerIa1.LIZIZ(c1622880sDz);
        }
    }

    public AbstractC1622330sD6(C1622100sCj env) {
        Intrinsics.checkNotNullParameter(env, "env");
        this.LIZ = env;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
        this.LJFF = new PropertyOwner<>(ITbLifecycle.State.Initialized, AFLambdaS445S0000000_32.get$arr$(9));
    }

    public final Disposable LJIIJ(InterfaceC1622790sDq showInterceptor) {
        Intrinsics.checkNotNullParameter(showInterceptor, "showInterceptor");
        if (!((ArrayList) this.LIZIZ).contains(showInterceptor)) {
            ((ArrayList) this.LIZIZ).add(showInterceptor);
        }
        Disposable disposableLIZ = Disposables.LIZ(new AActionS415S0200000_32(this, showInterceptor, 2));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        return disposableLIZ;
    }

    public final Disposable LJIIJJI(AbstractC1622360sD9 plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        if (!((ArrayList) this.LIZJ).contains(plugin)) {
            ((ArrayList) this.LIZJ).add(plugin);
        }
        Disposable disposableLIZ = Disposables.LIZ(new AActionS415S0200000_32(this, plugin, 3));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        return disposableLIZ;
    }

    @Override // com.bytedance.android.livesdk.arch.lifecycle.ITbLifecycle
    public final void LIZ(ITbLifecycle.State state) {
        C1606520rnb<C1622310sD4> c1606520rnbLJ;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C1622340sD7.LIZ[state.ordinal()];
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6 && (c1606520rnbLJ = LJ()) != null) {
                            c1606520rnbLJ.LIZJ(new C1622310sD4(this, ITbLifecycle.State.Hidden));
                        }
                    } else {
                        C1606520rnb<C1622310sD4> c1606520rnbLJ2 = LJ();
                        if (c1606520rnbLJ2 != null) {
                            c1606520rnbLJ2.LIZJ(new C1622310sD4(this, ITbLifecycle.State.Showed));
                        }
                    }
                } else {
                    C1606520rnb<C1622310sD4> c1606520rnbLJ3 = LJ();
                    if (c1606520rnbLJ3 != null) {
                        c1606520rnbLJ3.LIZJ(new C1622310sD4(this, ITbLifecycle.State.Started));
                    }
                }
            } else {
                LJII();
                C1606520rnb<C1622310sD4> c1606520rnbLJ4 = LJ();
                if (c1606520rnbLJ4 != null) {
                    c1606520rnbLJ4.LIZJ(new C1622310sD4(this, ITbLifecycle.State.Created));
                }
            }
        } else {
            C1606520rnb<C1622310sD4> c1606520rnbLJ5 = LJ();
            if (c1606520rnbLJ5 != null) {
                c1606520rnbLJ5.LIZJ(new C1622310sD4(this, ITbLifecycle.State.Destroyed));
            }
            LJIIIIZZ();
        }
        this.LJFF.LIZJ(state);
    }

    public final Disposable LJIIL(AbstractC1622360sD9 plugin, Function0 predicate) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (((Boolean) predicate.invoke()).booleanValue()) {
            return LJIIJJI(plugin);
        }
        Disposable disposableEmpty = Disposables.empty();
        Intrinsics.checkNotNullExpressionValue(disposableEmpty, "empty(...)");
        return disposableEmpty;
    }
}
