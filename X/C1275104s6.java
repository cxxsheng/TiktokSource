package X;

import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.04s6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1275104s6 {
    @JvmStatic
    public static final void LIZ(final BottomSheetDialog dialog, View rootView) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullExpressionValue(dialog.getContext(), "getContext(...)");
        Window window = dialog.getWindow();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt((UIUtils.getScreenHeight(r2) - UIUtils.getStatusBarHeight(r2)) * 0.85f);
        if (window != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Build.MANUFACTURER);
            sb.append('-');
            sb.append(Build.MODEL);
            String strRelease = StringBuilderCache.release(sb);
            if (!TextUtils.equals("vivo-V1821A", strRelease) && !TextUtils.equals("vivo-V1821T", strRelease)) {
                window.setLayout(-1, iRoundToInt);
            } else {
                window.setLayout(-1, -2);
            }
            Object parent = rootView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
            bottomSheetBehaviorFrom.setPeekHeight(0);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04s7
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i != 4 && i != 5) {
                        return;
                    }
                    dialog.dismiss();
                }
            });
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu).setBackground(new ColorDrawable(0));
        }
    }
}
