package X;

import android.content.ContentResolver;
import android.provider.Settings;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* renamed from: X.0HUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446120HUp {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(ContentResolver contentResolver) {
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class)) {
            return Settings.Global.getString(contentResolver, "bytest_automation_info");
        }
        Object[] objArr = {contentResolver, "bytest_automation_info"};
        if (HeliosOptimize.shouldSkip(102027, Settings.Global.class, objArr)) {
            return Settings.Global.getString(contentResolver, "bytest_automation_info");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(1494840362);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String string = Settings.Global.getString(contentResolver, "bytest_automation_info");
        heliosApiHook.postInvoke(102027, "android/provider/Settings$Global", "getString", Settings.Global.class, objArr, string, extraInfo, true);
        return string;
    }
}
