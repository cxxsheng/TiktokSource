package X;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;

/* renamed from: X.0LEZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LEZ implements ITransform {
    @Override // com.bytedance.lighten.core.listener.ITransform
    public final String getKey() {
        return "mask_for_moment_pfp_transform";
    }

    @Override // com.bytedance.lighten.core.listener.ITransform
    public final BitmapSupplier transform(Bitmap bitmap, IBitmapFactory iBitmapFactory) {
        BitmapSupplier bitmapSupplierCreateBitmap = null;
        if (iBitmapFactory != null) {
            try {
                bitmapSupplierCreateBitmap = iBitmapFactory.createBitmap(ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().getMosaicBitmapForMomentPfp(bitmap));
                return bitmapSupplierCreateBitmap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.blu2.pf", "tra2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return bitmapSupplierCreateBitmap;
    }
}
