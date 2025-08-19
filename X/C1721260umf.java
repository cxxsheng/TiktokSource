package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.RipsViewPagerUI;
import com.ss.android.ugc.aweme.rips.State;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0umf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1721260umf<T extends RipsUI<?, ?>> implements InterfaceC1721300umj {
    public static final /* synthetic */ int c = 0;
    public final RipsNode<T> a;
    public final List<InterfaceC1721300umj> b;

    public final T LIZ() {
        RipsNode<T> ripsNode = this.a;
        if (ripsNode != null) {
            RipsUI<BasicRipsLogic<State>, State> ripsUILIZIZ = ripsNode.LIZIZ();
            Intrinsics.checkNotNull(ripsUILIZIZ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.im.rips.priority.config.NodeConfig");
            return ripsUILIZIZ;
        }
        throw new IllegalArgumentException("rips ui is required");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1721300umj
    public void LIZIZ(NestedRipsUI<?, ?> parent) {
        RipsUI<BasicRipsLogic<State>, State> ripsUILIZIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        RipsNode<T> ripsNode = this.a;
        if (ripsNode != null) {
            if (parent instanceof RipsViewPagerUI) {
                ((RipsViewPagerUI) parent).bindInternal(ripsNode.LIZIZ(), ripsNode.LIZIZ, ripsNode.LIZJ, ripsNode.LIZLLL, true);
            } else if ((parent instanceof BaseSlotRipsUI) && ripsNode.LJI) {
                BaseSlotRipsUI baseSlotRipsUI = (BaseSlotRipsUI) parent;
                RipsUI<BasicRipsLogic<State>, State> ripsUILIZIZ2 = ripsNode.LIZIZ();
                int i = ripsNode.LJ;
                Class<RipsUI<BasicRipsLogic<State>, State>> cls = ripsNode.LIZIZ;
                Class<BasicRipsLogic<State>> cls2 = ripsNode.LIZJ;
                Class<State> cls3 = ripsNode.LIZLLL;
                if (ripsUILIZIZ2 instanceof InterfaceC1720920um7) {
                    baseSlotRipsUI.linkToParent(ripsUILIZIZ2);
                    int iGenerateViewId = View.generateViewId();
                    baseSlotRipsUI.getRipsContext().LJFF(new C1720940um9(baseSlotRipsUI, iGenerateViewId), ripsUILIZIZ2, cls, cls2, cls3);
                    Map<Integer, List<C1720900um5>> slotMap = baseSlotRipsUI.getSlotMap();
                    Integer numValueOf = Integer.valueOf(i);
                    List<C1720900um5> arrayList = slotMap.get(numValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        slotMap.put(numValueOf, arrayList);
                    }
                    arrayList.add(new C1720900um5((InterfaceC1720920um7) ripsUILIZIZ2, iGenerateViewId));
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(ripsUILIZIZ2);
                    sb.append(" must implement SlotElement to bind a slot");
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            } else {
                parent.linkToParent(ripsNode.LIZIZ());
                parent.getRipsContext().bindInternal(ripsNode.LIZIZ(), ripsNode.LJ, ripsNode.LIZIZ, ripsNode.LIZJ, ripsNode.LIZLLL);
            }
        }
        List<InterfaceC1721300umj> list = this.b;
        if (list != null) {
            for (InterfaceC1721300umj interfaceC1721300umj : list) {
                RipsNode<T> ripsNode2 = this.a;
                if (ripsNode2 != null) {
                    ripsUILIZIZ = ripsNode2.LIZIZ();
                } else {
                    ripsUILIZIZ = null;
                }
                NestedRipsUI<?, ?> nestedRipsUI = (NestedRipsUI) ripsUILIZIZ;
                if (nestedRipsUI == null) {
                    nestedRipsUI = parent;
                }
                interfaceC1721300umj.LIZIZ(nestedRipsUI);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1721260umf(RipsNode<? extends T> ripsNode, List<? extends InterfaceC1721300umj> list) {
        this.a = ripsNode;
        this.b = list;
    }

    public /* synthetic */ C1721260umf(RipsNode ripsNode, int i) {
        this((i & 1) != 0 ? null : ripsNode, (List<? extends InterfaceC1721300umj>) null);
    }
}
