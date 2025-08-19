package X;

import com.bytedance.ies.ugc.aweme.book.book.share.BookSharePackage;
import com.bytedance.ies.ugc.aweme.book.book.share.ShareTemplateView;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349270l6g {
    public static WeakReference<ShareTemplateView> LIZ;

    public static void LIZ(SharePackage sharePackage) {
        ShareTemplateView shareTemplateView;
        BookSharePackage bookSharePackage;
        C1349230l6c c1349230l6c;
        C10EY c10ey;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof BookSharePackage) && (bookSharePackage = (BookSharePackage) sharePackage) != null && (c1349230l6c = bookSharePackage.a) != null && (c10ey = c1349230l6c.LIZIZ) != null) {
            c10ey.LJIIL(476);
        }
        WeakReference<ShareTemplateView> weakReference = LIZ;
        if (weakReference != null && (shareTemplateView = weakReference.get()) != null) {
            EventCenter.unregisterJsEventSubscriber("bookShareTemplateFinish", shareTemplateView);
            EventCenter.unregisterJsEventSubscriber("bookShareTemplateUpdate", shareTemplateView);
            EventCenter.unregisterJsEventSubscriber("bookShareTemplateClose", shareTemplateView);
        }
        WeakReference<ShareTemplateView> weakReference2 = LIZ;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
    }
}
