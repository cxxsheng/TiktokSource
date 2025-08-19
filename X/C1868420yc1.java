package X;

import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.facebook.yoga.YogaNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yc1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868420yc1 {
    public static final void LIZ(Card card, EvilView rootView) {
        YogaNode yogaNode;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (card != null) {
            Integer num = rootView.getMeasureData().LIZ;
            Integer num2 = rootView.getMeasureData().LIZIZ;
            if (num != null && num2 != null) {
                NodeHolder nodeHolder = rootView.getNodeHolderMap().get(card.LJ().getRootId());
                if (nodeHolder != null) {
                    yogaNode = nodeHolder.LIZJ;
                } else {
                    yogaNode = null;
                }
                card.LJIIJ(num.intValue(), num2.intValue(), yogaNode);
            }
        }
    }
}
