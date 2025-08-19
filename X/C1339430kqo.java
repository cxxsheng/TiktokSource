package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ComponentUrlStruct;
import com.ss.ugc.aweme.HeadIconStruct;
import com.ss.ugc.aweme.SicilyCarouselBarInfoStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339430kqo extends AbstractC1339370kqi {
    public static final /* synthetic */ int LJI = 0;
    public final SmartImageView LJFF;

    @Override // X.AbstractC1339370kqi
    public final View LIZIZ() {
        Aweme aweme;
        SicilyCarouselBarInfoStruct sicilyCarouselBarInfoStruct;
        HeadIconStruct headIconStruct;
        ComponentUrlStruct componentUrlStruct;
        List<String> list;
        C1339240kqV c1339240kqV = this.LIZJ;
        if (c1339240kqV != null && (aweme = c1339240kqV.LIZ) != null && (sicilyCarouselBarInfoStruct = aweme.sicilyCarouselBarInfo) != null && (headIconStruct = sicilyCarouselBarInfoStruct.icon) != null && (componentUrlStruct = headIconStruct.iconUrl) != null && (list = componentUrlStruct.urlList) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.into(this.LJFF);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0kqn
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    this.LIZIZ.LJFF.setActualImageResource(R.drawable.__res_0x7f0830f9);
                }
            });
        }
        SmartImageView smartImageView = this.LJFF;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, this.LIZLLL);
        return smartImageView;
    }

    public C1339430kqo(SmartImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        this.LJFF = imageView;
    }
}
