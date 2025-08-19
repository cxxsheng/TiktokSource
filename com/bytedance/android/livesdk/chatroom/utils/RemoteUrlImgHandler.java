package com.bytedance.android.livesdk.chatroom.utils;

import X.C07BF;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoadResultType;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RemoteUrlImgHandler implements C07BF {
    public final IImageModel LIZ;

    @Override // X.C07BF
    public final Observable<Drawable> LIZIZ() {
        Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(this.LIZ);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return observableLJIIJ.compose(new C945080aal()).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(379), 19));
    }

    public RemoteUrlImgHandler(IImageModel iImageModel) {
        this.LIZ = iImageModel;
    }

    @Override // X.C07BF
    public final Disposable LIZ(final SkinLoader$loopLoadImg$2 skinLoader$loopLoadImg$2, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        IImageModel iImageModel = this.LIZ;
        if (iImageModel == null) {
            skinLoader$loopLoadImg$2.LIZIZ(SkinLoadResultType.ERROR, "null");
            return null;
        }
        skinLoader$loopLoadImg$2.LIZIZ(SkinLoadResultType.START, "");
        if (view instanceof HSImageView) {
            ImageLoader.LJIILJJIL((SimpleDraweeView) view, iImageModel, null, -1, -1, null, new ImageLoadListener() { // from class: X.07Bc
                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    ImageLoadListener.CC.$default$onFinalImageSet(this, str, imageInfo, animatable);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onImageInfo(ImageInfo imageInfo, boolean z) {
                    ImageLoadListener.CC.$default$onImageInfo(this, imageInfo, z);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final /* synthetic */ void onStarted(IImageModel iImageModel2) {
                    ImageLoadListener.CC.$default$onStarted(iImageModel2, this);
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onFailed(IImageModel iImageModel2, Exception exc) {
                    C07BH c07bh = skinLoader$loopLoadImg$2;
                    if (c07bh != null) {
                        c07bh.LIZIZ(SkinLoadResultType.ERROR, "remote error");
                    }
                }

                @Override // com.bytedance.android.live.core.utils.ImageLoadListener
                public final void onSuccess(IImageModel iImageModel2, int i, int i2, boolean z) {
                    C07BH c07bh = skinLoader$loopLoadImg$2;
                    if (c07bh != null) {
                        c07bh.LIZIZ(SkinLoadResultType.SUCCESS, "");
                    }
                }
            }, true);
            return null;
        }
        Observable<Bitmap> observableLoadFirstAvailableImageBitmap = LiveImageUtils.loadFirstAvailableImageBitmap(iImageModel, -1, -1, false, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return observableLoadFirstAvailableImageBitmap.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(skinLoader$loopLoadImg$2, view, 70), 344), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(skinLoader$loopLoadImg$2, 542), 344));
    }
}
