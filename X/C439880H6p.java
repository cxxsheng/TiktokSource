package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.util.List;

/* renamed from: X.0H6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439880H6p {
    public static List LIZ(PackageManager packageManager, Intent intent) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, 0);
        }
        Object[] objArr = {intent, 0};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, 0);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-331848427);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, 0);
    }

    public static Intent LIZIZ(Context context, Intent intent) {
        int size = LIZ(context.getPackageManager(), intent).size();
        if (size <= 0) {
            return null;
        }
        if (size != 1) {
            Intent intent2 = new Intent("com.bytedance.ies.nle.ui_base.CHOOSE");
            intent2.setPackage(context.getPackageName());
            intent2.putExtra("extra_intent", intent);
            intent2.putExtra("extra_title", (CharSequence) null);
            if (LIZ(context.getPackageManager(), intent2).size() > 0) {
                return intent2;
            }
        }
        return intent;
    }
}
