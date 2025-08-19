package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0wCV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775720wCV extends PagerAdapter {
    public final List<AlbumInfoSet$MediaInfo> a = new ArrayList();
    public final List<C1775790wCc> b = new ArrayList();
    public final C1411305Xo c;
    public final C1411305Xo d;
    public final int e;
    public final int f;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.b).size();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.05Xo] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.05Xo] */
    public C1775720wCV() {
        final int iLIZIZ = C1775600wCJ.LIZIZ(138);
        this.c = new RecyclerView.ItemDecoration(iLIZIZ) { // from class: X.05Xo
            public final int a;

            {
                this.a = iLIZIZ;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                RecyclerView.Adapter adapter = parent.getAdapter();
                Intrinsics.checkNotNull(adapter);
                int itemCount = adapter.getItemCount();
                RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                int spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
                int iCeil = (int) Math.ceil((itemCount * 1.0d) / spanCount);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                if (((RecyclerView.LayoutParams) layoutParams).getViewLayoutPosition() / spanCount >= iCeil - 1) {
                    outRect.bottom = this.a;
                }
            }
        };
        final int iLIZIZ2 = C1775600wCJ.LIZIZ(24);
        this.d = new RecyclerView.ItemDecoration(iLIZIZ2) { // from class: X.05Xo
            public final int a;

            {
                this.a = iLIZIZ2;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                RecyclerView.Adapter adapter = parent.getAdapter();
                Intrinsics.checkNotNull(adapter);
                int itemCount = adapter.getItemCount();
                RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                int spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
                int iCeil = (int) Math.ceil((itemCount * 1.0d) / spanCount);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                if (((RecyclerView.LayoutParams) layoutParams).getViewLayoutPosition() / spanCount >= iCeil - 1) {
                    outRect.bottom = this.a;
                }
            }
        };
        this.e = C1775600wCJ.LIZIZ(2);
        this.f = C1775600wCJ.LIZIZ(12);
    }

    public final void LJJ(boolean z) {
        for (C1775790wCc c1775790wCc : this.b) {
            RecyclerView recyclerView = c1775790wCc.b;
            if (recyclerView != null) {
                recyclerView.removeItemDecoration(this.c);
            }
            RecyclerView recyclerView2 = c1775790wCc.b;
            if (recyclerView2 != null) {
                recyclerView2.removeItemDecoration(this.d);
            }
            if (z) {
                RecyclerView recyclerView3 = c1775790wCc.b;
                if (recyclerView3 != null) {
                    recyclerView3.addItemDecoration(this.c);
                }
            } else {
                RecyclerView recyclerView4 = c1775790wCc.b;
                if (recyclerView4 != null) {
                    recyclerView4.addItemDecoration(this.d);
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, final int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        final View viewInflate = View.inflate(container.getContext(), R.layout.__res_0x7f0d4507, null);
        container.addView(viewInflate);
        TimonTransmit.android_view_View_post(viewInflate, new Runnable() { // from class: X.0wCb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SimpleItemAnimator simpleItemAnimator;
                RecyclerView.ItemAnimator itemAnimator;
                RecyclerView.ItemAnimator itemAnimator2;
                RecyclerView.ItemAnimator itemAnimator3;
                C1775720wCV c1775720wCV = this.a;
                View view = viewInflate;
                Intrinsics.checkNotNull(view);
                C1775790wCc c1775790wCc = (C1775790wCc) ((ArrayList) this.a.b).get(i);
                c1775720wCV.getClass();
                RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qna);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ho__res_0x7f0a35a5);
                if (recyclerView != null) {
                    recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(c1775720wCV.e, c1775720wCV.f) { // from class: X.05Xn
                        public final int a;
                        public final int b;

                        {
                            this.a = i;
                            this.b = i;
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                        public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                            Intrinsics.checkNotNullParameter(outRect, "outRect");
                            Intrinsics.checkNotNullParameter(view2, "view");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            Intrinsics.checkNotNullParameter(state, "state");
                            int i2 = this.a;
                            outRect.set(i2, i2, i2, i2);
                            RecyclerView.Adapter adapter = parent.getAdapter();
                            Intrinsics.checkNotNull(adapter);
                            int itemCount = adapter.getItemCount();
                            RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                            int spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
                            int iCeil = (int) Math.ceil((itemCount * 1.0d) / spanCount);
                            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                            int viewLayoutPosition = ((RecyclerView.LayoutParams) layoutParams).getViewLayoutPosition() / spanCount;
                            if (viewLayoutPosition == 0) {
                                outRect.top = this.b;
                            }
                            if (viewLayoutPosition == iCeil - 1) {
                                outRect.bottom = 0;
                            }
                        }
                    });
                    recyclerView.addItemDecoration(c1775720wCV.d);
                    int measuredWidth = recyclerView.getMeasuredWidth();
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                    int spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
                    c1775790wCc.k = (measuredWidth - ((spanCount * 2) * c1775720wCV.e)) / spanCount;
                    c1775790wCc.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    recyclerView.setAdapter(c1775790wCc);
                    c1775790wCc.b = recyclerView;
                    RecyclerView.ItemAnimator itemAnimator4 = recyclerView.getItemAnimator();
                    if (itemAnimator4 != null) {
                        itemAnimator4.setAddDuration(0L);
                    }
                    RecyclerView recyclerView2 = c1775790wCc.b;
                    if (recyclerView2 != null && (itemAnimator3 = recyclerView2.getItemAnimator()) != null) {
                        itemAnimator3.setChangeDuration(0L);
                    }
                    RecyclerView recyclerView3 = c1775790wCc.b;
                    if (recyclerView3 != null && (itemAnimator2 = recyclerView3.getItemAnimator()) != null) {
                        itemAnimator2.setMoveDuration(0L);
                    }
                    RecyclerView recyclerView4 = c1775790wCc.b;
                    if (recyclerView4 != null && (itemAnimator = recyclerView4.getItemAnimator()) != null) {
                        itemAnimator.setRemoveDuration(0L);
                    }
                    RecyclerView recyclerView5 = c1775790wCc.b;
                    RecyclerView.ItemAnimator itemAnimator5 = null;
                    if (recyclerView5 != null) {
                        itemAnimator5 = recyclerView5.getItemAnimator();
                    }
                    if ((itemAnimator5 instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator5) != null) {
                        simpleItemAnimator.setSupportsChangeAnimations(false);
                    }
                    c1775790wCc.LLLLJI();
                }
            }
        });
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if (object instanceof View) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
        }
    }
}
