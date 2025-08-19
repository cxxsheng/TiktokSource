package X;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.annotation.CallFromDsl;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.view.ExtKt;
import com.bytedance.ies.ugc.aweme.evil.view.TempoHorizontalScrollView;
import com.bytedance.ies.ugc.aweme.evil.view.TempoScroll;
import com.bytedance.ies.ugc.aweme.evil.view.TempoScrollView;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.facebook.yoga.YogaNode;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.0yjX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1873080yjX extends AbstractC1870930yg4 {
    public final TempoScroll LJIIJ;

    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final View LJIL() {
        return this.LJIIJ.LIZJ;
    }

    @Override // X.AbstractC1870930yg4, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJ() {
        C1873090yjY c1873090yjY = this.LJIIJ.LIZJ;
        if (c1873090yjY.getChildCount() > 0) {
            int childCount = c1873090yjY.getChildCount();
            boolean z = false;
            for (int i = 0; i < childCount; i++) {
                View view = c1873090yjY.getChildAt(i);
                if ((view instanceof TempoHorizontalScrollView) && Intrinsics.areEqual(c1873090yjY.c.LIZIZ, "horizontal")) {
                    view.setVisibility(0);
                } else if ((view instanceof TempoScrollView) && Intrinsics.areEqual(c1873090yjY.c.LIZIZ, "vertical")) {
                    view.setVisibility(0);
                } else {
                    Intrinsics.checkNotNullExpressionValue(view, "view");
                    view.setVisibility(8);
                }
                z = true;
            }
            if (z) {
                return;
            }
        }
        if (Intrinsics.areEqual(c1873090yjY.c.LIZIZ, "horizontal")) {
            c1873090yjY.c.LIZLLL(c1873090yjY.b.getValue());
            c1873090yjY.addView(c1873090yjY.b.getValue());
        } else {
            c1873090yjY.c.LIZLLL(c1873090yjY.a.getValue());
            c1873090yjY.addView(c1873090yjY.a.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1870930yg4, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJIIIZ(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        TempoScroll tempoScroll = this.LJIIJ;
        View viewLJIL = childViewHolder.LJIL();
        tempoScroll.getClass();
        if ((viewLJIL instanceof InterfaceC1872570yii) && (((InterfaceC1872570yii) viewLJIL).getViewHolder() instanceof C1871250yga)) {
            ExtKt.LIZJ(viewLJIL, tempoScroll.LIZLLL);
        } else {
            ExtKt.LIZJ(viewLJIL, tempoScroll.LJ);
        }
    }

    @CallFromDsl(methodName = "scrollTo")
    public final void scrollTo(List<? extends Object> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(String.valueOf(CollectionsKt___CollectionsKt.getOrNull(args, 0)));
        if (doubleOrNull != null) {
            double dDoubleValue = doubleOrNull.doubleValue();
            if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.getOrNull(args, 1), Boolean.FALSE)) {
                C1873090yjY c1873090yjY = this.LJIIJ.LIZJ;
                int iLIZ = C1868950ycs.LIZ(Integer.valueOf((int) dDoubleValue));
                if (c1873090yjY.b.isInitialized()) {
                    c1873090yjY.b.getValue().scrollTo(c1873090yjY.c.LJJII + iLIZ, 0);
                }
                if (c1873090yjY.a.isInitialized()) {
                    c1873090yjY.a.getValue().scrollTo(0, iLIZ + c1873090yjY.c.LJJIFFI);
                    return;
                }
                return;
            }
            C1873090yjY c1873090yjY2 = this.LJIIJ.LIZJ;
            int iLIZ2 = C1868950ycs.LIZ(Integer.valueOf((int) dDoubleValue));
            if (c1873090yjY2.b.isInitialized()) {
                c1873090yjY2.b.getValue().smoothScrollTo(c1873090yjY2.c.LJJII + iLIZ2, 0);
            }
            if (!c1873090yjY2.a.isInitialized()) {
                return;
            }
            c1873090yjY2.a.getValue().smoothScrollTo(0, iLIZ2 + c1873090yjY2.c.LJJIFFI);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1873080yjX(Context context, AbstractC1868520ycB widget) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIIJ = new TempoScroll(context);
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJIIL(NodeHolder childViewHolder, EvilStretchNode stretchNode) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        Intrinsics.checkNotNullParameter(stretchNode, "stretchNode");
        super.LJIIL(childViewHolder, stretchNode);
        YogaNode yogaNode = childViewHolder.LIZJ;
        if (yogaNode != null) {
            yogaNode.setFlexShrink(0.0f);
        }
        View viewLJIL = childViewHolder.LJIL();
        if (viewLJIL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIL, new LinearLayout.LayoutParams(-2, -2));
        }
    }

    @Override // X.AbstractC1870930yg4, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJIILJJIL(C1868540ycD loadConfig, EvilStretchNode node, Card card) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(card, "card");
        super.LJIILJJIL(loadConfig, node, card);
        C1873090yjY c1873090yjY = this.LJIIJ.LIZJ;
        if ((c1873090yjY instanceof InterfaceC1872570yii) && c1873090yjY != null) {
            c1873090yjY.setClipsToBounds(true);
        }
        TempoScroll tempoScroll = this.LJIIJ;
        tempoScroll.LJFF = this;
        if (loadConfig.LIZIZ == Card.RefreshFrom.LOAD) {
            tempoScroll.LJJ = null;
        }
    }
}
