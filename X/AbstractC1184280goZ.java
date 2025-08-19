package X;

import Y.ASListenerS2S0110000_26;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0goZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1184280goZ<T extends RecyclerView.ViewHolder> extends C0YJO implements InterfaceC872890Y6a, InterfaceC1184310goc {
    public int w;
    public boolean x;
    public final Lazy y;
    public final ASListenerS2S0110000_26 z;

    public final View J2() {
        if (this.y.getValue() == null) {
            return null;
        }
        return ((RecyclerView.ViewHolder) this.y.getValue()).itemView;
    }

    @Override // X.InterfaceC1184310goc
    public final void o0(final RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(this) { // from class: X.0goa
            public final /* synthetic */ AbstractC1184280goZ<T> a;

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                ViewGroup viewGroup;
                ViewGroup viewGroup2;
                Intrinsics.checkNotNullParameter(v, "v");
                RecyclerView recyclerView2 = recyclerView;
                recyclerView2.removeOnScrollListener(this.a.z);
                ViewGroup viewGroupLIZJ = C1192810h2K.LIZJ(recyclerView2);
                if (viewGroupLIZJ != null) {
                    viewGroupLIZJ.setTranslationY(0.0f);
                }
                C1184320god c1184320god = (C1184320god) this.a;
                View view = c1184320god.itemView;
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = -2;
                    } else {
                        layoutParams = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    View viewJ2 = c1184320god.J2();
                    if (viewJ2 != null) {
                        ViewParent parent = viewJ2.getParent();
                        if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewJ2);
                        }
                        viewGroup.addView(viewJ2);
                    }
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = c1184320god.G;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.bottomMargin = 0;
                    ConstraintLayout constraintLayout = c1184320god.F;
                    if (constraintLayout != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, marginLayoutParams);
                    }
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                ViewGroup viewGroup;
                ViewGroup viewGroup2;
                ViewGroup viewGroup3;
                Intrinsics.checkNotNullParameter(v, "v");
                C0YJO c0yjo = this.a;
                View view = c0yjo.itemView;
                if (view instanceof ViewGroup) {
                    viewGroup = (ViewGroup) view;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    C1184320god c1184320god = (C1184320god) c0yjo;
                    c1184320god.getClass();
                    View view2 = c1184320god.itemView;
                    if ((view2 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) view2) != null) {
                        int height = viewGroup3.getHeight();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
                        viewGroup3.addView(new View(c1184320god.getContext()), new ViewGroup.LayoutParams(-1, height));
                    }
                    View viewJ2 = c1184320god.J2();
                    if (viewJ2 != null) {
                        ViewParent parent = viewJ2.getParent();
                        if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewJ2);
                        }
                        viewGroup.addView(viewJ2);
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = c1184320god.G;
                    if (marginLayoutParams != null) {
                        float f = 11;
                        marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        ConstraintLayout constraintLayout = c1184320god.F;
                        if (constraintLayout != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, marginLayoutParams);
                        }
                    }
                }
                AbstractC1184280goZ<T> abstractC1184280goZ = this.a;
                abstractC1184280goZ.z.z1 = true;
                abstractC1184280goZ.K2(recyclerView);
                recyclerView.addOnScrollListener(this.a.z);
            }

            {
                this.a = this;
            }
        });
    }

    public AbstractC1184280goZ(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        Intrinsics.checkNotNullParameter(context, "context");
        super(frameLayout, null, 254);
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, (AbstractC1184280goZ<RecyclerView.ViewHolder>) 84));
        this.z = new ASListenerS2S0110000_26(this, (AbstractC1184280goZ<RecyclerView.ViewHolder>) 0);
    }

    public final boolean K2(RecyclerView recyclerView) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        ViewGroup viewGroupLIZJ;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        View viewJ2 = J2();
        if (viewJ2 == null) {
            return false;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof StaggeredGridLayoutManager) || (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) == null || (viewGroupLIZJ = C1192810h2K.LIZJ(recyclerView)) == null || (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(staggeredGridLayoutManager.findFirstVisibleItemPositions(null)[0])) == null || !Intrinsics.areEqual(viewHolderFindViewHolderForAdapterPosition.getClass(), getClass())) {
            return false;
        }
        int top = viewHolderFindViewHolderForAdapterPosition.itemView.getTop() - recyclerView.getPaddingTop();
        if (viewHolderFindViewHolderForAdapterPosition.itemView.getTop() >= (-viewJ2.getHeight())) {
            this.w = top;
            viewGroupLIZJ.setTranslationY(top);
            return true;
        }
        return true;
    }
}
