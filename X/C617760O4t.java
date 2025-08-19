package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O4t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617760O4t {
    public static int LIZ;

    public static void LIZJ(Activity activity) {
        View viewFindViewById;
        Object tag;
        if (activity == null || (tag = (viewFindViewById = activity.findViewById(R.id.content)).getTag(-8)) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewFindViewById.getViewTreeObserver(), (ViewTreeObserver.OnGlobalLayoutListener) tag);
    }

    public static int LIZ(Context context, Window window) throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
        int iAbs = Math.abs(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getBottom() - rect.bottom);
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "appContext.resources");
        int dimensionPixelSize = resources.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android"));
        Resources resources2 = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "appContext.resources");
        if (iAbs <= dimensionPixelSize + resources2.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, "navigation_bar_height", "dimen", "android"))) {
            LIZ = iAbs;
            return 0;
        }
        return iAbs - LIZ;
    }

    public static void LIZIZ(final Context context, final Window window, final InterfaceC524090KaC listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (context != null && window != null) {
            if ((window.getAttributes().flags & 512) != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 512);
            }
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.content);
            final int[] iArr = {LIZ(context, window)};
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0KmC
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() throws Resources.NotFoundException {
                    int iLIZ = C617760O4t.LIZ(context, window);
                    if (iArr[0] != iLIZ) {
                        listener.LIZ(iLIZ);
                        iArr[0] = iLIZ;
                    }
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getViewTreeObserver(), onGlobalLayoutListener);
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setTag(-8, onGlobalLayoutListener);
        }
    }
}
