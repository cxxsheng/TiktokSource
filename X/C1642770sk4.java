package X;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.anya.BaseMVIComposableViewModel;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.BaseMVIView;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.MVIBindingImpl;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcastgame.openplatform.interacttools.DraggableComponentDataStore;
import com.bytedance.android.live.componentsmarket.api.draggable.DraggableComponentState;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.ALambdaS100S0110000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0sk4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642770sk4 extends AbstractC21113717d6 {
    public final DraggableComponentDataStore a;
    public final ConcurrentHashMap<String, Boolean> b;
    public final List<BaseMVIViewModel<?, ?>> c;
    public final List<BaseMVIView<?, ?>> d;

    @Override // X.AbstractC21113717d6
    public final Collection<BaseMVIViewModel<?, ?>> LIZJ() {
        return this.c;
    }

    public C1642770sk4(DraggableComponentDataStore dataStore) {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.a = dataStore;
        this.b = new ConcurrentHashMap<>();
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    @Override // X.AbstractC21113717d6
    public final <STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> BaseMVIViewModel<STATE, ACTION> LIZLLL(Class<? extends BaseMVIViewModel<STATE, ACTION>> type) {
        BaseMVIComposableViewModel<DraggableComponentState, AbstractC1479640oUx> baseMVIComposableViewModel;
        Intrinsics.checkNotNullParameter(type, "type");
        final DraggableComponentDataStore draggableComponentDataStore = this.a;
        if (draggableComponentDataStore != null) {
            baseMVIComposableViewModel = new BaseMVIComposableViewModel<DraggableComponentState, AbstractC1479640oUx>(draggableComponentDataStore) { // from class: X.17sT
                public final DraggableComponentDataStore v;

                @Override // com.bytedance.android.anya.BaseMVIViewModel
                public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
                    return SetsKt__SetsJVMKt.setOf(this.v);
                }

                @Override // com.bytedance.android.anya.BaseMVIViewModel
                public final MVIState LJII(C1651970syu c1651970syu) {
                    Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
                    return new DraggableComponentState();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(CollectionsKt__CollectionsKt.emptyList());
                    Intrinsics.checkNotNullParameter(draggableComponentDataStore, "dataStore");
                    this.v = draggableComponentDataStore;
                    LJIJI();
                    InterfaceC21118217dp interfaceC21118217dp = draggableComponentDataStore.q;
                    KProperty<?>[] kPropertyArr = DraggableComponentDataStore.s;
                    LJJIIJZLJL(new C1479580oUr((C1479350oUU) interfaceC21118217dp.getValue(draggableComponentDataStore, kPropertyArr[10]), (DraggableComponentState.Style) draggableComponentDataStore.p.getValue(draggableComponentDataStore, kPropertyArr[9]), ((Number) draggableComponentDataStore.n.getValue(draggableComponentDataStore, kPropertyArr[7])).intValue()));
                }

                @Override // com.bytedance.android.anya.BaseMVIViewModel
                public final void LJIILL(InterfaceC1642620sjp interfaceC1642620sjp, InterfaceC289520BGh interfaceC289520BGh) {
                    int width;
                    int height;
                    int i;
                    AbstractC1479640oUx action = (AbstractC1479640oUx) interfaceC289520BGh;
                    Intrinsics.checkNotNullParameter(interfaceC1642620sjp, "<this>");
                    Intrinsics.checkNotNullParameter(action, "action");
                    if (!(action instanceof C1479620oUv) && (action instanceof C1479630oUw)) {
                        C1479630oUw c1479630oUw = (C1479630oUw) action;
                        this.v.LJIIIIZZ(c1479630oUw.LIZ);
                        if (c1479630oUw.LIZIZ) {
                            C1479350oUU c1479350oUU = c1479630oUw.LIZ;
                            if (C638160Otn.LIZJ()) {
                                Rect rectLIZ = C638160Otn.LIZ();
                                i = 0;
                                if (rectLIZ != null) {
                                    width = rectLIZ.width();
                                    height = rectLIZ.height();
                                } else {
                                    width = 1;
                                    height = 1;
                                }
                            } else {
                                ViewGroup viewGroup = this.v.f;
                                width = viewGroup.getWidth();
                                height = viewGroup.getHeight();
                                i = this.v.e.topMargin;
                            }
                            DraggableComponentDataStore draggableComponentDataStore2 = this.v;
                            float fLIZLLL = draggableComponentDataStore2.e.width * c1479350oUU.LIZLLL();
                            FrameLayout.LayoutParams layoutParams = draggableComponentDataStore2.e;
                            float f = width;
                            float f2 = (fLIZLLL + layoutParams.leftMargin) / f;
                            float fLJ = layoutParams.width * c1479350oUU.LJ();
                            FrameLayout.LayoutParams layoutParams2 = draggableComponentDataStore2.e;
                            float f3 = (fLJ + layoutParams2.leftMargin) / f;
                            float f4 = i;
                            float fLJFF = (layoutParams2.height * c1479350oUU.LJFF()) + f4;
                            float f5 = height;
                            float f6 = fLJFF / f5;
                            float fLIZIZ = ((draggableComponentDataStore2.e.height * c1479350oUU.LIZIZ()) + f4) / f5;
                            int iLJ = (int) (draggableComponentDataStore2.e.width * (c1479350oUU.LJ() - c1479350oUU.LIZLLL()));
                            int iLIZIZ = (int) (draggableComponentDataStore2.e.height * (c1479350oUU.LIZIZ() - c1479350oUU.LJFF()));
                            IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class);
                            if (iMiddlewareBroadcastService != null) {
                                iMiddlewareBroadcastService.updateCastSize(f2, f6, f3, fLIZIZ, iLJ, iLIZIZ);
                            }
                        }
                    }
                }

                @Override // com.bytedance.android.anya.BaseMVIViewModel
                public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
                    DraggableComponentState state = (DraggableComponentState) mVIState;
                    Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
                    Intrinsics.checkNotNullParameter(state, "state");
                    DraggableComponentDataStore draggableComponentDataStore2 = this.v;
                    ReadOnlyProperty readOnlyProperty = draggableComponentDataStore2.k;
                    KProperty<?>[] kPropertyArr = DraggableComponentDataStore.s;
                    c21109317cO.LJ((InterfaceC21118217dp) readOnlyProperty.getValue(draggableComponentDataStore2, kPropertyArr[4]), new ALambdaS980S0100000_43(state, 6));
                    DraggableComponentDataStore draggableComponentDataStore3 = this.v;
                    c21109317cO.LJ((InterfaceC21118217dp) draggableComponentDataStore3.h.getValue(draggableComponentDataStore3, kPropertyArr[1]), new ALambdaS980S0100000_43(state, 7));
                    DraggableComponentDataStore draggableComponentDataStore4 = this.v;
                    c21109317cO.LJ((InterfaceC21118217dp) draggableComponentDataStore4.j.getValue(draggableComponentDataStore4, kPropertyArr[3]), new ALambdaS980S0100000_43(state, 8));
                    DraggableComponentDataStore draggableComponentDataStore5 = this.v;
                    c21109317cO.LJ((InterfaceC21118217dp) draggableComponentDataStore5.g.getValue(draggableComponentDataStore5, kPropertyArr[0]), new ALambdaS980S0100000_43(state, 9));
                    DraggableComponentDataStore draggableComponentDataStore6 = this.v;
                    c21109317cO.LJ((InterfaceC21118217dp) draggableComponentDataStore6.i.getValue(draggableComponentDataStore6, kPropertyArr[2]), new ALambdaS980S0100000_43(state, 10));
                    DraggableComponentDataStore draggableComponentDataStore7 = this.v;
                    c21109317cO.LJ((InterfaceC21118217dp) draggableComponentDataStore7.l.getValue(draggableComponentDataStore7, kPropertyArr[5]), new ALambdaS980S0100000_43(state, 11));
                    DraggableComponentDataStore draggableComponentDataStore8 = this.v;
                    c21109317cO.LJ((InterfaceC21118217dp) draggableComponentDataStore8.f5730m.getValue(draggableComponentDataStore8, kPropertyArr[6]), new ALambdaS980S0100000_43(state, 12));
                }
            };
        } else {
            baseMVIComposableViewModel = null;
        }
        if (baseMVIComposableViewModel instanceof BaseMVIViewModel) {
            if (baseMVIComposableViewModel != null) {
                ((ArrayList) this.c).add(baseMVIComposableViewModel);
            }
        } else {
            baseMVIComposableViewModel = null;
        }
        DraggableComponentDataStore draggableComponentDataStore2 = this.a;
        draggableComponentDataStore2.getClass();
        draggableComponentDataStore2.LIZLLL(null, new ALambdaS100S0110000_32(draggableComponentDataStore2, true, 0));
        DraggableComponentDataStore draggableComponentDataStore3 = this.a;
        DraggableComponentState.Style style = DraggableComponentState.Style.HORIZONTAL;
        draggableComponentDataStore3.getClass();
        Intrinsics.checkNotNullParameter(style, "style");
        draggableComponentDataStore3.LIZLLL(null, new ALambdaS505S0200000_32(draggableComponentDataStore3, style, 4));
        return baseMVIComposableViewModel;
    }

    public final MVIBindingImpl LJFF(String createKey, AbstractC1642780sk5 view) {
        Intrinsics.checkNotNullParameter(createKey, "createKey");
        Intrinsics.checkNotNullParameter(view, "view");
        Boolean bool = this.b.get(createKey);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return null;
        }
        this.b.put(createKey, bool2);
        MVIBindingImpl mVIBindingImplLIZIZ = LIZIZ(view, C21209017sT.class);
        ((ArrayList) this.d).add(view);
        boolean z = CollectionsKt___CollectionsKt.lastOrNull((List) this.c) instanceof C21209017sT;
        this.b.put(createKey, Boolean.FALSE);
        return mVIBindingImplLIZIZ;
    }
}
