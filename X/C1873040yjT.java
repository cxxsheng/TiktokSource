package X;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.annotation.CallFromDsl;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.ExtKt;
import com.bytedance.locallife.tempo2.view.TempoHorizontalScrollView;
import com.bytedance.locallife.tempo2.view.TempoScroll;
import com.bytedance.locallife.tempo2.view.TempoScrollView;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.facebook.yoga.YogaNode;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yjT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1873040yjT extends NodeViewHolder {
    public final TempoScroll LJIILJJIL;

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final View LJIILL() {
        return this.LJIILJJIL.LIZJ;
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LIZLLL() {
        C1873100yjZ c1873100yjZ = this.LJIILJJIL.LIZJ;
        if (c1873100yjZ.getChildCount() > 0) {
            int childCount = c1873100yjZ.getChildCount();
            boolean z = false;
            for (int i = 0; i < childCount; i++) {
                View childAt = c1873100yjZ.getChildAt(i);
                if ((childAt instanceof TempoHorizontalScrollView) && Intrinsics.areEqual(c1873100yjZ.a.LIZIZ, "horizontal")) {
                    childAt.setVisibility(0);
                } else if ((childAt instanceof TempoScrollView) && Intrinsics.areEqual(c1873100yjZ.a.LIZIZ, "vertical")) {
                    childAt.setVisibility(0);
                } else {
                    childAt.setVisibility(8);
                }
                z = true;
            }
            if (z) {
                return;
            }
        }
        if (Intrinsics.areEqual(c1873100yjZ.a.LIZIZ, "horizontal")) {
            c1873100yjZ.a.LJ(c1873100yjZ.c.getValue());
            c1873100yjZ.addView(c1873100yjZ.c.getValue());
        } else {
            c1873100yjZ.a.LJ(c1873100yjZ.b.getValue());
            c1873100yjZ.addView(c1873100yjZ.b.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder, com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJII(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        TempoScroll tempoScroll = this.LJIILJJIL;
        View viewLJIILL = childViewHolder.LJIILL();
        tempoScroll.getClass();
        if ((viewLJIILL instanceof InterfaceC1871030ygE) && (((InterfaceC1871030ygE) viewLJIILL).getViewHolder() instanceof C1871220ygX)) {
            ExtKt.LIZLLL(viewLJIILL, tempoScroll.LIZLLL);
        } else {
            ExtKt.LIZLLL(viewLJIILL, tempoScroll.LJ);
        }
    }

    @CallFromDsl(methodName = "scrollTo")
    public final void scrollTo(Map<String, ? extends Object> args) {
        Integer numValueOf;
        Integer num;
        int iIntValue;
        int top;
        int top2;
        String string;
        Intrinsics.checkNotNullParameter(args, "args");
        Object obj = args.get("offset");
        Object obj2 = null;
        if (obj != null && (string = obj.toString()) != null) {
            numValueOf = Integer.valueOf((int) Float.parseFloat(string));
        } else {
            numValueOf = null;
        }
        Object obj3 = args.get("index");
        if (obj3 instanceof Integer) {
            num = (Integer) obj3;
        } else {
            num = null;
        }
        Object obj4 = args.get("smooth");
        if (obj4 instanceof Boolean) {
            obj2 = obj4;
        }
        boolean zAreEqual = Intrinsics.areEqual(obj2, Boolean.FALSE);
        if (num == null) {
            if (numValueOf == null) {
                return;
            }
            if (zAreEqual) {
                this.LJIILJJIL.LIZJ.LJII(C1870960yg7.LIZIZ(numValueOf));
                return;
            } else {
                this.LJIILJJIL.LIZJ.LJIIIIZZ(C1870960yg7.LIZIZ(numValueOf));
                return;
            }
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        if (zAreEqual) {
            C1873100yjZ c1873100yjZ = this.LJIILJJIL.LIZJ;
            int iIntValue2 = num.intValue();
            int iLIZIZ = C1870960yg7.LIZIZ(Integer.valueOf(iIntValue));
            if (iIntValue2 >= 0) {
                if (iIntValue2 < c1873100yjZ.a.LJ.getChildCount()) {
                    View childAt = c1873100yjZ.a.LJ.getChildAt(iIntValue2);
                    if (Intrinsics.areEqual(c1873100yjZ.a.LIZIZ, "horizontal")) {
                        top2 = childAt.getLeft();
                    } else {
                        top2 = childAt.getTop();
                    }
                    c1873100yjZ.LJII(top2 + iLIZIZ);
                    return;
                }
                return;
            }
            c1873100yjZ.getClass();
            return;
        }
        C1873100yjZ c1873100yjZ2 = this.LJIILJJIL.LIZJ;
        int iIntValue3 = num.intValue();
        int iLIZIZ2 = C1870960yg7.LIZIZ(Integer.valueOf(iIntValue));
        if (iIntValue3 >= 0) {
            if (iIntValue3 >= c1873100yjZ2.a.LJ.getChildCount()) {
                return;
            }
            View childAt2 = c1873100yjZ2.a.LJ.getChildAt(iIntValue3);
            if (Intrinsics.areEqual(c1873100yjZ2.a.LIZIZ, "horizontal")) {
                top = childAt2.getLeft();
            } else {
                top = childAt2.getTop();
            }
            c1873100yjZ2.LJIIIIZZ(top + iLIZIZ2);
            return;
        }
        c1873100yjZ2.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1873040yjT(Context context, AbstractC1870310yf4 widget) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIILJJIL = new TempoScroll(context);
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJIIJ(NodeHolder childViewHolder, StretchNode childStretchNode) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        Intrinsics.checkNotNullParameter(childStretchNode, "childStretchNode");
        super.LJIIJ(childViewHolder, childStretchNode);
        YogaNode yogaNode = childViewHolder.LJI;
        if (yogaNode != null) {
            yogaNode.setFlexShrink(0.0f);
        }
        View viewLJIILL = childViewHolder.LJIILL();
        if (viewLJIILL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIILL, new LinearLayout.LayoutParams(-2, -2));
        }
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder, com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJIIJJI(C1869320ydT loadConfig, StretchNode node, TempoTemplateCard tempoTemplateCard) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(tempoTemplateCard, "tempoTemplateCard");
        super.LJIIJJI(loadConfig, node, tempoTemplateCard);
        C1873100yjZ c1873100yjZ = this.LJIILJJIL.LIZJ;
        if ((c1873100yjZ instanceof InterfaceC1871030ygE) && c1873100yjZ != null) {
            c1873100yjZ.setClipsToBounds(true);
        }
        TempoScroll tempoScroll = this.LJIILJJIL;
        tempoScroll.LJFF = this;
        if (loadConfig.LJIILIIL == TempoTemplateCard.RefreshFrom.LOAD) {
            tempoScroll.LJJI = null;
        }
    }
}
