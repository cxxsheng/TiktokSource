package X;

import android.graphics.drawable.Animatable;
import com.bytedance.android.live.core.widget.HSImageView;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917580ZsP {
    public static final void LIZ(HSImageView hSImageView) {
        Animatable animatable;
        AnimatedDrawable2 animatedDrawable2;
        Intrinsics.checkNotNullParameter(hSImageView, "<this>");
        if (hSImageView.getController() != null) {
            DraweeController controller = hSImageView.getController();
            if (controller != null) {
                animatable = controller.getAnimatable();
            } else {
                animatable = null;
            }
            if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                animatedDrawable2.setAnimationListener(null);
                animatedDrawable2.stop();
            }
        }
        hSImageView.setController(null);
    }
}
