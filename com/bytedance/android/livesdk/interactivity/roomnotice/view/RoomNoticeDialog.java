package com.bytedance.android.livesdk.interactivity.roomnotice.view;

import X.C06QK;
import X.C0XNL;
import X.C13478059d;
import X.C1744506lc;
import X.InterfaceC1678106au;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RoomNoticeDialog extends RoomNoticeBaseDialog {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public static final C1744506lc Companion = new C1744506lc();
    public static String userId = "";
    public static String enterType = "";

    @JvmStatic
    public static final RoomNoticeDialog requestOpen(FragmentActivity fragmentActivity, String str, String str2, InterfaceC1678106au<String> interfaceC1678106au) {
        Companion.getClass();
        return C1744506lc.LIZ(fragmentActivity, str, str2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog
    public String getSavedContent() {
        getDialogCallback();
        return "";
    }

    @Override // com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb6);
        RoomNoticeTipDialog.Companion.getClass();
        C13478059d.LIZ().subscribe();
        C06QK.LIZ(userId, enterType);
    }

    @Override // com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog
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

    @Override // com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.getAttributes().softInputMode = 16;
        }
    }

    public void com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeDialog__onClick$___twin___(View view) {
        if (view == null) {
            return;
        }
        if (Intrinsics.areEqual(view, _$_findCachedViewById(R.id.sbw))) {
            dismiss();
            return;
        }
        if (Intrinsics.areEqual(view, _$_findCachedViewById(R.id.sc__res_0x7f0a7973))) {
            C06QK.LIZIZ(userId, enterType);
            if (getDialog() != null) {
                getDialogCallback();
            }
            dismiss();
            return;
        }
        if (!Intrinsics.areEqual(view, _$_findCachedViewById(R.id.sde)) || !(getContext() instanceof FragmentActivity)) {
            return;
        }
        C13478059d c13478059d = RoomNoticeTipDialog.Companion;
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity activity = (FragmentActivity) context;
        c13478059d.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        RoomNoticeTipDialog roomNoticeTipDialog = new RoomNoticeTipDialog();
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        roomNoticeTipDialog.show(supportFragmentManager, "RoomNoticeTipDialog");
    }

    public static void com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(RoomNoticeDialog roomNoticeDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(roomNoticeDialog, view);
        } else {
            OperateMonitor.onClick(view, roomNoticeDialog.getClass().getName());
            com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(roomNoticeDialog, view);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeBaseDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((TextView) _$_findCachedViewById(R.id.sc__res_0x7f0a7973)).setText("保存");
        _$_findCachedViewById(R.id.sde).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.sde), this);
        C06QK.LIZ(userId, enterType);
    }

    public static void com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(RoomNoticeDialog roomNoticeDialog, View view) {
        String simpleName;
        roomNoticeDialog.com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(roomNoticeDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.roo41.v.RoomNoticeDialog", "com_bytedance_android_livesdk_interactivity_roomnotice_view_RoomNoticeDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
