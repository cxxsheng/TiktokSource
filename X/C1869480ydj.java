package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.tree.StretchTree;
import com.bytedance.locallife.tempo2.view.ExtKt;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ydj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869480ydj {
    public static final void LIZIZ(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.requestLayout();
        int childCount = view.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = view.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                LIZIZ((ViewGroup) childAt);
            } else {
                childAt.requestLayout();
            }
        }
    }

    public static final void LIZ(C1869320ydT c1869320ydT, TempoView rootView, ConcurrentHashMap<String, NodeHolder> concurrentHashMap, TempoTemplateCard tempoTemplateCard) {
        StretchTree stretchTree;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (c1869320ydT == null || tempoTemplateCard == null || concurrentHashMap == null || (stretchTree = tempoTemplateCard.LJIIIIZZ) == null) {
            return;
        }
        NodeHolder nodeHolder = concurrentHashMap.get(stretchTree.getRootId());
        if (nodeHolder != null) {
            View viewLJIILL = nodeHolder.LJIILL();
            if (rootView.getChildCount() != 1 || !Intrinsics.areEqual(viewLJIILL, rootView.getChildAt(0))) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(rootView);
                ExtKt.LIZLLL(viewLJIILL, rootView);
            }
        }
        if (rootView.a) {
            rootView.setLayoutRequestInteceptor(false);
            rootView.getNeedYogaLayout$tempo2_core_release().set(true);
            LIZIZ(rootView);
        }
        c1869320ydT.LJFF.LJ(System.currentTimeMillis(), "addview_finish_timestamps");
        rootView.setTempoTemplateCard(tempoTemplateCard);
        rootView.LJIIZILJ(c1869320ydT.LJFF);
    }
}
