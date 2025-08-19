package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.evil.debug.api.IModulesCollectorService;
import com.bytedance.ies.ugc.aweme.evil.view.ExtKt;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yc0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868410yc0 {
    public static final void LIZ(C1868540ycD c1868540ycD, EvilView rootView, ConcurrentHashMap<String, NodeHolder> concurrentHashMap, Card card) {
        IModulesCollectorService iModulesCollectorServiceLIZ;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (c1868540ycD != null && card != null && concurrentHashMap != null) {
            NodeHolder nodeHolder = concurrentHashMap.get(card.LJ().getRootId());
            if (nodeHolder != null) {
                View viewLJIL = nodeHolder.LJIL();
                if (rootView.getChildCount() != 1 || !Intrinsics.areEqual(viewLJIL, rootView.getChildAt(0))) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(rootView);
                    ExtKt.LIZJ(viewLJIL, rootView);
                }
            }
            rootView.setCard(card);
            rootView.LJIIJ(c1868540ycD.LJIIIZ);
            c1868540ycD.LIZ().LIZ.LIZIZ = rootView;
            C1868610ycK c1868610ycK = c1868540ycD.LJIIJ;
            if (c1868610ycK != null) {
                iModulesCollectorServiceLIZ = c1868610ycK.LIZ();
            } else {
                iModulesCollectorServiceLIZ = null;
            }
            card.LJIIIIZZ = iModulesCollectorServiceLIZ;
        }
    }
}
