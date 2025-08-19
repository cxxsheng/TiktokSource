package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Q5Y, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q5Y {
    public static final Interpolator LIZ;
    public static final Interpolator LIZIZ;

    static {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.48f, 0.01f, 0.52f, 0.99f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        LIZ = interpolatorCreate;
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(1.0f, 0.0f, 0.34f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(...)");
        LIZIZ = interpolatorCreate2;
    }

    public static final void LIZLLL(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        ALogger.i("RequestSongMicSeatView", log);
    }

    public static final int LIZIZ(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        ConcurrentHashMap<String, C0CIO> concurrentHashMapBl1;
        C0CIO c0cio;
        IBaseUser user;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        String idString = null;
        if (interactiveSongContextLIZIZ != null) {
            concurrentHashMapBl1 = interactiveSongContextLIZIZ.bl1();
        } else {
            concurrentHashMapBl1 = null;
        }
        if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
            idString = user.getIdString();
        }
        if (idString == null || StringsKt__StringsKt.isBlank(idString) || concurrentHashMapBl1 == null || (c0cio = concurrentHashMapBl1.get(idString)) == null) {
            return 0;
        }
        return c0cio.LIZIZ;
    }

    public static final float LIZ(TextView textView, String str) {
        if (textView == null) {
            return 0.0f;
        }
        int iLIZJ = C1621630sBy.LIZJ(22.0f);
        TextPaint paint = textView.getPaint();
        if (str == null) {
            str = textView.getText().toString();
        }
        return iLIZJ + paint.measureText(str);
    }

    public static final void LIZJ(HSImageView hSImageView, String url, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(hSImageView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        if (TextUtils.isEmpty(url)) {
            return;
        }
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uri);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Q5Z
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                super.onFinalImageSet(str, obj, animatable);
                if (animatable instanceof AnimatedDrawable2) {
                    C668790Q5a.LIZ((AnimatedDrawable2) animatable, new ALambdaS846S0100000_15(function0, (Function0<Unit>) BalanceExecutionNormalLow.ID));
                }
            }
        });
        hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }
}
