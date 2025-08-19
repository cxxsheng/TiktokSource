package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0DXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344970DXo extends ECDraweeView implements InterfaceC611180NrN {
    public final C344980DXp a;
    public final Function3<C611000Nr5, Integer, Integer, Unit> b;
    public boolean c;
    public final float d;
    public final float e;

    /* renamed from: getCategory, reason: merged with bridge method [inline-methods] */
    public C344980DXp m11getCategory() {
        return this.a;
    }

    public boolean getLastChosen() {
        return this.c;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // X.InterfaceC611180NrN
    public final void LIZIZ() {
        String firstUrl = m11getCategory().LIZLLL.getFirstUrl();
        if (firstUrl == null) {
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(firstUrl);
        setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        setAspectRatio(this.d);
    }

    @Override // X.InterfaceC611180NrN
    public final void LJ() {
        String firstUrl = m11getCategory().LJ.getFirstUrl();
        if (firstUrl == null) {
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(firstUrl);
        setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        setAspectRatio(this.e);
    }

    public void setLastChosen(boolean z) {
        this.c = z;
    }

    @Override // com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.cat.ImageCategoryView", "com_bytedance_android_window_shop_widget_category_ImageCategoryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C344970DXo(C344980DXp category, Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = category;
        this.b = null;
        this.d = RangesKt___RangesKt.coerceIn(m11getCategory().LIZLLL.getWidth() / m11getCategory().LIZLLL.getHeight(), 0.01f, 100.0f);
        this.e = RangesKt___RangesKt.coerceIn(m11getCategory().LJ.getWidth() / m11getCategory().LJ.getHeight(), 0.01f, 100.0f);
        getHierarchy().setRoundingParams(RoundingParams.fromCornersRadius(DimensUtilKt.getDpFloat(6)));
        getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
        String firstUrl = m11getCategory().LJ.getFirstUrl();
        if (firstUrl != null) {
            Fresco.getImagePipeline().prefetchToBitmapCache(ImageRequest.fromUri(firstUrl), null);
        }
        String firstUrl2 = m11getCategory().LIZLLL.getFirstUrl();
        if (firstUrl2 != null) {
            Fresco.getImagePipeline().prefetchToBitmapCache(ImageRequest.fromUri(firstUrl2), null);
        }
    }
}
