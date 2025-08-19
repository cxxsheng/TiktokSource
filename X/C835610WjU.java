package X;

import android.graphics.drawable.Animatable;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.interfaces.DraweeController;

/* renamed from: X.0WjU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835610WjU {
    public static final boolean LIZ(SmartImageView smartImageView) {
        DraweeController controller;
        Animatable animatable;
        Boolean boolValueOf = null;
        if (smartImageView != null && (controller = smartImageView.getController()) != null && (animatable = controller.getAnimatable()) != null) {
            boolValueOf = Boolean.valueOf(animatable.isRunning());
        }
        return C547560LSt.LIZLLL(boolValueOf, false);
    }
}
