package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.photodraweeview.transition.TransitionPhotoDraweeView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20792616Hx {
    public static final TransitionPhotoDraweeView LIZ(View view) {
        if (view instanceof TransitionPhotoDraweeView) {
            return (TransitionPhotoDraweeView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(i)");
                TransitionPhotoDraweeView transitionPhotoDraweeViewLIZ = LIZ(childAt);
                if (transitionPhotoDraweeViewLIZ instanceof TransitionPhotoDraweeView) {
                    return transitionPhotoDraweeViewLIZ;
                }
            }
        }
        return null;
    }
}
