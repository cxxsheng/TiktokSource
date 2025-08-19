package X;

import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;

/* renamed from: X.0797, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0797 extends BaseControllerListener<Object> {
    public final /* synthetic */ C1862007Ax LIZ;

    public AnonymousClass0797(C1862007Ax c1862007Ax) {
        this.LIZ = c1862007Ax;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        if (animatable instanceof AnimatedDrawable2) {
            ((AnimatedDrawable2) animatable).setAnimationListener(new AnonymousClass0796(this, animatable));
        }
    }
}
