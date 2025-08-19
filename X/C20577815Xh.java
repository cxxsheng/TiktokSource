package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPhotoDraweeView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20577815Xh {
    public static final TransitionPhotoDraweeView LIZ(View view) {
        if (view instanceof TransitionPhotoDraweeView) {
            return (TransitionPhotoDraweeView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                TransitionPhotoDraweeView transitionPhotoDraweeViewLIZ = LIZ(childAt);
                if (transitionPhotoDraweeViewLIZ != null) {
                    return transitionPhotoDraweeViewLIZ;
                }
            }
        }
        return null;
    }
}
