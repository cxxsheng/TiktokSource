package X;

import Y.AObjectS80S0200000_24;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.ugc.aweme.category.component.viewholder.QueryRVHolder;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e43, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1078560e43<PageData, ListItem, RealItem> extends QueryRVHolder implements InterfaceC1078530e40, InterfaceC1068150dnG, InterfaceC2180351AEs<ListItem>, InterfaceC2180361AEt {
    public final /* synthetic */ C1078570e44 b;
    public final C1075010dyK<PageData> c;
    public boolean d;
    public boolean e;
    public int f;
    public RealItem g;

    @Override // X.InterfaceC1078530e40
    public final ViewModelStore aK() {
        return this.b.aK();
    }

    @Override // X.InterfaceC1078530e40
    public final void dW0(C1078540e41 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b.dW0(observer);
    }

    @Override // X.InterfaceC1068150dnG
    public final ChainLifecycleOwner getOwner() {
        return this;
    }

    public abstract void i2();

    public void onAttach() {
    }

    public void onDetach() {
    }

    public abstract void onUnbind();

    @Override // com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner
    public final ChainLifecycleOwner SR() {
        return this.b.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b.d;
    }

    @Override // com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner
    public final ChainLifecycleOwner.Scope kL() {
        this.b.getClass();
        return ChainLifecycleOwner.Scope.V_HOLDER;
    }

    @Override // X.InterfaceC2180361AEt
    public final void LIZIZ() {
        j2(this, Lifecycle.Event.ON_RESUME);
        onAttach();
        this.e = true;
    }

    @Override // X.InterfaceC2180361AEt
    public final void detach() {
        if (!this.e) {
            return;
        }
        this.e = false;
        onDetach();
        j2(this, Lifecycle.Event.ON_PAUSE);
    }

    @Override // X.InterfaceC2180351AEs
    public final void unbind() {
        if (!this.d) {
            return;
        }
        this.d = false;
        onUnbind();
        j2(this, Lifecycle.Event.ON_STOP);
        j2(this, Lifecycle.Event.ON_DESTROY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bind(ListItem listitem, int i) {
        this.f = i;
        this.g = listitem;
        j2(this, Lifecycle.Event.ON_CREATE);
        j2(this, Lifecycle.Event.ON_START);
        i2();
        this.d = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1078560e43(View itemView, C1075010dyK<PageData> vhContext) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.b = new C1078570e44(vhContext.LIZIZ);
        this.c = vhContext;
        this.f = -1;
        ChainLifecycleOwner chainLifecycleOwnerLIZLLL = C1076210e0G.LIZLLL(this);
        Intrinsics.checkNotNull(chainLifecycleOwnerLIZLLL, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
        C1072130dtg<Lifecycle.Event> c1072130dtg = ((C1068520dnr) new ViewModelProvider(((ViewModelStoreOwner) chainLifecycleOwnerLIZLLL).getViewModelStore(), new ViewModelProvider.NewInstanceFactory(), C389440F8p.LIZIZ).get(C1068520dnr.class)).a;
        c1072130dtg.LJ(new AObjectS80S0200000_24(c1072130dtg, this, 1));
    }

    public final void j2(InterfaceC1078530e40 source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        C1078570e44 c1078570e44 = this.b;
        c1078570e44.getClass();
        c1078570e44.c = source;
        c1078570e44.g = event;
        int i = C277630Ane.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2 && !c1078570e44.b) {
                c1078570e44.aK().clear();
                Iterator it = ((List) c1078570e44.i.getValue()).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1078550e42) it.next()).onClear();
                }
            }
        } else if (c1078570e44.d.getCurrentState() != Lifecycle.State.INITIALIZED) {
            c1078570e44.d = new LifecycleRegistry(c1078570e44);
        }
        c1078570e44.LIZ();
    }

    @Override // X.InterfaceC2180351AEs
    public final void d(ListItem listitem, int i, C1078580e45 query, C2180391AEw<ListItem, ?, ?> manager) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(manager, "manager");
        bind(listitem, i);
    }
}
