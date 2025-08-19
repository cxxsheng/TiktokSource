package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.ab.MLChannelCoverCommonOpt;
import com.ss.android.ugc.aweme.ml.video.ab.MediumChanUseBgColorExp;
import com.ss.android.ugc.aweme.ml.video.ab.RVDoubleListUseBgColorExp;
import com.ss.android.ugc.aweme.ml.video.ab.RVSingleListUseBgColorExp;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.ugc.aweme.FallCardCoverBgColor;
import com.ss.ugc.aweme.RelatedVideoExtraStruct;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B6G, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1B6G extends DummyImageDisplayListener {
    public final View LIZIZ;
    public final Aweme LIZJ;
    public final String LIZLLL;

    @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
    public void onStart(Uri uri, View view) {
        Aweme aweme;
        RelatedVideoExtraStruct relatedVideoExtraStruct;
        FallCardCoverBgColor fallCardCoverBgColor;
        String str;
        Aweme aweme2;
        RelatedVideoExtraStruct relatedVideoExtraStruct2;
        FallCardCoverBgColor fallCardCoverBgColor2;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        View view2;
        Bitmap.Config config;
        super.onStart(uri, view);
        if (Intrinsics.areEqual(this.LIZLLL, "medium_page_use_color_scene_channel") && !((Boolean) MediumChanUseBgColorExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        if (Intrinsics.areEqual(this.LIZLLL, "medium_page_use_color_scene_single") && !((Boolean) RVSingleListUseBgColorExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        if (Intrinsics.areEqual(this.LIZLLL, "medium_page_use_color_scene_double") && !((Boolean) RVDoubleListUseBgColorExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        Lazy lazy = MLChannelCoverCommonOpt.LIZIZ;
        if (((C18FG) lazy.getValue()).LIZIZ() && Intrinsics.areEqual(this.LIZLLL, "medium_page_use_color_scene_channel")) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            if (((C18FG) lazy.getValue()).LIZ()) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.RGB_565;
            }
            imageDecodeOptionsBuilder.setBitmapConfig(config);
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
            if (Fresco.getImagePipeline().isInBitmapMemoryCache(imageRequestBuilderNewBuilderWithSource.build())) {
                return;
            }
        }
        if (this.LIZIZ == null) {
            return;
        }
        if (Intrinsics.areEqual(this.LIZLLL, "medium_page_use_color_scene_channel")) {
            str = TiktokSkinHelper.isNightMode() ? "" : "";
        } else if (!Intrinsics.areEqual(this.LIZLLL, "medium_page_use_color_scene_single") && !Intrinsics.areEqual(this.LIZLLL, "medium_page_use_color_scene_double")) {
            str = "#FFFFFF";
        } else if (!TiktokSkinHelper.isNightMode() ? (aweme = this.LIZJ) == null || (relatedVideoExtraStruct = aweme.relatedVideoExtra) == null || (fallCardCoverBgColor = relatedVideoExtraStruct.coverBgColor) == null || (str = fallCardCoverBgColor.forWhite) == null : (aweme2 = this.LIZJ) == null || (relatedVideoExtraStruct2 = aweme2.relatedVideoExtra) == null || (fallCardCoverBgColor2 = relatedVideoExtraStruct2.coverBgColor) == null || (str = fallCardCoverBgColor2.forDark) == null) {
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.ui.mlc4", "ost", "java/lang/Exception", ProfileManager.VERSION);
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        }
        Object parent = this.LIZIZ.getParent();
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            view2.setBackground(new ColorDrawable(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
        }
    }

    public C1B6G(View view, Aweme aweme, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZIZ = view;
        this.LIZJ = aweme;
        this.LIZLLL = scene;
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        View view2;
        if (((Boolean) MediumChanUseBgColorExp.LIZ.getValue()).booleanValue() && (view2 = this.LIZIZ) != null) {
            ViewExtensionsKt.LJIIIIZZ(view2);
        }
    }
}
