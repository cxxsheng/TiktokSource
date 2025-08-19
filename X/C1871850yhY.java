package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.view.EvilTextView;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.facebook.yoga.YogaBaselineFunction;
import com.facebook.yoga.YogaNode;
import java.lang.ref.Reference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yhY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1871850yhY extends AbstractC1870930yg4 {
    public final EvilTextView LJIIJ;
    public SpannableStringBuilder LJIIJJI;

    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final View LJIL() {
        return this.LJIIJ;
    }

    @Override // X.AbstractC1870930yg4, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJ() {
        SpannableStringBuilder spannableStringBuilder = this.LJIIJJI;
        if (spannableStringBuilder != null) {
            this.LJIIJ.setText(spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = this.LJIIJJI;
            if (spannableStringBuilder2 != null) {
                spannableStringBuilder2.clear();
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LIZJ(C1868540ycD loadContext) {
        Intrinsics.checkNotNullParameter(loadContext, "loadContext");
        this.LIZIZ = loadContext;
        this.LJIIJ.setFontScale(loadContext.LJIIIIZZ);
    }

    @Override // X.AbstractC1870930yg4, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJIIIZ(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        SpannableStringBuilder spannableStringBuilder = this.LJIIJJI;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
        }
        this.LJIIJJI = spannableStringBuilder;
        Object objLJIJJLI = childViewHolder.LJIJJLI();
        if (objLJIJJLI != null) {
            if (objLJIJJLI instanceof C1871860yhZ) {
                C1871860yhZ c1871860yhZ = (C1871860yhZ) objLJIJJLI;
                if (!StringsKt__StringsKt.isBlank(c1871860yhZ.LIZ)) {
                    int length = spannableStringBuilder.length();
                    int length2 = c1871860yhZ.LIZ.length() + length;
                    spannableStringBuilder.append((CharSequence) c1871860yhZ.LIZ);
                    LJJIIJ(c1871860yhZ.LIZIZ, spannableStringBuilder, length, length2);
                    LJJIIJ(c1871860yhZ.LIZJ, spannableStringBuilder, length, length2);
                    LJJIIJ(c1871860yhZ.LIZLLL, spannableStringBuilder, length, length2);
                    LJJIIJ(c1871860yhZ.LJ, spannableStringBuilder, length, length2);
                    LJJIIJ(c1871860yhZ.LJFF, spannableStringBuilder, length, length2);
                    LJJIIJ(c1871860yhZ.LJI, spannableStringBuilder, length, length2);
                    if (c1871860yhZ.LJII != null) {
                        this.LJIIJ.setHighlightColor(0);
                        LJJIIJ(c1871860yhZ.LJII, spannableStringBuilder, length, length2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!(objLJIJJLI instanceof C1872030yhq)) {
                return;
            }
            int length3 = spannableStringBuilder.length();
            int i = length3 + 1;
            spannableStringBuilder.append((CharSequence) " ");
            C1872030yhq c1872030yhq = (C1872030yhq) objLJIJJLI;
            LJJIIJ(c1872030yhq.LIZ, spannableStringBuilder, length3, i);
            c1872030yhq.LIZ.h = this.LJIIJ;
            LJJIIJ(c1872030yhq.LIZIZ, spannableStringBuilder, length3, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1871850yhY(Context context, AbstractC1868520ycB widget) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIIJ = new EvilTextView(context);
    }

    @Override // X.AbstractC1870930yg4
    public final C1869010ycy LJJII(int i, int i2) {
        this.LJIIJ.measure(i, i2);
        return new C1869010ycy(this.LJIIJ.getMeasuredWidth(), this.LJIIJ.getMeasuredHeight());
    }

    @Override // X.AbstractC1870930yg4, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
    public final void LJIILJJIL(C1868540ycD loadConfig, EvilStretchNode node, Card card) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(card, "card");
        super.LJIILJJIL(loadConfig, node, card);
        YogaNode yogaNode = this.LIZJ;
        if (yogaNode != null) {
            yogaNode.setBaselineFunction(new YogaBaselineFunction() { // from class: X.0yfI
                @Override // com.facebook.yoga.YogaBaselineFunction
                public final float baseline(YogaNode yogaNode2, float f, float f2) {
                    Object data;
                    Object obj;
                    View viewLJIL;
                    Float fValueOf;
                    if (yogaNode2 != null) {
                        data = yogaNode2.getData();
                    } else {
                        data = null;
                    }
                    Reference reference = (Reference) data;
                    if (reference != null) {
                        obj = reference.get();
                    } else {
                        obj = null;
                    }
                    if (!(obj instanceof AbstractC1870930yg4)) {
                        obj = null;
                    }
                    NodeHolder nodeHolder = (NodeHolder) obj;
                    if (nodeHolder != null && (viewLJIL = nodeHolder.LJIL()) != null && (fValueOf = Float.valueOf(viewLJIL.getBaseline())) != null) {
                        return fValueOf.floatValue();
                    }
                    return 0.0f;
                }
            });
        }
    }

    public static void LJJIIJ(Object obj, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (obj != null) {
            spannableStringBuilder.setSpan(obj, i, i2, 33);
        }
    }
}
