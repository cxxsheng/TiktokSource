package X;

import X.C097V;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.13tm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20197913tm<T extends C097V> extends C14CV<T> {
    public T b;
    public RecyclerView c;
    public final C20198013tn d = new ViewPager2.OnPageChangeCallback(this) { // from class: X.13tn
        public int a = -1;
        public C20198113to b;
        public final /* synthetic */ AbstractC20197913tm<T> c;

        {
            this.c = this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v4, types: [X.13to, androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener] */
        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageSelected(final int i) {
            T t2;
            RecyclerView recyclerView;
            C20198113to c20198113to = this.b;
            if (c20198113to != null && (recyclerView = this.c.c) != null) {
                recyclerView.removeOnChildAttachStateChangeListener(c20198113to);
            }
            T t3 = this.c.b;
            if (t3 != 0 && t3.getAdapterPosition() == i && this.a == i) {
                return;
            }
            this.a = i;
            T t4 = this.c.b;
            if (t4 != 0 && t4.a) {
                t4.a = false;
                t4.i2();
            }
            RecyclerView recyclerView2 = this.c.c;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (recyclerView2 != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(i);
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof C097V) && (t2 = (T) viewHolderFindViewHolderForAdapterPosition) != 0) {
                if (!t2.a) {
                    t2.a = true;
                    t2.h2();
                }
                this.c.b = t2;
                return;
            }
            final AbstractC20197913tm<T> abstractC20197913tm = this.c;
            ?? r1 = new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.13to
                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public final void onChildViewDetachedFromWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public final void onChildViewAttachedToWindow(View view) {
                    RecyclerView.ViewHolder childViewHolder;
                    RecyclerView recyclerView3;
                    Intrinsics.checkNotNullParameter(view, "view");
                    RecyclerView recyclerView4 = abstractC20197913tm.c;
                    if (recyclerView4 != null && (childViewHolder = recyclerView4.getChildViewHolder(view)) != null && childViewHolder.getAdapterPosition() == i) {
                        RecyclerView recyclerView5 = abstractC20197913tm.c;
                        if (recyclerView5 != null && recyclerView5.isInLayout() && (recyclerView3 = abstractC20197913tm.c) != null) {
                            final C20198013tn c20198013tn = this;
                            final int i2 = i;
                            TimonTransmit.android_view_View_post(recyclerView3, new Runnable() { // from class: X.13tp
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    onPageSelected(i2);
                                }
                            });
                        }
                        RecyclerView recyclerView6 = abstractC20197913tm.c;
                        if (recyclerView6 != null) {
                            recyclerView6.removeOnChildAttachStateChangeListener(this);
                        }
                    }
                }
            };
            RecyclerView recyclerView3 = abstractC20197913tm.c;
            if (recyclerView3 != 0) {
                recyclerView3.addOnChildAttachStateChangeListener(r1);
            }
            this.b = r1;
        }
    };

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        ViewPager2 viewPager2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ViewParent parent = recyclerView.getParent();
        if ((parent instanceof ViewPager2) && (viewPager2 = (ViewPager2) parent) != null) {
            viewPager2.registerOnPageChangeCallback(this.d);
        }
        this.c = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        ViewPager2 viewPager2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ViewParent parent = recyclerView.getParent();
        if ((parent instanceof ViewPager2) && (viewPager2 = (ViewPager2) parent) != null) {
            viewPager2.unregisterOnPageChangeCallback(this.d);
        }
        this.c = null;
    }
}
