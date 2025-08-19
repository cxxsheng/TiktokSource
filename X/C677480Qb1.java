package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677480Qb1 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(SimpleDraweeView simpleDraweeView, List list) {
        int i;
        Priority priority = Priority.MEDIUM;
        Intrinsics.checkNotNullParameter(priority, "priority");
        if (simpleDraweeView != null && list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) it.next();
                if (!TextUtils.isEmpty(str)) {
                    ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                    imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
                    imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
                    imageDecodeOptionsBuilder.setDecodeAllFrames(false);
                    ImageDecodeOptions imageDecodeOptionsBuild = imageDecodeOptionsBuilder.build();
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                    imageRequestBuilderNewBuilderWithSource.setRequestPriority(priority);
                    imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuild);
                    arrayList.add(imageRequestBuilderNewBuilderWithSource.build());
                }
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                ImageRequest[] imageRequestArr = new ImageRequest[size];
                for (i = 0; i < size; i++) {
                    imageRequestArr[i] = arrayList.get(i);
                }
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                try {
                    GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
                    if (hierarchy != null) {
                        hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.tc.ut.vid258", "biim", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                simpleDraweeView.setController(abstractDraweeControllerBuild);
            }
        }
    }

    public static void LIZ(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        if (i3 > 0 && i4 > 0 && i > 0 && i2 > 0) {
            float f = i3;
            float f2 = i4;
            float f3 = f / f2;
            float f4 = i / i2;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (f4 > 0.0f && !Float.isNaN(f4) && !Float.isInfinite(f4)) {
                    if (f4 < f3) {
                        marginLayoutParams.height = i4;
                        int i5 = (int) (f2 * f4);
                        marginLayoutParams.width = i5;
                        marginLayoutParams.leftMargin = (i3 - i5) / 2;
                    } else {
                        marginLayoutParams.width = i3;
                        int i6 = (int) (f / f4);
                        marginLayoutParams.height = i6;
                        marginLayoutParams.topMargin = (i4 - i6) / 2;
                    }
                } else {
                    marginLayoutParams.width = i3;
                    marginLayoutParams.height = i4;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
    }
}
