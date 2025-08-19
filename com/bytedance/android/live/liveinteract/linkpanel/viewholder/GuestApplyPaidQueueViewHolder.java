package com.bytedance.android.live.liveinteract.linkpanel.viewholder;

import X.C309360Bxj;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.view.PaidQueueTabView;
import com.bytedance.android.live.liveinteract.linkpanel.viewbinder.ApplyTitlePanelType;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GuestApplyPaidQueueViewHolder extends RecyclerView.ViewHolder {
    public final boolean a;
    public final Function1<Integer, Unit> b;
    public final Function1<Integer, Unit> c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [android.view.View] */
    public final void h2(int i, ApplyTitlePanelType panelType, Pair<Integer, Integer> pair) {
        PaidQueueTabView paidQueueTabView;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(pair, "pair");
        View view = this.itemView;
        TextView textView = null;
        if ((view instanceof PaidQueueTabView) && (paidQueueTabView = (PaidQueueTabView) view) != null) {
            paidQueueTabView.setTabOnClickListener(new ALambdaS890S0100000_6(this, 232));
            paidQueueTabView.setPanelType(panelType);
            paidQueueTabView.setDefaultTab(i);
            paidQueueTabView.setQueueSortTypeVisibility(!this.a);
            paidQueueTabView.setApplyUserCount(pair);
            if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) && LinkPanelUtilKt.LIZJ() != 4) {
                paidQueueTabView.setSortOnClickListener(this.c);
                if (i == 2) {
                    ?? r0 = paidQueueTabView.e;
                    if (r0 == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSortContainer");
                    } else {
                        textView = r0;
                    }
                    textView.setVisibility(8);
                    return;
                }
                View view2 = paidQueueTabView.e;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSortContainer");
                    view2 = null;
                }
                view2.setVisibility(0);
                TextView textView2 = paidQueueTabView.f;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSortSwitchText");
                } else {
                    textView = textView2;
                }
                Integer currentSortMode = paidQueueTabView.k;
                Intrinsics.checkNotNullExpressionValue(currentSortMode, "currentSortMode");
                textView.setText(paidQueueTabView.D1(currentSortMode.intValue()));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GuestApplyPaidQueueViewHolder(View view, boolean z, Function1<? super Integer, Unit> function1, Function1<? super Integer, Unit> function12) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = z;
        this.b = function1;
        this.c = function12;
    }
}
