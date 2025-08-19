package com.bytedance.android.live.liveinteract.widget.widget;

import X.C0BP5;
import X.C0XNL;
import X.InterfaceC13349054e;
import X.InterfaceC1461790o2A;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.liveinteract.widget.widget.LinkDistributionHelpDialog;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LinkDistributionHelpDialog extends LiveDialogFragment implements View.OnClickListener {
    public Map<Integer, View> _$_findViewCache;
    public String mHelpUrl;
    public HybridCard mHybridCard;
    public InterfaceC13349054e onBackPressedListener;
    public final Lazy webViewManager$delegate;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_liveinteract_widget_widget_LinkDistributionHelpDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final IBaseBrowserService getWebViewManager() {
        return (IBaseBrowserService) this.webViewManager$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        dismiss();
        InterfaceC13349054e interfaceC13349054e = this.onBackPressedListener;
        if (interfaceC13349054e != null) {
            interfaceC13349054e.onBackPressed();
        }
        return super.onBackPressed();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        HybridCard hybridCard = this.mHybridCard;
        if (hybridCard != null) {
            hybridCard.release();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.05HB
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void addWebView(View view) {
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id.loading_view);
        if (liveDoubleColorBallAnimationView != null) {
            liveDoubleColorBallAnimationView.stopAnimate();
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = (LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id.loading_view);
        if (liveDoubleColorBallAnimationView2 != null) {
            liveDoubleColorBallAnimationView2.setVisibility(8);
        }
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.z4__res_0x7f0aaa03);
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id.z4__res_0x7f0aaa03);
        if (viewGroup2 != null) {
            viewGroup2.addView(view);
        }
    }

    public void com_bytedance_android_live_liveinteract_widget_widget_LinkDistributionHelpDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.syj) {
                onBackPressed();
            } else {
                if (numValueOf.intValue() != R.id.close) {
                    return;
                }
                dismiss();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            C0BP5.LIZIZ(window, 0, 14);
        }
    }

    public static void com_bytedance_android_live_liveinteract_widget_widget_LinkDistributionHelpDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LinkDistributionHelpDialog linkDistributionHelpDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_liveinteract_widget_widget_LinkDistributionHelpDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(linkDistributionHelpDialog, view);
        } else {
            OperateMonitor.onClick(view, linkDistributionHelpDialog.getClass().getName());
            com_bytedance_android_live_liveinteract_widget_widget_LinkDistributionHelpDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(linkDistributionHelpDialog, view);
        }
    }

    public LinkDistributionHelpDialog(String mHelpUrl, InterfaceC13349054e interfaceC13349054e) {
        Intrinsics.checkNotNullParameter(mHelpUrl, "mHelpUrl");
        this.mHelpUrl = mHelpUrl;
        this.onBackPressedListener = interfaceC13349054e;
        this._$_findViewCache = new LinkedHashMap();
        this.webViewManager$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(37));
    }

    public static void com_bytedance_android_live_liveinteract_widget_widget_LinkDistributionHelpDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LinkDistributionHelpDialog linkDistributionHelpDialog, View view) {
        String simpleName;
        linkDistributionHelpDialog.com_bytedance_android_live_liveinteract_widget_widget_LinkDistributionHelpDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(linkDistributionHelpDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.w.w.LinkDistributionHelpDialog", "com_bytedance_android_live_liveinteract_widget_widget_LinkDistributionHelpDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.syj);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, this);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.close);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, this);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id.loading_view);
        if (liveDoubleColorBallAnimationView != null) {
            liveDoubleColorBallAnimationView.setVisibility(0);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = (LiveDoubleColorBallAnimationView) _$_findCachedViewById(R.id.loading_view);
        if (liveDoubleColorBallAnimationView2 != null) {
            liveDoubleColorBallAnimationView2.startAnimate();
        }
        IBaseBrowserService webViewManager = getWebViewManager();
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        HybridCard hybridCard = webViewManager.getHybridCard(context, AnnieHelper.createH5SchemeByUrl(this.mHelpUrl), new CommonLifecycle() { // from class: X.05HA
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view2) {
                LinkDistributionHelpDialog linkDistributionHelpDialog = this.LIZ;
                HybridCard hybridCard2 = linkDistributionHelpDialog.mHybridCard;
                if (hybridCard2 != null) {
                    linkDistributionHelpDialog.addWebView(hybridCard2);
                }
            }
        });
        this.mHybridCard = hybridCard;
        if (hybridCard != null) {
            hybridCard.load(null, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39f2, viewGroup, false);
    }
}
