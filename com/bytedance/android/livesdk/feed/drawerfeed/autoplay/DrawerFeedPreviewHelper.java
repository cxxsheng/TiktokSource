package com.bytedance.android.livesdk.feed.drawerfeed.autoplay;

import X.C04SE;
import X.C1EN9;
import X.C1EO7;
import X.C1EO8;
import X.C285890B2i;
import Y.AConsumerS128S0100000_41;
import Y.ASListenerS35S0100000_49;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class DrawerFeedPreviewHelper {
    public int[] LIZ;
    public RecyclerView LIZIZ;
    public Disposable LIZJ;
    public final C1EO7 LIZLLL = new Runnable() { // from class: X.1EO7
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZLLL();
        }
    };
    public final C1EN9 LJ = new Runnable() { // from class: X.1EN9
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZJ();
        }
    };

    public final int LIZ() {
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView = this.LIZIZ;
        if (recyclerView == null) {
            return -1;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof GridLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null) {
            return -1;
        }
        int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        if (iFindFirstCompletelyVisibleItemPosition == -1 || iFindLastCompletelyVisibleItemPosition == -1) {
            return -1;
        }
        while (!(recyclerView.findViewHolderForAdapterPosition(iFindFirstCompletelyVisibleItemPosition) instanceof C1EO8) && iFindFirstCompletelyVisibleItemPosition <= iFindLastCompletelyVisibleItemPosition) {
            iFindFirstCompletelyVisibleItemPosition++;
        }
        return iFindFirstCompletelyVisibleItemPosition;
    }

    public final void LIZJ() {
        Object objFindViewHolderForAdapterPosition;
        C1EO8 c1eo8;
        int[] iArr = this.LIZ;
        if (iArr == null) {
            return;
        }
        for (int i : iArr) {
            RecyclerView recyclerView = this.LIZIZ;
            if (recyclerView != null) {
                objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            } else {
                objFindViewHolderForAdapterPosition = null;
            }
            if ((objFindViewHolderForAdapterPosition instanceof C1EO8) && (c1eo8 = (C1EO8) objFindViewHolderForAdapterPosition) != null) {
                c1eo8.reset();
            }
        }
        this.LIZ = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.drawerfeed.autoplay.DrawerFeedPreviewHelper.LIZLLL():void");
    }

    public final void LIZIZ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (!(!C04SE.LIZ().isEmpty())) {
            return;
        }
        this.LIZIZ = recyclerView;
        recyclerView.addOnScrollListener(new ASListenerS35S0100000_49(this, 4));
        this.LIZJ = RxBus.LIZJ().LIZIZ(C285890B2i.class).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS521S0200000_49(this, recyclerView, 15), 7));
    }
}
