package X;

import android.net.Uri;
import com.bytedance.android.ec.core.imagex.ImageExperiments;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.SlcAsyncImageElementView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337050D3c extends AbstractC337040D3b {
    public static final C337050D3c LIZ = new C337050D3c();

    @Override // X.AbstractC337040D3b
    public final boolean LIZLLL(Uri uri, SlcAsyncImageElementView imageView, C1884660z2D imageFetchCancelTag, Object obj, C1884610z28 callback, Function1 function1) {
        C1884710z2I c1884710z2I;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(imageFetchCancelTag, "imageFetchCancelTag");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ImageExperiments.LIZ.getClass();
        if (((Boolean) ImageExperiments.LJIIIZ.getValue()).booleanValue() && (c1884710z2I = C1884710z2I.LIZ) != null && c1884710z2I.LIZLLL(uri, imageView, imageFetchCancelTag, obj, callback, function1)) {
            return true;
        }
        return false;
    }
}
