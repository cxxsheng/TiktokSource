package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;

/* renamed from: X.05HZ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05HZ {
    public static void LIZIZ(SimpleDraweeView simpleDraweeView, String str) {
        if (simpleDraweeView != null && !TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uri);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    public static void LIZ(HSImageView hSImageView, String str, Boolean bool) {
        if (hSImageView != null && !TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uri);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(bool.booleanValue());
            hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }
}
