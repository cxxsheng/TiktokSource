package com.bytedance.android.live.browser.debug.mock;

import X.C1752906my;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveDialogFragment;

/* loaded from: classes34.dex */
public class BaseDialogFragment extends LiveDialogFragment {
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/browser/debug/mock/BaseDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseDialogFragment";
    }

    public BaseDialogFragment() {
        setNoTitleAndCancelOutside(true);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Dialog dialog = getDialog();
        super.onActivityCreated(bundle);
        if (dialog != null && (window = dialog.getWindow()) != null) {
            int iLIZJ = C1752906my.LIZJ(getContext());
            int iLIZIZ = C1752906my.LIZIZ(getContext());
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(8388629);
            window.setLayout(iLIZJ, iLIZIZ);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (getContext() != null) {
                attributes.horizontalMargin = C1752906my.LIZ(getContext(), 8.0f) / C1752906my.LIZIZ(getContext());
            }
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            attributes2.dimAmount = 0.0f;
            window.setAttributes(attributes2);
        }
    }
}
