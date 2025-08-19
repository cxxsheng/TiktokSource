package X;

import android.net.Uri;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.SlcAsyncImageElementView;
import com.facebook.imagepipeline.request.ImageRequest;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC337040D3b implements ISlcImageLoaderHook {
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook
    public final ImageRequest LIZIZ(Uri uri) {
        return null;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook
    public final void LIZJ(Object obj) {
    }

    public abstract boolean LIZLLL(Uri uri, SlcAsyncImageElementView slcAsyncImageElementView, C1884660z2D c1884660z2D, Object obj, C1884610z28 c1884610z28, Function1 function1);

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook
    public final boolean LIZ(Uri uri, SlcAsyncImageElementView imageView, C1884660z2D imageFetchCancelTag, Object obj, C1884610z28 callback) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(imageFetchCancelTag, "imageFetchCancelTag");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LIZLLL(uri, imageView, imageFetchCancelTag, obj, callback, null);
    }
}
