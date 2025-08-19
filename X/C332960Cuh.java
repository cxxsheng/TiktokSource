package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cuh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332960Cuh {
    public final GalleryContext LIZ;
    public final FrameLayout LIZIZ;
    public final Function1<Integer, Unit> LIZJ;
    public FrameLayout LIZLLL;
    public RecyclerView LJ;

    public final void LIZIZ(boolean z) {
        float height;
        RecyclerView recyclerView;
        final boolean zAreEqual = Intrinsics.areEqual(this.LIZ.LJ.a.getValue(), Boolean.TRUE);
        if (zAreEqual) {
            C331280Crz c331280Crz = this.LIZ.LJFF;
            c331280Crz.getClass();
            C331280Crz.LIZLLL(c331280Crz, "pdp_module_show", null, "more_video_show", "a1.b34986.c503191.d927636", 6);
        }
        FrameLayout frameLayout = this.LIZLLL;
        if (frameLayout != null && frameLayout.isLaidOut() && frameLayout.getHeight() > 0) {
            if (zAreEqual) {
                height = 0.0f;
            } else {
                height = frameLayout.getHeight();
            }
            if (z) {
                if (zAreEqual && (recyclerView = this.LJ) != null) {
                    recyclerView.setVisibility(0);
                }
                frameLayout.animate().translationY(height).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: X.0Cuj
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        RecyclerView recyclerView2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (!zAreEqual && (recyclerView2 = this.LJ) != null) {
                            recyclerView2.setVisibility(4);
                        }
                    }
                }).start();
                return;
            }
            frameLayout.animate().cancel();
            frameLayout.setTranslationY(height);
            if (zAreEqual) {
                RecyclerView recyclerView2 = this.LJ;
                if (recyclerView2 == null) {
                    return;
                }
                recyclerView2.setVisibility(0);
                return;
            }
            RecyclerView recyclerView3 = this.LJ;
            if (recyclerView3 == null) {
                return;
            }
            recyclerView3.setVisibility(4);
        }
    }

    public static void LIZ(RecyclerView recyclerView, int i) {
        View view;
        RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(i);
        if (viewHolderFindViewHolderForLayoutPosition != null && (view = viewHolderFindViewHolderForLayoutPosition.itemView) != null) {
            recyclerView.smoothScrollBy(((int) view.getX()) - ((recyclerView.getWidth() / 2) - (view.getWidth() / 2)), 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C332960Cuh(GalleryContext galleryCtx, FrameLayout galleryContainer, Function1<? super Integer, Unit> trySelectPosition) {
        Intrinsics.checkNotNullParameter(galleryCtx, "galleryCtx");
        Intrinsics.checkNotNullParameter(galleryContainer, "galleryContainer");
        Intrinsics.checkNotNullParameter(trySelectPosition, "trySelectPosition");
        this.LIZ = galleryCtx;
        this.LIZIZ = galleryContainer;
        this.LIZJ = trySelectPosition;
    }
}
