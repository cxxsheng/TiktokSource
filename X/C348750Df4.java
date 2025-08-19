package X;

import android.app.Activity;
import com.bytedance.android.ec.core.bullet.rifle.ECRifleOpenUtil;
import com.bytedance.android.ec.core.bullet.routes.BulletRoutes;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.host.api.router.IECHostRouterManager;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Df4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348750Df4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, String orderUrl, String packLogId, String skuLogId) {
        Intrinsics.checkNotNullParameter(orderUrl, "orderUrl");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(packLogId, "packLogId");
        Intrinsics.checkNotNullParameter(skuLogId, "skuLogId");
        if (ECRifleOpenUtil.checkIsRifleUrl(orderUrl)) {
            BulletRoutes bulletRoutes = BulletRoutes.INSTANCE;
            if (bulletRoutes.interceptAsPanelMode(orderUrl)) {
                bulletRoutes.openAsPanelMode(activity, orderUrl);
                return;
            } else {
                ECRifleOpenUtil.openWithActivity(activity, orderUrl, null);
                return;
            }
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(orderUrl, "sslocal://webcast_lynxview", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(orderUrl, "sslocal://webcast_webview", false, 2, null)) {
            if (StringsKt__StringsJVMKt.startsWith$default(orderUrl, "sslocal://buy_now", false, 2, null)) {
                ECRouterService.INSTANCE.openAllSchema(ECMegaUrlDataUtils.INSTANCE.LIZIZ(orderUrl, "", false, false), activity);
                return;
            } else {
                IECHostRouterManager.DefaultImpls.openWebUrl$default(ECRouterService.INSTANCE, orderUrl, activity, null, false, true, 12, null);
                return;
            }
        }
        ECLiveHybridUtil.LIZLLL(activity, orderUrl, null, false, false);
    }
}
