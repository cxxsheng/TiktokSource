package X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.lynx.component.svg.UISvg;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.image.ImageUrlRedirectUtils;
import com.lynx.tasm.ui.image.helper.ByteDanceFrescoUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0zYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1904790zYg {
    public final WeakReference<UISvg> LIZ;
    public final LynxContext LIZIZ;
    public final HashMap<String, Bitmap> LIZJ = new HashMap<>();
    public IXResourceLoader<XResourceLoadInfo> LIZLLL;

    public final void LIZ() {
        Iterator<Map.Entry<String, Bitmap>> it = this.LIZJ.entrySet().iterator();
        while (it.hasNext()) {
            try {
                it.next().getValue().recycle();
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        this.LIZJ.clear();
    }

    public C1904790zYg(LynxContext lynxContext, UISvg uISvg) {
        this.LIZIZ = lynxContext;
        this.LIZ = new WeakReference<>(uISvg);
    }

    public final void LIZIZ(final String str, final InterfaceC1904810zYi interfaceC1904810zYi) {
        if (this.LIZJ.containsKey(str)) {
            LLog.d("UISVG", "requestBitmapSync got from bitmap cache ");
            interfaceC1904810zYi.onSuccess(this.LIZJ.get(str));
            return;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(ImageUrlRedirectUtils.redirectUrl(this.LIZIZ, str)));
        ByteDanceFrescoUtils.fixAnimationBug(imageRequestBuilderNewBuilderWithSource);
        final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), "lynx_SvgResourceManager");
        dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0zYh
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                interfaceC1904810zYi.onFailed();
                if (dataSource != null) {
                    dataSource.close();
                }
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                UISvg uISvg;
                if (dataSourceFetchDecodedImage.isFinished() && bitmap != null) {
                    LLog.d("UISVG Bitmap", "has come");
                    this.LIZLLL.LIZJ.put(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap));
                    dataSourceFetchDecodedImage.close();
                    WeakReference<UISvg> weakReference = this.LIZLLL.LIZ;
                    if (weakReference != null && (uISvg = weakReference.get()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetch bitmap the image url is :");
                        sb.append(str);
                        sb.append(" ui-svg hashCode:");
                        sb.append(uISvg.hashCode());
                        LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
                        uISvg.invalidateDrawable();
                    }
                }
            }
        }, UiThreadImmediateExecutorService.getInstance());
    }
}
