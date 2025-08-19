package X;

import android.app.Activity;
import android.app.Application;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12dj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19843612dj {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ() {
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "navigation_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
            return resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public static boolean LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        return LIZJ(window);
    }

    public static boolean LIZJ(Window window) throws Resources.NotFoundException {
        String resourceEntryName;
        Application application;
        Intrinsics.checkNotNullParameter(window, "window");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            int id = childAt.getId();
            if (id != -1) {
                try {
                    application = C440190H7u.LIZ;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.ui.nav10", "gres4nabid", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (application != null) {
                    resourceEntryName = application.getResources().getResourceEntryName(id);
                    Intrinsics.checkNotNull(resourceEntryName);
                } else {
                    resourceEntryName = "";
                }
                if (Intrinsics.areEqual("navigationBarBackground", resourceEntryName) && childAt.getVisibility() == 0) {
                    if ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewGroup) & 2) != 0) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
