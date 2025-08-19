package com.bytedance.android.annie.dialog;

import X.C1484260ocP;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.livesdk.pannel.SheetBaseDialog;
import com.bytedance.android.livesdk.pannel.view.RadiusLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class NoMarginSheetBaseDialog extends SheetBaseDialog {
    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog
    public void onViewCreated(View view) {
        if (view != null && isPad()) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.bottomMargin = 0;
            }
            if (view instanceof RadiusLayout) {
                ((RadiusLayout) view).setMaxHeight(0);
            }
            layoutParams.width = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        disableTouchOutsizeA11yFocus(true);
        C1484260ocP.LIZLLL("NoMarginSheetBaseDialog", "call disableTouchOutsizeA11yFocus with ture", false);
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog, android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (!z) {
            try {
                Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_DIALOG_PULL_DOWN_GESTURE_BY_FE_HANDLE_CLOSE.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_DIALOG_PULL_DOWN_…_BY_FE_HANDLE_CLOSE.value");
                if (boolLIZ.booleanValue()) {
                    setHideAble(true);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.di.nom1", "secan4", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoMarginSheetBaseDialog(Context context, boolean z, boolean z2, boolean z3) {
        super(context, z, z2, z3);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
