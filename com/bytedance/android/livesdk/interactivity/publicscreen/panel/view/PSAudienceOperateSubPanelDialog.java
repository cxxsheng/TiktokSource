package com.bytedance.android.livesdk.interactivity.publicscreen.panel.view;

import X.C0XNL;
import X.C1576760r1b;
import X.C1585130rF6;
import X.C1621630sBy;
import X.C304190BpO;
import X.InterfaceC1588060rJp;
import X.InterfaceC304160BpL;
import X.InterfaceC304200BpP;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PSAudienceOperateSubPanelDialog extends LiveDialogFragment implements View.OnClickListener, InterfaceC1588060rJp {
    public static final C304190BpO Companion = new Object() { // from class: X.0BpO
    };
    public List<? extends InterfaceC304160BpL> innerItemList = new ArrayList();
    public IBaseLiveMessage message;
    public InterfaceC304200BpP onDismissListener;
    public LinearLayout rootView;
    public TextView textContent;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperateSubPanelDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final List<InterfaceC304160BpL> getInnerItemList() {
        return this.innerItemList;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        LinearLayout linearLayout = this.rootView;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        this.onDismissListener = null;
        Iterator<T> it = this.innerItemList.iterator();
        while (it.hasNext()) {
            ((InterfaceC304160BpL) it.next()).onDestroyView();
        }
        this.message = null;
    }

    @Override // X.InterfaceC1588060rJp
    public void dismissDialog(boolean z) {
        dismissAllowingStateLoss();
    }

    public void com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperateSubPanelDialog__onClick$___twin___(View view) {
        dispatchClickEvent(this.innerItemList, view);
    }

    public final void setInnerItemList(List<? extends InterfaceC304160BpL> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.innerItemList = list;
    }

    public final void setOnDismissListener(InterfaceC304200BpP listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDismissListener = listener;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        dismissAllowingStateLoss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        setStyle(1, R.style.__res_0x7f120c43);
        super.onCreate(bundle);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InterfaceC304200BpP interfaceC304200BpP = this.onDismissListener;
        if (interfaceC304200BpP != null) {
            interfaceC304200BpP.onDismiss();
        }
    }

    public final void show(String str) {
        FragmentActivity fragmentActivity;
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if ((activityLIZLLL instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZLLL) != null) {
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            show(supportFragmentManager, str);
        }
    }

    public static void com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperateSubPanelDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PSAudienceOperateSubPanelDialog pSAudienceOperateSubPanelDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperateSubPanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(pSAudienceOperateSubPanelDialog, view);
        } else {
            OperateMonitor.onClick(view, pSAudienceOperateSubPanelDialog.getClass().getName());
            com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperateSubPanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(pSAudienceOperateSubPanelDialog, view);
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

    public static void com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperateSubPanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PSAudienceOperateSubPanelDialog pSAudienceOperateSubPanelDialog, View view) {
        String simpleName;
        pSAudienceOperateSubPanelDialog.com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperateSubPanelDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(pSAudienceOperateSubPanelDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.pa.v.PSAudienceOperateSubPanelDialog", "com_bytedance_android_livesdk_interactivity_publicscreen_panel_view_PSAudienceOperateSubPanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String string;
        LinearLayout linearLayout;
        IChatMessage iChatMessage;
        String chatContent;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4076, viewGroup, false);
        this.textContent = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xe__res_0x7f0a9941);
        IBaseLiveMessage iBaseLiveMessage = this.message;
        if ((iBaseLiveMessage instanceof IChatMessage) && (iChatMessage = (IChatMessage) iBaseLiveMessage) != null && (chatContent = iChatMessage.getChatContent()) != null) {
            float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(14);
            SpannableString spannableString = new SpannableString(chatContent);
            C1585130rF6.LJFF(spannableString, (int) fLJIIIZ);
            TextView textView = this.textContent;
            if (textView != null) {
                textView.setText(spannableString);
            }
        }
        this.rootView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mav);
        int size = this.innerItemList.size();
        int size2 = this.innerItemList.size();
        for (int i = 0; i < size2; i++) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070af9));
            layoutParams.weight = 1.0f;
            LinearLayout linearLayout2 = this.rootView;
            if (linearLayout2 != null) {
                linearLayout2.addView(this.innerItemList.get(i).getView(getContext()), layoutParams);
            }
            if (size > 1 && i < size - 1 && (linearLayout = this.rootView) != null) {
                TextView textView2 = new TextView(getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, new ViewGroup.LayoutParams(-1, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070af8)));
                textView2.setBackgroundColor(0);
                linearLayout.addView(textView2);
            }
        }
        for (InterfaceC304160BpL interfaceC304160BpL : this.innerItemList) {
            View view = interfaceC304160BpL.getView(getContext());
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
            }
            IBaseLiveMessage iBaseLiveMessage2 = this.message;
            if (iBaseLiveMessage2 != null) {
                interfaceC304160BpL.LIZIZ(iBaseLiveMessage2, this);
            }
        }
        List<? extends InterfaceC304160BpL> list = this.innerItemList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((InterfaceC304160BpL) it.next()).LIZ().getId()));
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "|", null, null, 0, null, null, 62, null);
        Map mapLIZ = C1576760r1b.LIZ(this.message);
        IBaseLiveMessage iBaseLiveMessage3 = this.message;
        if (iBaseLiveMessage3 == null || (string = Long.valueOf(iBaseLiveMessage3.getMessageId()).toString()) == null) {
            string = "";
        }
        C1576760r1b.LIZJ(string, "secondary", strJoinToString$default, mapLIZ);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
