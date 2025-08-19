package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vlc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811450Vlc {
    @JvmStatic
    public static void LIZJ(Window window, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Build.MANUFACTURER);
        sb.append('-');
        sb.append(Build.MODEL);
        String strRelease = StringBuilderCache.release(sb);
        if (!TextUtils.equals("vivo-V1821A", strRelease) && !TextUtils.equals("vivo-V1821T", strRelease)) {
            window.setLayout(-1, i);
        } else {
            window.setLayout(-1, -2);
        }
    }

    @JvmStatic
    public static void LIZ(final BottomSheetDialog dialog, View rootView, boolean z, boolean z2) {
        int screenHeight;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Context context = dialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Window window = dialog.getWindow();
        if (z) {
            if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                DuxWindowAdaptManager.INSTANCE.getClass();
                screenHeight = DuxWindowAdaptManager.LJI(null).LIZLLL;
            } else {
                screenHeight = ScreenUtils.getFullScreenHeight(context);
            }
        } else {
            screenHeight = UIUtils.getScreenHeight(context);
        }
        int statusBarHeight = screenHeight - UIUtils.getStatusBarHeight(context);
        CrashlyticsWrapper.log("SheetDialogSizeFixer", "screenHeight =" + screenHeight + ",dialogHeight=" + statusBarHeight);
        if (window != null) {
            if (z2) {
                LIZJ(window, -1);
            } else {
                if (statusBarHeight == 0) {
                    statusBarHeight = -1;
                }
                LIZJ(window, statusBarHeight);
            }
            Object parent = rootView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
            if (bottomSheetBehaviorFrom != null) {
                Window window2 = dialog.getWindow();
                if (window2 != null && (attributes = window2.getAttributes()) != null) {
                    bottomSheetBehaviorFrom.setPeekHeight(attributes.height);
                    bottomSheetBehaviorFrom.setState(3);
                    bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04rv
                        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                        public final void onSlide(View bottomSheet, float f) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        }

                        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                        public final void onStateChanged(View bottomSheet, int i) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            if (i == 5) {
                                dialog.cancel();
                                bottomSheetBehaviorFrom.setState(4);
                            }
                        }
                    });
                }
            } else {
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04rv
                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onSlide(View bottomSheet, float f) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    }

                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onStateChanged(View bottomSheet, int i) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        if (i == 5) {
                            dialog.cancel();
                            bottomSheetBehaviorFrom.setState(4);
                        }
                    }
                });
            }
            window.setGravity(80);
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            attributes2.gravity = 80;
            window.setAttributes(attributes2);
            try {
                View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
                if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null || (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundDrawable(new ColorDrawable(0));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha10.ui.ut.she9", "fix", "java/lang/Exception", ProfileManager.VERSION);
            }
            dialog.setCanceledOnTouchOutside(true);
        }
    }
}
