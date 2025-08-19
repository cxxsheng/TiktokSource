package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.webkit.URLUtil;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Wjd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835700Wjd extends AbstractC1002860c5x<SmartImageView> {
    public final String LJJIIZ() {
        Boolean bool = (Boolean) LJ("active");
        if (bool != null && bool.booleanValue()) {
            return (String) LJ("active-src");
        }
        return (String) LJ("src");
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement
    public final View LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new SmartImageView(context);
    }

    @Override // X.AbstractC1002860c5x
    public final void LJJ(View view) {
        SmartImageView view2 = (SmartImageView) view;
        Intrinsics.checkNotNullParameter(view2, "view");
        super.LJJ(view2);
        if (LJ("mode") != null) {
            view2.setActualImageScaleType((ScaleType) LJ("mode"));
        }
        if (StringsKt__StringsJVMKt.startsWith$default(String.valueOf(LJ("placeholder")), "#", false, 2, null)) {
            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(String.valueOf(LJ("placeholder"))));
        }
        String strLJJIIZ = LJJIIZ();
        if (strLJJIIZ != null && strLJJIIZ.length() != 0 && URLUtil.isValidUrl(LJJIIZ())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[image element] start load ");
            sb.append(LJJIIZ());
            StringBuilderCache.release(sb);
            try {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) LJJIIZ());
                lightenImageRequestBuilderLoad.callerId("diamond_dsl");
                lightenImageRequestBuilderLoad.into(view2);
                lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0Wbl
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onRelease(Uri uri) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onRelease() called with: uri = [");
                        sb2.append(uri);
                        sb2.append(']');
                        StringBuilderCache.release(sb2);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onIntermediateImageFailed() called with: uri = [");
                        sb2.append(uri);
                        sb2.append("], throwable = [");
                        sb2.append(th);
                        sb2.append(']');
                        StringBuilderCache.release(sb2);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onIntermediateImageSet() called with: uri = [");
                        sb2.append(uri);
                        sb2.append("], imageInfo = [");
                        sb2.append(imageInfo);
                        sb2.append(']');
                        StringBuilderCache.release(sb2);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view3) {
                        SharkMobHelper.LJ("element_image_load", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sdk_version", "0.0.3")));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onStart() called with: uri = [");
                        sb2.append(uri);
                        sb2.append("], view = [");
                        sb2.append(view3);
                        sb2.append(']');
                        StringBuilderCache.release(sb2);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view3, Throwable th) {
                        String message;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("url: {");
                        sb2.append(this.LIZIZ.LJJIIZ());
                        sb2.append("}, message: {");
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        sb2.append('}');
                        SharkMobHelper.LIZJ("load_image_failed", "", StringBuilderCache.release(sb2), null);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onFailed() called with: uri = [");
                        sb3.append(uri);
                        sb3.append("], view = [");
                        sb3.append(view3);
                        sb3.append("], throwable = [");
                        sb3.append(th);
                        sb3.append(']');
                        StringBuilderCache.release(sb3);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view3, ImageInfo imageInfo, Animatable animatable) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onComplete() called with: uri = [");
                        sb2.append(uri);
                        sb2.append("], view = [");
                        sb2.append(view3);
                        sb2.append("], imageInfo = [");
                        sb2.append(imageInfo);
                        sb2.append("], animatable = [");
                        sb2.append(animatable);
                        sb2.append(']');
                        StringBuilderCache.release(sb2);
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.el.ima71", "app1pro1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("url: {");
                sb2.append(LJJIIZ());
                sb2.append("}, message: {");
                sb2.append(e.getMessage());
                sb2.append('}');
                SharkMobHelper.LIZJ("load_image_failed", "", StringBuilderCache.release(sb2), null);
                if (StringsKt__StringsJVMKt.startsWith$default(String.valueOf(LJ("placeholder")), "#", false, 2, null)) {
                    view2.setBackgroundColor(C822070W6o.LIZ(String.valueOf(LJ("placeholder"))));
                }
            }
        } else {
            CrashlyticsWrapper.log("DiamondDSL", "image src is null or invalid");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("invalid image src ");
            sb3.append(LJJIIZ());
            C835710Wje.LIZ(StringBuilderCache.release(sb3));
        }
        Float fLJJII = LJJII();
        if (fLJJII != null) {
            float fFloatValue = fLJJII.floatValue();
            CircleOptions.Builder builder = new CircleOptions.Builder();
            builder.cornersRadius(fFloatValue);
            String str = (String) LJ("border-color");
            if (str != null) {
                builder.LIZJ = C822070W6o.LIZ(str);
            }
            Float fLJJIII = LJJIII();
            if (fLJJIII != null) {
                builder.LIZIZ = fLJJIII.floatValue();
            }
            view2.setCircleOptions(builder.build());
        }
    }
}
