package X;

import android.net.Uri;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.SlcAsyncImageElementView;
import com.bytedance.android.shopping.store.slicecard.ShopSlcImageLoaderHook$fetchImage$1;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337400D4l implements ISlcImageLoaderHook {
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook
    public final void LIZJ(Object obj) {
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook
    public final ImageRequest LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ConcurrentHashMap<String, ImageRequest> concurrentHashMap = C0DVG.LIZ;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return C0DVG.LIZ.get(string);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook
    public final boolean LIZ(Uri uri, SlcAsyncImageElementView imageView, C1884660z2D imageFetchCancelTag, Object obj, C1884610z28 callback) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(imageFetchCancelTag, "imageFetchCancelTag");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return C337050D3c.LIZ.LIZLLL(uri, imageView, imageFetchCancelTag, obj, callback, new ShopSlcImageLoaderHook$fetchImage$1(this));
    }
}
