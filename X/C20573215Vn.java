package X;

import android.graphics.drawable.Animatable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.DoubleColorBallStatusView;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Vn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20573215Vn extends C20573915Vu {
    public final View b;
    public final SimpleDraweeView c;
    public final DoubleColorBallStatusView d;
    public final C20573815Vt e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.15Vt] */
    public C20573215Vn(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gs3);
        this.c = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gv6);
        this.d = (DoubleColorBallStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gvj);
        this.e = new ControllerListener<ImageInfo>() { // from class: X.15Vt
            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageFailed(String str, Throwable th) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String str, Object obj) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, ImageInfo imageInfo) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                this.LIZ.d.reset();
            }
        };
    }
}
