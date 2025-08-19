package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0E4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362790E4c {
    @JvmStatic
    public static final boolean LIZ(Context context) {
        DisplayMetrics displayMetrics;
        Resources resources;
        Activity activity;
        WindowManager windowManager;
        if ((context instanceof Activity) && (windowManager = (activity = (Activity) context).getWindowManager()) != null && windowManager.getDefaultDisplay() != null) {
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            if (defaultDisplay.getWidth() >= defaultDisplay.getHeight()) {
                return true;
            }
            return false;
        }
        if (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        if (displayMetrics.widthPixels >= displayMetrics.heightPixels) {
            return true;
        }
        return false;
    }
}
