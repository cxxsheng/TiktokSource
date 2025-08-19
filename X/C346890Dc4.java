package X;

import android.graphics.drawable.Animatable;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;

/* renamed from: X.0Dc4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346890Dc4 extends BaseControllerListener<ImageInfo> {
    public final /* synthetic */ View LIZ;

    public C346890Dc4(SimpleDraweeView simpleDraweeView) {
        this.LIZ = simpleDraweeView;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        if (((ImageInfo) obj) != null) {
            try {
                int width = (int) ((this.LIZ.getWidth() * r7.getHeight()) / r7.getWidth());
                if (width <= 0) {
                    width = this.LIZ.getWidth();
                }
                ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
                if (layoutParams != null && layoutParams.height != width) {
                    layoutParams.height = width;
                    this.LIZ.requestLayout();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.ToolsKt$getAutoHeightController$1", "onFinalImageSet", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }
}
