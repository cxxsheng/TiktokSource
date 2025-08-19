package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.view.ExtKt;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaNode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0yg4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1870930yg4 extends NodeHolder {
    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public void LJ() {
    }

    public C1869010ycy LJJII(int i, int i2) {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJI() {
        View viewLJIL = LJIL();
        if (viewLJIL != null) {
            viewLJIL.setVisibility(8);
        }
    }

    public final C1870940yg5 LJJI() {
        YogaNode yogaNode;
        float layoutY;
        NodeHolder nodeHolder = this.LJFF;
        if (nodeHolder != null) {
            yogaNode = nodeHolder.LIZJ;
        } else {
            yogaNode = null;
        }
        YogaNode yogaNode2 = this.LIZJ;
        if (yogaNode2 == null) {
            return null;
        }
        float layoutX = 0.0f;
        if (yogaNode != null) {
            layoutY = 0.0f;
            for (YogaNode owner = yogaNode2.getOwner(); (!Intrinsics.areEqual(owner, yogaNode)) && owner != null; owner = owner.getOwner()) {
                layoutX += owner.getLayoutX();
                layoutY += owner.getLayoutY();
            }
        } else {
            layoutX = 0.0f;
            layoutY = 0.0f;
        }
        return new C1870940yg5(yogaNode2.getLayoutWidth(), yogaNode2.getLayoutHeight(), yogaNode2.getLayoutX(), yogaNode2.getLayoutY(), layoutX, layoutY, yogaNode2.getLayoutPadding(YogaEdge.LEFT), yogaNode2.getLayoutPadding(YogaEdge.RIGHT), yogaNode2.getLayoutPadding(YogaEdge.TOP), yogaNode2.getLayoutPadding(YogaEdge.BOTTOM));
    }

    public final void LJJIFFI() {
        C1870940yg5 c1870940yg5LJJI;
        View viewLJIL;
        for (NodeHolder nodeHolder : this.LJI) {
            if ((nodeHolder instanceof AbstractC1870930yg4) && (c1870940yg5LJJI = ((AbstractC1870930yg4) nodeHolder).LJJI()) != null && (viewLJIL = nodeHolder.LJIL()) != null) {
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(c1870940yg5LJJI.LJ + c1870940yg5LJJI.LIZJ);
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(c1870940yg5LJJI.LJFF + c1870940yg5LJJI.LIZLLL);
                viewLJIL.layout(iRoundToInt, iRoundToInt2, MathKt__MathJVMKt.roundToInt(c1870940yg5LJJI.LIZ) + iRoundToInt, MathKt__MathJVMKt.roundToInt(c1870940yg5LJJI.LIZIZ) + iRoundToInt2);
                LJFF().LIZJ.set(Boolean.TRUE);
                viewLJIL.setPadding((int) c1870940yg5LJJI.LJI, (int) c1870940yg5LJJI.LJIIIIZZ, (int) c1870940yg5LJJI.LJII, (int) c1870940yg5LJJI.LJIIIZ);
                LJFF().LIZJ.set(Boolean.FALSE);
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public void LJIIIZ(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        View viewLJIL = LJIL();
        if (viewLJIL instanceof ViewGroup) {
            ExtKt.LIZJ(childViewHolder.LJIL(), (ViewGroup) viewLJIL);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1870930yg4(Context context, AbstractC1868520ycB widget) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
    }

    public final C1869010ycy LJJIII(int i, int i2) {
        C1870940yg5 c1870940yg5LJJI;
        View viewLJIL;
        C1870940yg5 c1870940yg5LJJI2 = LJJI();
        if (c1870940yg5LJJI2 != null) {
            for (NodeHolder nodeHolder : this.LJI) {
                if ((nodeHolder instanceof AbstractC1870930yg4) && (c1870940yg5LJJI = ((AbstractC1870930yg4) nodeHolder).LJJI()) != null && (viewLJIL = nodeHolder.LJIL()) != null) {
                    viewLJIL.measure(View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(c1870940yg5LJJI.LIZ), 1073741824), View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(c1870940yg5LJJI.LIZIZ), 1073741824));
                }
            }
            return new C1869010ycy(MathKt__MathJVMKt.roundToInt(c1870940yg5LJJI2.LIZ), MathKt__MathJVMKt.roundToInt(c1870940yg5LJJI2.LIZIZ));
        }
        return new C1869010ycy(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public void LJIILJJIL(C1868540ycD loadConfig, EvilStretchNode node, Card card) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(card, "card");
        super.LJIILJJIL(loadConfig, node, card);
        View viewLJIL = LJIL();
        if (viewLJIL != 0) {
            viewLJIL.setVisibility(0);
            if (viewLJIL instanceof InterfaceC1872570yii) {
                InterfaceC1872570yii interfaceC1872570yii = (InterfaceC1872570yii) viewLJIL;
                interfaceC1872570yii.setNodeData(node);
                interfaceC1872570yii.setViewHolder(this);
            }
        }
    }
}
