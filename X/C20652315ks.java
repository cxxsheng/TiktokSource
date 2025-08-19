package X;

import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityQrTemplateView;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20652315ks {
    public static WeakReference<EcomActivityQrTemplateView> LIZ;

    public static void LIZ(SharePackage sharePackage) {
        EcomActivityQrTemplateView ecomActivityQrTemplateView;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        WeakReference<EcomActivityQrTemplateView> weakReference = LIZ;
        if (weakReference != null && (ecomActivityQrTemplateView = weakReference.get()) != null) {
            EventCenter.unregisterJsEventSubscriber("ecomActivityShareQRClose", ecomActivityQrTemplateView);
            EventCenter.unregisterJsEventSubscriber("ecomActivityShareQRImageLoadFail", ecomActivityQrTemplateView);
            EventCenter.unregisterJsEventSubscriber("ecomActivityShareQRImageLoadFinish", ecomActivityQrTemplateView);
            EventCenter.unregisterJsEventSubscriber("ecomActivityShareUpdateQRCode", ecomActivityQrTemplateView);
            EventCenter.unregisterJsEventSubscriber("ecomActivityShareQRImageDownload", ecomActivityQrTemplateView);
        }
        WeakReference<EcomActivityQrTemplateView> weakReference2 = LIZ;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
    }
}
