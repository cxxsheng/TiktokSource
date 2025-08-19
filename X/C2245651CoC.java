package X;

import Y.AContinuationS322S0200000_46;
import bolts.Task;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidget;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidgetNB;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushOptExp;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245651CoC {
    public static void LIZ(BannerInfo bannerInfo, final boolean z, final IInnerPushHandler handler, Function1 function1) {
        BaseBannerView imPushNotificationWidget;
        Intrinsics.checkNotNullParameter(bannerInfo, "bannerInfo");
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (InnerPushOptExp.INSTANCE.optImPushThread()) {
            Task.call(new Callable() { // from class: X.1Cnc
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    boolean z2 = z;
                    IInnerPushHandler iInnerPushHandler = handler;
                    if (z2) {
                        return new ImPushNotificationWidgetNB(iInnerPushHandler);
                    }
                    return new ImPushNotificationWidget();
                }
            }, Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS322S0200000_46(bannerInfo, function1, 2), Task.BACKGROUND_EXECUTOR);
            return;
        }
        if (z) {
            imPushNotificationWidget = new ImPushNotificationWidgetNB(handler);
        } else {
            imPushNotificationWidget = new ImPushNotificationWidget();
        }
        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(imPushNotificationWidget, bannerInfo, "im_banner_id");
        bannerWindowConfig.setShowDuration(5000);
        function1.invoke(bannerWindowConfig);
    }
}
