package X;

import Y.AObjectS80S0200000_24;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e44, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078570e44 implements InterfaceC1078530e40 {
    public final ChainLifecycleOwner a;
    public final boolean b;
    public InterfaceC1078530e40 c;
    public LifecycleRegistry d;
    public final Lazy e;
    public Lifecycle.Event f;
    public Lifecycle.Event g;
    public final Lazy h;
    public final Lazy i;

    @Override // com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner
    public final ChainLifecycleOwner SR() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.d;
    }

    @Override // com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner
    public final ChainLifecycleOwner.Scope kL() {
        return ChainLifecycleOwner.Scope.V_HOLDER;
    }

    @Override // X.InterfaceC1078530e40
    public final ViewModelStore aK() {
        return (ViewModelStore) this.h.getValue();
    }

    public final void LIZ() {
        Lifecycle.Event event;
        Lifecycle.Event event2 = this.f;
        Lifecycle.Event event3 = Lifecycle.Event.ON_ANY;
        if (event2 != event3 && this.g != event3) {
            Lifecycle.State targetState = event2.getTargetState();
            if (targetState.isAtLeast(Lifecycle.State.RESUMED) || this.g.getTargetState().compareTo(targetState) < 0) {
                event = this.g;
            } else {
                event = this.f;
            }
            switch (C277630Ane.LIZ[event.ordinal()]) {
                case 1:
                case 3:
                case 4:
                    this.d.handleLifecycleEvent(event);
                    ((C1068520dnr) ((Lazy) this.e.getValue()).getValue()).Yk1(event);
                    break;
                case 2:
                case 5:
                case 6:
                    ((C1068520dnr) ((Lazy) this.e.getValue()).getValue()).Yk1(event);
                    this.d.handleLifecycleEvent(event);
                    break;
            }
        }
    }

    @Override // X.InterfaceC1078530e40
    public final void dW0(C1078540e41 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.b) {
            return;
        }
        ((List) this.i.getValue()).add(observer);
    }

    public C1078570e44(ChainLifecycleOwner chainParent) {
        Intrinsics.checkNotNullParameter(chainParent, "chainParent");
        this.a = chainParent;
        this.b = false;
        this.d = new LifecycleRegistry(this);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 4));
        Lifecycle.Event event = Lifecycle.Event.ON_ANY;
        this.f = event;
        this.g = event;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS322S0000000_24.get$arr$(9));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS317S0000000_19.get$arr$(128));
        this.d.setCurrentState(Lifecycle.State.INITIALIZED);
        ChainLifecycleOwner chainLifecycleOwnerLIZLLL = C1076210e0G.LIZLLL(this);
        Intrinsics.checkNotNull(chainLifecycleOwnerLIZLLL, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
        C1072130dtg<Lifecycle.Event> c1072130dtg = ((C1068520dnr) new ViewModelProvider(((ViewModelStoreOwner) chainLifecycleOwnerLIZLLL).getViewModelStore(), new ViewModelProvider.NewInstanceFactory(), C389440F8p.LIZIZ).get(C1068520dnr.class)).a;
        c1072130dtg.LJ(new AObjectS80S0200000_24(c1072130dtg, this, 0));
    }
}
