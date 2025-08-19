package X;

import X.InterfaceC374110Ees;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1038750d1q<S extends InterfaceC374110Ees, VM extends StateViewModel<S>> {
    public VM LIZ;
    public UIModule<S, VM> LIZIZ;
    public boolean LIZJ;
    public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZLLL;

    public abstract UIModule<S, VM> LIZLLL(VM vm);

    public abstract VM LJ();

    public LifecycleOwner LJII() {
        return null;
    }

    public void LJIIJ() {
    }

    public List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public AbstractC1038750d1q() {
        Intrinsics.checkNotNullExpressionValue(getClass().getSimpleName(), "getSimpleName(...)");
        this.LIZLLL = new ArrayList();
    }

    public final void LIZIZ() {
        this.LIZJ = true;
        VM vm = this.LIZ;
        UIModule<S, VM> uIModule = null;
        if (vm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            vm = null;
        }
        vm.Yk1();
        UIModule<S, VM> uIModule2 = this.LIZIZ;
        if (uIModule2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiModule");
        } else {
            uIModule = uIModule2;
        }
        uIModule.LJIL();
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            ((AbstractC1038750d1q) it.next()).LIZIZ();
        }
    }

    public final void LJIIIIZZ(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        LJIIIZ(rootView, null);
        LIZIZ();
    }

    public final void LJFF(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        VM vm = this.LIZ;
        if (vm != null) {
            vm.getClass();
            vm.cl1(event);
        }
        Iterator<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().LJFF(event);
        }
    }

    public final void LJI(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C1038630d1e.LIZ) {
            LJFF(event);
            return;
        }
        VM vm = this.LIZ;
        if (vm != null) {
            vm.tY0(event);
        }
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            ((AbstractC1038750d1q) it.next()).LJI(event);
        }
    }

    public final void LJIIIZ(View view, StateViewModel<?> stateViewModel) {
        VM vm = (VM) LJ();
        this.LIZ = vm;
        if (vm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            vm = null;
        }
        vm.getClass();
        if (stateViewModel != null) {
            VM vm2 = this.LIZ;
            if (vm2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                vm2 = null;
            }
            vm2.il1(stateViewModel);
        } else {
            VM vm3 = this.LIZ;
            if (vm3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                vm3 = null;
            }
            VM vm4 = this.LIZ;
            if (vm4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                vm4 = null;
            }
            vm3.il1(vm4);
        }
        VM vm5 = this.LIZ;
        if (vm5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            vm5 = null;
        }
        UIModule<S, VM> uIModuleLIZLLL = LIZLLL(vm5);
        this.LIZIZ = uIModuleLIZLLL;
        if (uIModuleLIZLLL == null) {
            try {
                Intrinsics.throwUninitializedPropertyAccessException("uiModule");
                uIModuleLIZLLL = null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.arc.component2.BaseComponent", "inint1", "java/lang/Exception", ProfileManager.VERSION);
                CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("component initView exception");
                commentLoggerBuilderLIZIZ.LJI = e;
                commentLoggerBuilderLIZIZ.LJ("BaseComponent", "initInternal");
                commentLoggerBuilderLIZIZ.LIZLLL();
            }
        }
        uIModuleLIZLLL.LJJII(view);
        UIModule<S, VM> uIModule = this.LIZIZ;
        if (uIModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiModule");
            uIModule = null;
        }
        uIModule.LJJIII(LJII());
        ((ArrayList) this.LIZLLL).clear();
        ((ArrayList) this.LIZLLL).addAll(LIZJ());
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            AbstractC1038750d1q abstractC1038750d1q = (AbstractC1038750d1q) it.next();
            try {
                VM vm6 = this.LIZ;
                if (vm6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    vm6 = null;
                }
                abstractC1038750d1q.LJIIIZ(view, vm6);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.arc.component2.BaseComponent", "inint1", "java/lang/Exception", ProfileManager.VERSION);
                CommentLoggerBuilder commentLoggerBuilderLIZIZ2 = C1053070dOw.LIZIZ("component initInternal exception");
                commentLoggerBuilderLIZIZ2.LJI = e2;
                commentLoggerBuilderLIZIZ2.LJ("BaseComponent", "initInternal");
                commentLoggerBuilderLIZIZ2.LIZLLL();
            }
        }
        LJIIJ();
    }
}
