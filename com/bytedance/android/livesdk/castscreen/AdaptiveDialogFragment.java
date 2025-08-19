package com.bytedance.android.livesdk.castscreen;

import X.C1621630sBy;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes23.dex */
public class AdaptiveDialogFragment extends LiveDialogFragment {
    public boolean mIsNeedShowStatusBar;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/castscreen/AdaptiveDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AdaptiveDialogFragment";
    }

    public final boolean getMIsNeedShowStatusBar() {
        return this.mIsNeedShowStatusBar;
    }

    public AdaptiveDialogFragment() {
        setNoTitleAndCancelOutside(true);
    }

    public final void setMIsNeedShowStatusBar(boolean z) {
        this.mIsNeedShowStatusBar = z;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        boolean z = false;
        if (isVertical() && DigHoleScreenUtil.LIZIZ(getContext(), isVertical(), false)) {
            z = true;
        }
        this.mIsNeedShowStatusBar = z;
        if (isVertical()) {
            if (this.mIsNeedShowStatusBar) {
                i = R.style.__res_0x7f120b97;
            } else {
                i = R.style.__res_0x7f120b95;
            }
            setStyle(1, i);
            return;
        }
        setStyle(1, R.style.__res_0x7f120b96);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            if (isVertical()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            }
            if (isVertical()) {
                window.setGravity(80);
            } else {
                window.setGravity(8388613);
            }
            window.setSoftInputMode(48);
            ViewGroup.LayoutParams layoutParams = null;
            if (this.mIsNeedShowStatusBar) {
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = C1621630sBy.LJJI();
                attributes.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
                window.setAttributes(attributes);
                View view = getView();
                if (view != null) {
                    layoutParams = view.getLayoutParams();
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams2.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
                    View view2 = getView();
                    if (view2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams2);
                        return;
                    }
                    return;
                }
                return;
            }
            window.setLayout(-1, -1);
            View view3 = getView();
            if (view3 != null) {
                layoutParams = view3.getLayoutParams();
            }
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) == null) {
                return;
            }
            marginLayoutParams.height = C1621630sBy.LJIIZILJ(getActivity());
            View view4 = getView();
            if (view4 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
        }
    }
}
