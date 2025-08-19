package com.bytedance.android.livesdk.interactivity.publicscreen.panel.view;

import X.C0XNL;
import X.C1621630sBy;
import X.C304170BpM;
import X.InterfaceC1588060rJp;
import X.InterfaceC304160BpL;
import X.InterfaceC304180BpN;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PSAudienceOperatePanelDialog extends DialogFragment implements View.OnClickListener, InterfaceC1588060rJp {
    public static final C304170BpM Companion = new Object() { // from class: X.0BpM
    };
    public View innerView;
    public IBaseLiveMessage message;
    public InterfaceC304180BpN onDismissListener;
    public LinearLayout rootView;
    public boolean subPanelShow;
    public ImageView triangle;
    public List<? extends InterfaceC304160BpL> outerItemList = new ArrayList();
    public final Runnable relocRunnable = new Runnable() { // from class: X.0BpK
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            Window window;
            View view = this.a.innerView;
            if (view != null && view.isAttachedToWindow()) {
                int[] iArr = new int[2];
                View view2 = this.a.innerView;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
                }
                View view3 = this.a.innerView;
                if (view3 == null || view3.getWidth() == 0) {
                    this.a.dismissAllowingStateLoss();
                }
                Dialog dialog = this.a.getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.y = ((iArr[1] - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070afc)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070afb)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070af6);
                    window.setAttributes(attributes);
                }
            }
        }
    };
    public final int PUBLIC_SCREEN_LEFT_MARGIN = UtilityKotlinExtentionsKt.LJIIJ(12);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperatePanelDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final IBaseLiveMessage getMessage() {
        return this.message;
    }

    public final List<InterfaceC304160BpL> getOuterItemList() {
        return this.outerItemList;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        MainThreadPostUtils.LIZLLL(this.relocRunnable);
        LinearLayout linearLayout = this.rootView;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        Iterator<T> it = this.outerItemList.iterator();
        while (it.hasNext()) {
            ((InterfaceC304160BpL) it.next()).onDestroyView();
        }
        this.message = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008f A[LOOP:0: B:19:0x0089->B:21:0x008f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onStart() {
        /*
            r12 = this;
            super.onStart()
            r0 = 2
            int[] r5 = new int[r0]
            android.view.View r0 = r12.innerView
            if (r0 == 0) goto Ld
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r0, r5)
        Ld:
            android.view.View r0 = r12.innerView
            if (r0 == 0) goto La5
            int r3 = r0.getWidth()
            if (r3 != 0) goto L1a
        L17:
            r12.dismissAllowingStateLoss()
        L1a:
            java.lang.Runnable r2 = r12.relocRunnable
            r0 = 200(0xc8, double:9.9E-322)
            com.bytedance.android.live.core.utils.MainThreadPostUtils.LIZJ(r2, r0)
            android.app.Dialog r0 = r12.getDialog()
            if (r0 == 0) goto L5e
            android.view.Window r4 = r0.getWindow()
            if (r4 == 0) goto L5e
            android.view.WindowManager$LayoutParams r2 = r4.getAttributes()
            r0 = 51
            r2.gravity = r0
            r0 = -2
            r2.width = r0
            r2.height = r0
            int r0 = r12.PUBLIC_SCREEN_LEFT_MARGIN
            r2.x = r0
            r0 = 1
            r1 = r5[r0]
            r0 = 2131167996(0x7f070afc, float:1.7950281E38)
            int r0 = X.C1621630sBy.LJIIIIZZ(r0)
            int r1 = r1 - r0
            r0 = 2131167995(0x7f070afb, float:1.795028E38)
            int r0 = X.C1621630sBy.LJIIIIZZ(r0)
            int r1 = r1 - r0
            r0 = 2131167990(0x7f070af6, float:1.795027E38)
            int r0 = X.C1621630sBy.LJIIIIZZ(r0)
            int r1 = r1 - r0
            r2.y = r1
            r4.setAttributes(r2)
        L5e:
            r0 = 2131167997(0x7f070afd, float:1.7950283E38)
            int r0 = X.C1621630sBy.LJIIIIZZ(r0)
            int r3 = r3 - r0
            float r1 = (float) r3
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 * r0
            int r1 = (int) r1
            int r0 = r12.PUBLIC_SCREEN_LEFT_MARGIN
            int r1 = java.lang.Math.max(r1, r0)
            android.widget.ImageView r0 = r12.triangle
            if (r0 == 0) goto L78
            com.bytedance.android.live.core.utils.LayoutParamExtensionsKt.LJIIL(r0, r1)
        L78:
            java.util.List<? extends X.0BpL> r1 = r12.outerItemList
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L89:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r0 = r2.next()
            X.0BpL r0 = (X.InterfaceC304160BpL) r0
            com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AudiencePanelItemSymbol r0 = r0.LIZ()
            long r0 = r0.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.add(r0)
            goto L89
        La5:
            r3 = 0
            goto L17
        La8:
            java.lang.String r4 = "|"
            r5 = 0
            r7 = 0
            r10 = 62
            r6 = r5
            r8 = r5
            r9 = r5
            r11 = r5
            java.lang.String r3 = kotlin.collections.CollectionsKt.joinToString$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            com.bytedance.android.live.base.model.message.IBaseLiveMessage r0 = r12.message
            java.util.Map r2 = X.C1576760r1b.LIZ(r0)
            com.bytedance.android.live.base.model.message.IBaseLiveMessage r0 = r12.message
            if (r0 == 0) goto Lce
            long r0 = r0.getMessageId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto Ld0
        Lce:
            java.lang.String r1 = ""
        Ld0:
            java.lang.String r0 = "main"
            X.C1576760r1b.LIZJ(r1, r0, r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.panel.view.PSAudienceOperatePanelDialog.onStart():void");
    }

    public final void setMessage(IBaseLiveMessage iBaseLiveMessage) {
        this.message = iBaseLiveMessage;
    }

    public void com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperatePanelDialog__onClick$___twin___(View view) {
        dispatchClickEvent(this.outerItemList, view);
    }

    @Override // X.InterfaceC1588060rJp
    public void dismissDialog(boolean z) {
        this.subPanelShow = z;
        dismissAllowingStateLoss();
    }

    public final void setOnDismissListener(InterfaceC304180BpN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDismissListener = listener;
    }

    public final void setOuterItemList(List<? extends InterfaceC304160BpL> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.outerItemList = list;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        setStyle(1, R.style.__res_0x7f120c42);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InterfaceC304180BpN interfaceC304180BpN = this.onDismissListener;
        if (interfaceC304180BpN != null) {
            interfaceC304180BpN.LIZ(this.subPanelShow);
        }
        this.onDismissListener = null;
    }

    public final void show(String str) {
        FragmentActivity fragmentActivity;
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if ((activityLIZLLL instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZLLL) != null && !fragmentActivity.isFinishing()) {
            show(fragmentActivity.getSupportFragmentManager(), str);
        }
    }

    public static void com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperatePanelDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PSAudienceOperatePanelDialog pSAudienceOperatePanelDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperatePanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(pSAudienceOperatePanelDialog, view);
        } else {
            OperateMonitor.onClick(view, pSAudienceOperatePanelDialog.getClass().getName());
            com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperatePanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(pSAudienceOperatePanelDialog, view);
        }
    }

    private final boolean dispatchClickEvent(List<? extends InterfaceC304160BpL> list, View view) {
        Object tag;
        for (InterfaceC304160BpL interfaceC304160BpL : list) {
            if (view != null) {
                tag = view.getTag();
            } else {
                tag = null;
            }
            if (tag == interfaceC304160BpL.LIZ()) {
                interfaceC304160BpL.onClick(view);
                return true;
            }
        }
        return false;
    }

    public static void com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperatePanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PSAudienceOperatePanelDialog pSAudienceOperatePanelDialog, View view) {
        String simpleName;
        pSAudienceOperatePanelDialog.com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperatePanelDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(pSAudienceOperatePanelDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.pa.v.PSAudienceOperatePanelDialog", "com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperatePanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d37d3, viewGroup, false);
        this.rootView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jqf);
        this.triangle = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._07p_res_0x7f0ab0c5);
        int size = this.outerItemList.size();
        for (int i = 0; i < size; i++) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070af7), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070af6));
            layoutParams.gravity = 17;
            LinearLayout linearLayout = this.rootView;
            if (linearLayout != null) {
                linearLayout.addView(this.outerItemList.get(i).getView(getContext()), layoutParams);
            }
        }
        for (InterfaceC304160BpL interfaceC304160BpL : this.outerItemList) {
            View view = interfaceC304160BpL.getView(getContext());
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
            }
            IBaseLiveMessage iBaseLiveMessage = this.message;
            if (iBaseLiveMessage != null) {
                interfaceC304160BpL.LIZIZ(iBaseLiveMessage, this);
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
