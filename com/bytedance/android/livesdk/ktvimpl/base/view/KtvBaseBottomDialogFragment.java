package com.bytedance.android.livesdk.ktvimpl.base.view;

import X.C1295704vQ;
import X.C1621630sBy;
import X.C652210PbM;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public abstract class KtvBaseBottomDialogFragment extends LiveDialogFragment {
    public View bodyView;
    public View rootView;
    public String title;
    public View titleView;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/ktvimpl/base/view/KtvBaseBottomDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "KtvBaseBottomDialogFragment";
    }

    public final View getBodyView() {
        return this.bodyView;
    }

    public final View getTitleView() {
        return this.titleView;
    }

    public KtvBaseBottomDialogFragment() {
        setNoTitleAndCancelOutside(true);
    }

    public final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null) {
            Object systemService = context.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        Object systemService;
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        InputMethodManager inputMethodManager = null;
        if (activityLIZ != null) {
            systemService = activityLIZ.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if (systemService instanceof InputMethodManager) {
            inputMethodManager = (InputMethodManager) systemService;
        }
        if (inputMethodManager != null && inputMethodManager.isActive()) {
            return false;
        }
        dismissAllowingStateLoss();
        return true;
    }

    public final void setTitleTextIfNeed() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setText(this.title);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.white));
        frameLayout.addView(textView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, C652210PbM.LIZ(55.0f)));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        this.titleView = frameLayout;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final void setBodyView(View view) {
        this.bodyView = view;
    }

    public final void setTitleView(View view) {
        this.titleView = view;
    }

    public final void initTitleText(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
    }

    public View initTitleView(LayoutInflater inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return this.titleView;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        hideKeyBoard();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            attributes.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
            window.setAttributes(attributes);
            window.setGravity(80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            window.setAttributes(window.getAttributes());
        }
    }

    public View initBodyView(LayoutInflater inflater, ViewGroup container) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        return this.bodyView;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d65, viewGroup, false);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nx__res_0x7f0a5d47);
        if (!TextUtils.isEmpty(this.title)) {
            setTitleTextIfNeed();
        }
        View viewInitTitleView = initTitleView(inflater);
        View view = null;
        if (viewInitTitleView != null) {
            if (viewInitTitleView.getParent() == null) {
                viewGroup2.addView(viewInitTitleView);
            }
        } else {
            viewInitTitleView = null;
        }
        this.titleView = viewInitTitleView;
        View view2 = new View(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new ViewGroup.LayoutParams(-1, C652210PbM.LIZ(0.5f)));
        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2bffffff"));
        viewGroup2.addView(view2);
        Intrinsics.checkNotNull(viewGroup2);
        View viewInitBodyView = initBodyView(inflater, viewGroup2);
        if (viewInitBodyView != null) {
            if (viewInitBodyView.getParent() == null) {
                viewGroup2.addView(viewInitBodyView);
            }
            view = viewInitBodyView;
        }
        this.bodyView = view;
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
