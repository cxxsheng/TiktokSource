package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L74, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L74 implements ITransform {
    @Override // com.bytedance.lighten.core.listener.ITransform
    public final String getKey() {
        return "center_crop_transform";
    }

    @Override // com.bytedance.lighten.core.listener.ITransform
    public final BitmapSupplier transform(Bitmap srcBitmap, IBitmapFactory factory) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(factory, "factory");
        int width = srcBitmap.getWidth();
        int height = srcBitmap.getHeight();
        if (width >= height) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(srcBitmap, (width / 2) - (height / 2), 0, height, height);
        } else {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(srcBitmap, 0, (height / 2) - (width / 2), width, width);
        }
        Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        BitmapSupplier bitmapSupplierCreateBitmap = factory.createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Intrinsics.checkNotNullExpressionValue(bitmapSupplierCreateBitmap, "createBitmap(...)");
        return bitmapSupplierCreateBitmap;
    }
}
