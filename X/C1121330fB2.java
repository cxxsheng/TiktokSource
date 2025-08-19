package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0fB2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121330fB2 {
    public static String LIZ() {
        String innerPushEnterFrom;
        String localClassName;
        String localClassName2;
        IIMMainProxy imMainProxy = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImMainProxy();
        if (imMainProxy == null || (innerPushEnterFrom = imMainProxy.getInnerPushEnterFrom()) == null) {
            innerPushEnterFrom = "others";
        }
        if (Intrinsics.areEqual(innerPushEnterFrom, "others")) {
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            Activity currentActivity = appMonitor.getCurrentActivity();
            if (currentActivity == null || (localClassName2 = currentActivity.getLocalClassName()) == null || !StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "live.LivePlayActivity", false, 2, (Object) null)) {
                Activity currentActivity2 = appMonitor.getCurrentActivity();
                if (currentActivity2 != null && (localClassName = currentActivity2.getLocalClassName()) != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "live.LivePlayActivityV2", false, 2, (Object) null)) {
                    return "live";
                }
            } else {
                return "live";
            }
        }
        return innerPushEnterFrom;
    }
}
