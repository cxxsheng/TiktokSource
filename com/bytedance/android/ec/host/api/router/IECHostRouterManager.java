package com.bytedance.android.ec.host.api.router;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes7.dex */
public interface IECHostRouterManager {
    @Deprecated(message = "only for dy")
    void onFinish(Activity activity);

    @Deprecated(message = "use openWebUrl")
    boolean openAdWebUrl(Context context, String str, String str2, boolean z, Map<String, String> map, boolean z2);

    void openAllSchema(String str, Activity activity);

    void openDouyinSchema(Context context, String str);

    void openMainPage(Activity activity);

    void openSchema(Context context, String str);

    void openSchemaWithAnimation(Context context, String str, Bundle bundle);

    void openSchemaWithListener(Context context, String str, IDialogListener iDialogListener);

    void openSchemeWithAnimation(Context context, String str, int i, int i2);

    void openWebUrl(String str, Activity activity, String str2, boolean z, boolean z2);

    public static final class DefaultImpls {
        @Deprecated(message = "only for dy")
        public static void onFinish(IECHostRouterManager iECHostRouterManager, Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        public static void openAllSchema(IECHostRouterManager iECHostRouterManager, String str, Activity fromAct) {
            Intrinsics.checkNotNullParameter(fromAct, "fromAct");
            if (str == null) {
                return;
            }
            if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
                openWebUrl$default(iECHostRouterManager, str, fromAct, null, false, false, 28, null);
            } else {
                iECHostRouterManager.openSchema(fromAct, str);
            }
        }

        @Deprecated(message = "use openWebUrl")
        public static boolean openAdWebUrl(IECHostRouterManager iECHostRouterManager, Context context, String str, String str2, boolean z, Map<String, String> map, boolean z2) {
            if (context instanceof Activity) {
                iECHostRouterManager.openWebUrl(str, (Activity) context, str2, z, true);
                return true;
            }
            return true;
        }

        public static /* synthetic */ void openWebUrl$default(IECHostRouterManager iECHostRouterManager, String str, Activity activity, String str2, boolean z, boolean z2, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    str2 = "";
                }
                if ((i & 8) != 0) {
                    z = false;
                }
                if ((i & 16) != 0) {
                    z2 = true;
                }
                iECHostRouterManager.openWebUrl(str, activity, str2, z, z2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openWebUrl");
        }
    }
}
