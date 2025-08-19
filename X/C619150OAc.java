package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619150OAc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, final View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (view != null) {
            view.setVisibility(0);
        }
        final float fDip2Px = UIUtils.dip2Px(context, 8.0f);
        Animation animation = new Animation() { // from class: X.0OAb
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                ViewGroup.LayoutParams layoutParams;
                View view2 = view;
                if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                    layoutParams.height = (int) (fDip2Px * f);
                }
                View view3 = view;
                if (view3 != null) {
                    view3.requestLayout();
                }
            }
        };
        animation.setDuration(100L);
        if (view != null) {
            view.startAnimation(animation);
        }
    }
}
