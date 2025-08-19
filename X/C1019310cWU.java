package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cWU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019310cWU extends AbstractC1019300cWT {
    public final SmartImageView LIZJ;
    public final LottieAnimationView LIZLLL;
    public final ImageView LJ;
    public boolean LJFF;
    public ImageUrlStruct LJI;

    @Override // X.AbstractC1019300cWT
    public final void LIZIZ() {
        this.LJFF = false;
        this.LJ.setVisibility(8);
        this.LJI = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1019310cWU(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZJ = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.lgv);
        this.LIZLLL = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.loading_view);
        this.LJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.lg0);
    }

    @Override // X.AbstractC1019300cWT
    public final void LIZ(final ImageUrlStruct imageUrlStruct) {
        this.LJFF = true;
        this.LJI = imageUrlStruct;
        SmartImageView smartImageView = this.LIZJ;
        if (smartImageView != null) {
            smartImageView.setTag(R.id.z7p, imageUrlStruct);
        }
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (imageUrlStruct != null) {
            this.LJ.setVisibility(8);
            SmartImageView mImageIv = this.LIZJ;
            Intrinsics.checkNotNullExpressionValue(mImageIv, "mImageIv");
            DummyImageDisplayListener dummyImageDisplayListener = new DummyImageDisplayListener() { // from class: X.0cWV
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    C1019310cWU c1019310cWU = this.LIZIZ;
                    if (c1019310cWU.LJFF && Intrinsics.areEqual(c1019310cWU.LIZJ.getTag(R.id.z7p), imageUrlStruct)) {
                        this.LIZIZ.LIZJ.setImageDrawable(null);
                        this.LIZIZ.LJ.setVisibility(0);
                        C780040Uc3.LIZ(imageUrlStruct.uri, false);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    C1019310cWU c1019310cWU = this.LIZIZ;
                    if (c1019310cWU.LJFF && Intrinsics.areEqual(c1019310cWU.LIZJ.getTag(R.id.z7p), imageUrlStruct)) {
                        this.LIZIZ.LJ.setVisibility(8);
                        C780040Uc3.LIZ(imageUrlStruct.uri, true);
                    }
                }
            };
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C1019330cWW.LIZ(imageUrlStruct));
            lightenImageRequestBuilderLoad.with(context);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f085d99);
            lightenImageRequestBuilderLoad.callerId("slides");
            lightenImageRequestBuilderLoad.into(mImageIv);
            lightenImageRequestBuilderLoad.display(dummyImageDisplayListener);
        }
    }
}
