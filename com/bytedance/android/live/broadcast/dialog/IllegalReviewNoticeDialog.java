package com.bytedance.android.live.broadcast.dialog;

import X.C0XNL;
import X.C13472058x;
import X.C1461640o1v;
import X.C2359291HGy;
import X.C2551909sY;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class IllegalReviewNoticeDialog extends IllegalReviewDialog {
    public TextView mConductButtonTV;
    public TextView mContentTV;
    public List<? extends C2551909sY> mCurrentRules;
    public View mExitView;
    public C1461640o1v mIllegalPresenter;
    public View mLoadingIV;
    public ProgressBar mLoadingProgress;
    public TextView mTitleTV;
    public TextView mWaitQueueTV;
    public TextView mWaitQueueTipTV;
    public TextView mWaitTimeTV;
    public TextView mWaitTimeTipTV;

    @Override // com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_broadcast_dialog_IllegalReviewNoticeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog
    public void updateCenterReviewStatus(boolean z, CharSequence charSequence) {
    }

    @Override // com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog
    public void updateContentLayoutView(boolean z) {
    }

    @Override // com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog
    public void updateLoadingStatusView(boolean z) {
    }

    public final IllegalReviewNoticeDialog setIllegalPresenter(C1461640o1v illegalPresenter) {
        Intrinsics.checkNotNullParameter(illegalPresenter, "illegalPresenter");
        this.mIllegalPresenter = illegalPresenter;
        return this;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog
    public void updateBottomImageInfo(List<? extends C2551909sY> rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        this.mCurrentRules = rules;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog
    public void configDialog(Dialog dialog) {
        if (dialog != null) {
            dialog.requestWindowFeature(1);
            dialog.setCanceledOnTouchOutside(false);
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog
    public void configWindow(Window window) {
        if (window != null) {
            window.setGravity(17);
            window.setLayout(-2, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog
    public void updateReviewTitle(CharSequence msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        TextView textView = this.mTitleTV;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitleTV");
            textView = null;
        }
        textView.setText(msg);
    }

    @Override // com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog
    public void updateReviewTitleTip(CharSequence msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        TextView textView = this.mContentTV;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentTV");
            textView = null;
        }
        textView.setText(msg);
    }

    private final void showLoadingView(boolean z) {
        ProgressBar progressBar = null;
        if (z) {
            View view = this.mLoadingIV;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadingIV");
                view = null;
            }
            UIUtils.setViewVisibility(view, 0);
            ProgressBar progressBar2 = this.mLoadingProgress;
            if (progressBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadingProgress");
            } else {
                progressBar = progressBar2;
            }
            UIUtils.setViewVisibility(progressBar, 8);
            return;
        }
        View view2 = this.mLoadingIV;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingIV");
            view2 = null;
        }
        UIUtils.setViewVisibility(view2, 8);
        ProgressBar progressBar3 = this.mLoadingProgress;
        if (progressBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingProgress");
        } else {
            progressBar = progressBar3;
        }
        UIUtils.setViewVisibility(progressBar, 8);
    }

    public void com_bytedance_android_live_broadcast_dialog_IllegalReviewNoticeDialog__onClick$___twin___(View v) {
        Dialog dialog;
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id.v7l) {
            if (this.mCurrentRules != null && (!r0.isEmpty())) {
                List<? extends C2551909sY> list = this.mCurrentRules;
                Intrinsics.checkNotNull(list);
                openLiveConvention(list.get(0));
                return;
            }
            return;
        }
        if (id != R.id.v7j) {
            return;
        }
        C1461640o1v c1461640o1v = this.mIllegalPresenter;
        if (c1461640o1v != null && (dialog = c1461640o1v.l) != null && !dialog.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(c1461640o1v.l);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_feedback_shield_alert_click_leave");
    }

    private final void initViews(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v7u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mLoadingProgress = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v7t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mLoadingIV = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v7z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mTitleTV = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v7h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mContentTV = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v71);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.mWaitQueueTV = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v73);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.mWaitTimeTV = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v70);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.mWaitQueueTipTV = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v72);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.mWaitTimeTipTV = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v7l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.mConductButtonTV = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v7j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.mExitView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        TextView textView = this.mConductButtonTV;
        View view2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConductButtonTV");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        View view3 = this.mExitView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExitView");
        } else {
            view2 = view3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, this);
        showLoadingView(true);
    }

    private final void openLiveConvention(C2551909sY c2551909sY) {
        if (c2551909sY != null && !TextUtils.isEmpty(c2551909sY.LIZ) && getContext() != null) {
            if (!SettingKeyUtils.LIZJ()) {
                IBrowserService iBrowserService = (IBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
                String url = c2551909sY.LIZ;
                Intrinsics.checkNotNullExpressionValue(url, "url");
                IWebDialogBuilder iWebDialogBuilderBuildWebDialog = iBrowserService.buildWebDialog(url);
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                IWebDialogBuilder width = iWebDialogBuilderBuildWebDialog.setWidth(UIUtils.px2dip(context, UIUtils.getScreenWidth(getContext())));
                Context context2 = getContext();
                Intrinsics.checkNotNull(context2);
                BaseWebDialogFragment baseWebDialogFragmentBuild = width.setHeight(UIUtils.px2dip(context2, UIUtils.getScreenHeight(getContext())) / 2).setRadius(0).setMargin(0).setShowDim(false).setGravity(80).build();
                C13472058x c13472058x = LiveDialogFragment.Companion;
                FragmentActivity fragmentActivity = (FragmentActivity) getContext();
                c13472058x.getClass();
                C13472058x.LIZ(fragmentActivity, baseWebDialogFragmentBuild);
            } else {
                Context context3 = getContext();
                if (context3 != null) {
                    String url2 = c2551909sY.LIZ;
                    Intrinsics.checkNotNullExpressionValue(url2, "url");
                    Uri.Builder builderAppendQueryParameter = AnnieHelper.createH5SchemeBuilderByUrl(url2).appendQueryParameter("width", String.valueOf(UIUtils.px2dip(context3, UIUtils.getScreenWidth(context3)))).appendQueryParameter("height", String.valueOf(UIUtils.getScreenHeight(context3) / 2)).appendQueryParameter("radius", "0").appendQueryParameter("landscape_custom_height", "0").appendQueryParameter("gravity", "bottom").appendQueryParameter("margin", "0").appendQueryParameter("type", "popup");
                    IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
                    Uri uriBuild = builderAppendQueryParameter.build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                    iBaseBrowserService.showHybridDialog(context3, uriBuild, null);
                }
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_feedback_shield_alert_click_behave_norm");
        }
    }

    public static void com_bytedance_android_live_broadcast_dialog_IllegalReviewNoticeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(IllegalReviewNoticeDialog illegalReviewNoticeDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_broadcast_dialog_IllegalReviewNoticeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(illegalReviewNoticeDialog, view);
        } else {
            OperateMonitor.onClick(view, illegalReviewNoticeDialog.getClass().getName());
            com_bytedance_android_live_broadcast_dialog_IllegalReviewNoticeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(illegalReviewNoticeDialog, view);
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews(view);
        C1461640o1v c1461640o1v = this.mIllegalPresenter;
        if (c1461640o1v != null) {
            Intrinsics.checkNotNull(c1461640o1v);
            c1461640o1v.LJJJLZIJ();
        }
    }

    public static void com_bytedance_android_live_broadcast_dialog_IllegalReviewNoticeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(IllegalReviewNoticeDialog illegalReviewNoticeDialog, View view) {
        String simpleName;
        illegalReviewNoticeDialog.com_bytedance_android_live_broadcast_dialog_IllegalReviewNoticeDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(illegalReviewNoticeDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.IllegalReviewNoticeDialog", "com_bytedance_android_live_broadcast_dialog_IllegalReviewNoticeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setCancelable(false);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3993, viewGroup, false);
    }

    @Override // com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog
    public void updateWaitingInfo(boolean z, int i, int i2) {
        showLoadingView(!z);
        TextView textView = null;
        if (z) {
            TextView textView2 = this.mWaitQueueTV;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWaitQueueTV");
                textView2 = null;
            }
            UIUtils.setViewVisibility(textView2, 0);
            TextView textView3 = this.mWaitTimeTV;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWaitTimeTV");
                textView3 = null;
            }
            UIUtils.setViewVisibility(textView3, 0);
            TextView textView4 = this.mWaitQueueTipTV;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWaitQueueTipTV");
                textView4 = null;
            }
            UIUtils.setViewVisibility(textView4, 0);
            TextView textView5 = this.mWaitTimeTipTV;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWaitTimeTipTV");
                textView5 = null;
            }
            UIUtils.setViewVisibility(textView5, 0);
            TextView textView6 = this.mWaitQueueTV;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWaitQueueTV");
                textView6 = null;
            }
            textView6.setText(String.valueOf(i));
            TextView textView7 = this.mWaitTimeTV;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWaitTimeTV");
            } else {
                textView = textView7;
            }
            textView.setText(String.valueOf(i2));
            return;
        }
        TextView textView8 = this.mWaitQueueTV;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWaitQueueTV");
            textView8 = null;
        }
        UIUtils.setViewVisibility(textView8, 8);
        TextView textView9 = this.mWaitTimeTV;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWaitTimeTV");
            textView9 = null;
        }
        UIUtils.setViewVisibility(textView9, 8);
        TextView textView10 = this.mWaitQueueTipTV;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWaitQueueTipTV");
            textView10 = null;
        }
        UIUtils.setViewVisibility(textView10, 8);
        TextView textView11 = this.mWaitTimeTipTV;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWaitTimeTipTV");
        } else {
            textView = textView11;
        }
        UIUtils.setViewVisibility(textView, 8);
    }
}
