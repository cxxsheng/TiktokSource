package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Outline;
import android.util.Property;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewOverlay;
import android.widget.ImageView;
import androidx.core.app.SharedElementCallback;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2236408il extends SharedElementCallback {
    public final int LIZIZ;
    public final int LIZJ;
    public final View LJ;
    public final long LIZLLL = 250;
    public final C2236508im LJFF = new Animator.AnimatorListener() { // from class: X.08im
        public DelegateAnimatorListener _d_p;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            ViewOverlay overlay;
            Intrinsics.checkNotNullParameter(animation, "animation");
            View view = this.a.LJ;
            if (view != null && (overlay = view.getOverlay()) != null) {
                overlay.clear();
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v1, types: [X.08im] */
    public C2236408il(View view, int i, int i2) {
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LJ = view;
    }

    @Override // androidx.core.app.SharedElementCallback
    public final void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
        ImageView imageView;
        DraweeView draweeView;
        GenericDraweeHierarchy genericDraweeHierarchy;
        super.onSharedElementEnd(list, list2, list3);
        if (list2 != null) {
            Iterator<View> it = list2.iterator();
            while (true) {
                imageView = null;
                if (!it.hasNext()) {
                    break;
                }
                View next = it.next();
                if (next instanceof ImageView) {
                    imageView = (ImageView) next;
                    break;
                }
            }
            if ((imageView instanceof SmartImageView) && (draweeView = (DraweeView) imageView) != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
                genericDraweeHierarchy.setRoundingParams(RoundingParams.fromCornersRadius(this.LIZIZ));
            }
            if (imageView != null) {
                imageView.setClipToOutline(true);
                final Class cls = Integer.TYPE;
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(imageView, new Property<ImageView, Integer>(cls) { // from class: X.08ik
                    @Override // android.util.Property
                    public final Integer get(ImageView imageView2) {
                        return Integer.valueOf(this.LIZ.LIZIZ);
                    }

                    @Override // android.util.Property
                    public final void set(ImageView imageView2, Integer num) {
                        DraweeView draweeView2;
                        GenericDraweeHierarchy genericDraweeHierarchy2;
                        ImageView target = imageView2;
                        final int iIntValue = num.intValue();
                        Intrinsics.checkNotNullParameter(target, "target");
                        if ((target instanceof SmartImageView) && (draweeView2 = (DraweeView) target) != null && (genericDraweeHierarchy2 = (GenericDraweeHierarchy) draweeView2.getHierarchy()) != null) {
                            genericDraweeHierarchy2.setRoundingParams(RoundingParams.fromCornersRadius(iIntValue));
                        }
                        target.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08L4
                            @Override // android.view.ViewOutlineProvider
                            public final void getOutline(View view, Outline outline) {
                                Intrinsics.checkNotNullParameter(view, "view");
                                Intrinsics.checkNotNullParameter(outline, "outline");
                                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), iIntValue);
                            }
                        });
                    }
                }, this.LIZIZ, this.LIZJ);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfInt, this.LJFF);
                objectAnimatorOfInt.setDuration(this.LIZLLL);
                objectAnimatorOfInt.start();
            }
        }
    }
}
