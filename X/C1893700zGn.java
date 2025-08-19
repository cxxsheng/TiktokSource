package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.tag.template.constant.TemplateTagImageStyleShape;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.ugc.aweme.LabelImageInfo;
import com.ss.ugc.aweme.LabelImageStyle;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0zGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893700zGn extends SmartImageView implements InterfaceC687070QqU {
    public C1893700zGn() {
        throw null;
    }

    @Override // X.InterfaceC687070QqU
    public final void release(Object obj) {
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1893700zGn(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.tag.tem.el.tem20", "com_ss_android_ugc_aweme_feed_tag_template_element_TemplateTagImage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(Object obj) {
        List<String> urlList;
        int iIntValue;
        Object objCreateFailure;
        if (!(obj instanceof LabelImageInfo)) {
            return;
        }
        LabelImageInfo labelImageInfo = (LabelImageInfo) obj;
        UrlModel urlModel = labelImageInfo.image;
        Object obj2 = null;
        if (urlModel != null) {
            urlList = urlModel.getUrlList();
        } else {
            urlList = null;
        }
        Integer num = (Integer) ((LinkedHashMap) C0UX7.LIZ).get(Integer.valueOf(labelImageInfo.hashCode()));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if ((urlList == null || urlList.isEmpty()) && iIntValue <= 0) {
            C1900080zR5.LIZIZ("image urlModels.isNullOrEmpty");
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
        lightenImageRequestBuilderLoad.into(this);
        LabelImageStyle labelImageStyle = labelImageInfo.style;
        if (labelImageStyle == null) {
            C1900080zR5.LIZIZ("image style is null");
            return;
        }
        int i = labelImageStyle.size;
        if (i <= 0) {
            i = 12;
        }
        float fLIZIZ = C1670080tS7.LIZIZ(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        if (labelImageStyle.shape == TemplateTagImageStyleShape.SHAPE_CIRCLE.getValue()) {
            CircleOptions.Builder builder = new CircleOptions.Builder();
            builder.cornersRadius(TypedValue.applyDimension(1, fLIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) / 2);
            lightenImageRequestBuilderLoad.circle(builder.build());
        }
        String str = labelImageStyle.color;
        if (str != null) {
            try {
                objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.tag.tem.el.tem20", "d", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj2 = objCreateFailure;
            }
            Integer num2 = (Integer) obj2;
            if (num2 != null) {
                setColorFilter(num2.intValue());
            }
        }
        if (iIntValue > 0) {
            setImageDrawable(getContext().getDrawable(iIntValue));
        } else {
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0zGo
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("image display failed: ");
                    sb.append(th2);
                    C1900080zR5.LIZIZ(StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    C1900080zR5.LIZIZ("image display complete");
                }
            });
        }
    }
}
