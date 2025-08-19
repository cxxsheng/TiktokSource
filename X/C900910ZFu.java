package X;

import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.transition.Slide;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZFu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900910ZFu extends RecyclerView.OnScrollListener {
    public final GuideSearchHeadView a;
    public boolean b;
    public boolean c;

    public C900910ZFu(GuideSearchHeadView guideSearchBar) {
        Intrinsics.checkNotNullParameter(guideSearchBar, "guideSearchBar");
        this.a = guideSearchBar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        C1020100cXl c1020100cXl;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (this.b && i2 != 0) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if ((adapter instanceof C1020100cXl) && (c1020100cXl = (C1020100cXl) adapter) != null) {
                ArrayList arrayList = (ArrayList) c1020100cXl.LLLLIL();
                int size = arrayList.size();
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i4 >= size) {
                        break;
                    }
                    if (arrayList.get(i4) instanceof GuideSearchHeadView) {
                        Intrinsics.checkNotNull(arrayList.get(i4), "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView");
                        break;
                    }
                    i4++;
                }
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                boolean z = true;
                if (layoutManager instanceof LinearLayoutManager) {
                    ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                    StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                    int spanCount = staggeredGridLayoutManager.getSpanCount();
                    staggeredGridLayoutManager.findFirstVisibleItemPositions(new int[spanCount]);
                    if (spanCount == 0) {
                    }
                }
                if (i2 <= 0) {
                    z = false;
                }
                if (!this.c) {
                    Slide slide = new Slide();
                    slide.addListener(new TransitionListenerAdapter() { // from class: X.0ZFv
                        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                        public final void onTransitionEnd(Transition p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            this.a.c = false;
                        }

                        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                        public final void onTransitionStart(Transition transition) {
                            Intrinsics.checkNotNullParameter(transition, "transition");
                            this.a.c = true;
                        }
                    });
                    slide.setSlideEdge(48);
                    slide.setDuration(300L);
                    ViewParent parent = this.a.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    TransitionManager.beginDelayedTransition((ViewGroup) parent, slide);
                    GuideSearchHeadView guideSearchHeadView = this.a;
                    if (z) {
                        i3 = 8;
                    }
                    guideSearchHeadView.setVisibility(i3);
                }
            }
        }
    }

    public static void LLJJIJIL(C900910ZFu c900910ZFu, List list, GuideSearchWordsExtra guideSearchWordsExtra, String originalKeyword, boolean z) {
        Intrinsics.checkNotNullParameter(originalKeyword, "originalKeyword");
        boolean z2 = !CollectionUtils.isEmpty(list);
        c900910ZFu.b = z2;
        if (!z2) {
            c900910ZFu.a.setVisibility(8);
            return;
        }
        GuideSearchHeadView guideSearchHeadView = c900910ZFu.a;
        Intrinsics.checkNotNull(list);
        guideSearchHeadView.LIZLLL(list, guideSearchWordsExtra, null, originalKeyword, UGCMonitor.TYPE_VIDEO, z, false);
    }
}
