package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.C04TP;
import X.C04YG;
import X.C06RT;
import X.C071K;
import X.C077Q;
import X.C078V;
import X.C078W;
import X.C079C;
import X.C07BA;
import X.C07CH;
import X.C1254790ieI;
import X.C1486070ofK;
import X.C1621630sBy;
import X.C1646806Qd;
import X.C1673506aA;
import X.C1673606aB;
import X.C1768406pT;
import X.C1768506pU;
import X.C1771906q2;
import X.C1789106so;
import X.C1803506v8;
import X.C1806206vZ;
import X.C1807406vl;
import X.C1860007Ad;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162704Zy;
import X.InterfaceC1822606yD;
import X.InterfaceC1824506yW;
import X.InterfaceC1864807Bz;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarAudioCommentBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarShakeMatchBehavior;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AudiencePortToolbarMoreDialog extends AbsAudienceToolbarButtonMoreDialog {
    public View dividerView;
    public View dividerView2;
    public Fragment lifecycleFragment;
    public LinearLayout mExtCustomArea;
    public GridLayout mFixGridLayout;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog, X.InterfaceC1788906sm
    public Fragment getLifecycleFragment() {
        return this.lifecycleFragment;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog, com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog, com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        sendTrackShowLog();
        destroyLifecycleFragment();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog
    public C078V getToolbarManager() {
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        Intrinsics.checkNotNull(c06rtLIZJ, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        return c06rtLIZJ;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog, com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
        C078V mToolbarManager = getMToolbarManager();
        if (mToolbarManager != null) {
            mToolbarManager.LJJIIZI(false);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        InterfaceC1864807Bz panelComposer = getPanelComposer();
        if (panelComposer != null) {
            Integer numValueOf = Integer.valueOf(panelComposer.LIZ());
            if (numValueOf.intValue() > 0) {
                return numValueOf.intValue();
            }
        }
        if (PadConfigUtils.LIZJ()) {
            return R.layout.__res_0x7f0d3953;
        }
        return R.layout.__res_0x7f0d3946;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog, com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, android.app.Dialog
    public void show() {
        Window window = getWindow();
        if (window != null) {
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, ViewCompat.MEASURED_STATE_MASK);
        }
        DataCenter mDataCenter = getMDataCenter();
        if (mDataCenter != null) {
            C1860007Ad.LIZ(mDataCenter, getWindow());
        }
        logUgPanelShow();
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudiencePortToolbarMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void initLifecycleFragment() {
        InterfaceC1162704Zy<InterfaceC1144304Sw<Pair<Fragment, FragmentManager>>> interfaceC1162704ZyLl1;
        InterfaceC1144304Sw<Pair<Fragment, FragmentManager>> value;
        Pair<Fragment, FragmentManager> pair;
        FragmentManager second;
        FragmentTransaction fragmentTransactionBeginTransaction;
        boolean mIsAnchor = getMIsAnchor();
        DataCenter mDataCenter = getMDataCenter();
        boolean zLIZJ = true;
        if (mDataCenter != null) {
            zLIZJ = C079C.LIZJ(mDataCenter, true);
        }
        if (C04TP.LIZ(mIsAnchor, zLIZJ) && this.lifecycleFragment == null) {
            Fragment fragment = new Fragment();
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, getMDataCenter(), 0L, 2);
            if (roomContextLIZLLL != null && (interfaceC1162704ZyLl1 = roomContextLIZLLL.Ll1()) != null && (value = interfaceC1162704ZyLl1.getValue()) != null && (pair = value.get()) != null && (second = pair.getSecond()) != null && (fragmentTransactionBeginTransaction = second.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.add(fragment, "AudiencePortToolbarMoreDialog");
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
            this.lifecycleFragment = fragment;
        }
    }

    private final void logUgPanelShow() {
        String strValueOf;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter instanceof IMiddlewarePageFilter) {
            strValueOf = String.valueOf(filter.getMap().get("enter_from_merge"));
        } else {
            strValueOf = "";
        }
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        HashMap map = new HashMap();
        map.put("enter_from", strValueOf);
        map.put("schema_type", "5");
        map.put("panel_name", "share_3row_panel");
        middlewareLiveLoggerInst.sendLogNoPrefix("ug_share_channel_show", map, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog
    public void onButtonLoaded() {
        int i;
        int visibility;
        int visibility2;
        RecyclerView.Adapter adapter;
        Iterator<Pair<ViewGroup, Integer>> it = getMGridLayoutList().iterator();
        while (true) {
            i = 0;
            visibility = 8;
            if (!it.hasNext()) {
                break;
            }
            Pair<ViewGroup, Integer> next = it.next();
            ViewGroup first = next.getFirst();
            if (next.getFirst().getChildCount() <= 0) {
                i = 8;
            }
            UIUtils.setViewVisibility(first, i);
        }
        RecyclerView mDynamicLayout = getMDynamicLayout();
        RecyclerView mDynamicLayout2 = getMDynamicLayout();
        if (mDynamicLayout2 == null || (adapter = mDynamicLayout2.getAdapter()) == null || adapter.getItemCount() <= 0) {
            i = 8;
        }
        UIUtils.setViewVisibility(mDynamicLayout, i);
        View view = this.dividerView;
        RecyclerView mDynamicLayout3 = getMDynamicLayout();
        if (mDynamicLayout3 != null) {
            visibility2 = mDynamicLayout3.getVisibility();
        } else {
            visibility2 = 8;
        }
        UIUtils.setViewVisibility(view, visibility2);
        View view2 = this.dividerView2;
        LinearLayout linearLayout = this.mExtCustomArea;
        if (linearLayout != null) {
            visibility = linearLayout.getVisibility();
        }
        UIUtils.setViewVisibility(view2, visibility);
    }

    private final void destroyLifecycleFragment() {
        FragmentManager second;
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentTransaction fragmentTransactionBeginTransaction2;
        InterfaceC1162704Zy<InterfaceC1144304Sw<Pair<Fragment, FragmentManager>>> interfaceC1162704ZyLl1;
        InterfaceC1144304Sw<Pair<Fragment, FragmentManager>> value;
        Pair<Fragment, FragmentManager> pair;
        try {
            Fragment fragment = this.lifecycleFragment;
            if (fragment != null) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, getMDataCenter(), 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1162704ZyLl1 = roomContextLIZLLL.Ll1()) != null && (value = interfaceC1162704ZyLl1.getValue()) != null && (pair = value.get()) != null) {
                    second = pair.getSecond();
                } else {
                    second = null;
                }
                if (!new SettingKey<Boolean>() { // from class: X.07C9
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    if (second != null && (fragmentTransactionBeginTransaction2 = second.beginTransaction()) != null) {
                        fragmentTransactionBeginTransaction2.remove(fragment);
                        fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
                    }
                } else if (second != null && (fragmentTransactionBeginTransaction = second.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.remove(fragment);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
                this.lifecycleFragment = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.AudiencePortToolbarMoreDialog", "destroyLifecycleFragment", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, "more panel remove fragment crash");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("more panel remove fragment crash, error: ");
            sb.append(e.getMessage());
            ALogger.e("AudiencePortToolbarMoreDialog", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog
    public void onCreateView() {
        super.onCreateView();
        View viewFindViewById = findViewById(R.id.rjr);
        if (viewFindViewById != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewFindViewById);
        }
        this.dividerView = findViewById(R.id.z_m);
        setMDynamicLayout((RecyclerView) findViewById(R.id.z_n));
        RecyclerView mDynamicLayout = getMDynamicLayout();
        if (mDynamicLayout != null) {
            mDynamicLayout.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        GridLayout gridLayout = (GridLayout) findViewById(R.id.j8y);
        LinearLayout linearLayout = null;
        if (gridLayout != null) {
            getMGridLayoutList().add(TuplesKt.to(gridLayout, 2));
            gridLayout.setPadding(UtilityKotlinExtentionsKt.LJIIJ(5), C1621630sBy.LIZJ(16.0f), UtilityKotlinExtentionsKt.LJIIJ(5), gridLayout.getPaddingBottom());
            if (C1789106so.LIZIZ()) {
                gridLayout.setColumnCount(5);
            } else {
                gridLayout.setColumnCount(4);
            }
        } else {
            gridLayout = null;
        }
        this.mFixGridLayout = gridLayout;
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.h30);
        if (linearLayout2 != null) {
            getMGridLayoutList().add(TuplesKt.to(linearLayout2, 3));
            linearLayout = linearLayout2;
        }
        this.mExtCustomArea = linearLayout;
        this.dividerView2 = findViewById(R.id.d_p_res_0x7f0a2033);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog
    public void onDialogShow() {
        String str;
        super.onDialogShow();
        String str2 = "tool_panel";
        if (!isButtonExisted(ToolbarButton.DOU_PLUS_PROMOTE) && !isButtonExisted(ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE) && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            if (getMIsAnchor()) {
                str = "tool_panel";
            } else {
                str = "share_panel";
            }
            AwemePaasTargetUtilsKt.call(new C07CH(str, 0, "10001", "未知原因"));
        }
        if (!((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            AwemePaasTargetUtilsKt.call(new C07CH("share_panel", 0, "10000", "用户未登录"));
        }
        if (!isButtonExisted(ToolbarButton.REN_QI_BAO) && C077Q.LIZJ(getMDataCenter()) && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            if (!getMIsAnchor()) {
                str2 = "share_panel";
            }
            C1803506v8.LIZ(0, str2, "10001", "未知原因");
        }
        if (C077Q.LIZJ(getMDataCenter()) && !((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            C1803506v8.LIZ(0, "share_panel", "10000", "用户未登录");
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudiencePortToolbarMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog) {
        super.show();
        DialogLancet.injectIfEnable(absAudienceToolbarButtonMoreDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudiencePortToolbarMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudiencePortToolbarMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(absAudienceToolbarButtonMoreDialog);
        C1254790ieI.LIZ(absAudienceToolbarButtonMoreDialog);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudiencePortToolbarMoreDialog(Context context) {
        super(context, false, false, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudiencePortToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog) {
        Intrinsics.checkNotNull(absAudienceToolbarButtonMoreDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(absAudienceToolbarButtonMoreDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(absAudienceToolbarButtonMoreDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudiencePortToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(absAudienceToolbarButtonMoreDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudiencePortToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudiencePortToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(absAudienceToolbarButtonMoreDialog);
        } else {
            ModalEventMonitor.record(3, absAudienceToolbarButtonMoreDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudiencePortToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(absAudienceToolbarButtonMoreDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudiencePortToolbarMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudiencePortToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(absAudienceToolbarButtonMoreDialog);
        if (absAudienceToolbarButtonMoreDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((absAudienceToolbarButtonMoreDialog instanceof BottomSheetDialog) || (absAudienceToolbarButtonMoreDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (absAudienceToolbarButtonMoreDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(absAudienceToolbarButtonMoreDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(absAudienceToolbarButtonMoreDialog);
    }

    private final int getItemWidth(float f) {
        float fLJJI;
        if (PadConfigUtils.LIZJ()) {
            fLJJI = UIUtils.dip2Px(getContext(), 375.0f);
        } else {
            fLJJI = C1621630sBy.LJJI() - UtilityKotlinExtentionsKt.LJIIJ(10);
        }
        return (int) (fLJJI / f);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog, com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setDimAmount(0.0f);
        }
        boolean mIsAnchor = getMIsAnchor();
        DataCenter mDataCenter = getMDataCenter();
        boolean zLIZJ = true;
        if (mDataCenter != null) {
            zLIZJ = C079C.LIZJ(mDataCenter, true);
        }
        if (C04TP.LIZ(mIsAnchor, zLIZJ) && (window = getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        initLifecycleFragment();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudiencePortToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudiencePortToolbarMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(absAudienceToolbarButtonMoreDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((absAudienceToolbarButtonMoreDialog instanceof Dialog) && absAudienceToolbarButtonMoreDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(absAudienceToolbarButtonMoreDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (absAudienceToolbarButtonMoreDialog instanceof Dialog) && absAudienceToolbarButtonMoreDialog != null) {
                c2252541CzJ.LJIIIIZZ(absAudienceToolbarButtonMoreDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (absAudienceToolbarButtonMoreDialog instanceof Dialog) && absAudienceToolbarButtonMoreDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(absAudienceToolbarButtonMoreDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (absAudienceToolbarButtonMoreDialog instanceof Dialog) && absAudienceToolbarButtonMoreDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(absAudienceToolbarButtonMoreDialog));
        }
    }

    private final void sendTrackClickLog(C1806206vZ c1806206vZ, C078W c078w) {
        String str;
        if (c1806206vZ == null) {
            return;
        }
        if (c1806206vZ.f1225m.length() > 0) {
            str = c1806206vZ.f1225m;
        } else {
            str = c1806206vZ.g;
        }
        HashMap map = new HashMap();
        map.put("icon_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_more_function_panel_icon_click", map, C274780Aj3.class, Room.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog
    public void afterItemClick(ExtendedToolbarButton config, C078W behavior) {
        ToolbarButton toolbarButton;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        sendTrackClickLog(findButton(config), behavior);
        if (config instanceof C1807406vl) {
            dismiss();
            return;
        }
        if (behavior instanceof C1768406pT) {
            if (!((C1768406pT) behavior).d) {
                return;
            }
            dismiss();
            return;
        }
        if (behavior instanceof C1768506pU) {
            if (!((C1768506pU) behavior).e) {
                return;
            }
            dismiss();
            return;
        }
        if (behavior instanceof ToolbarShakeMatchBehavior) {
            behavior.getClass();
            return;
        }
        if (behavior instanceof C1646806Qd) {
            behavior.getClass();
            return;
        }
        if (behavior instanceof C1771906q2) {
            return;
        }
        if ((!(config instanceof C1673606aB) || (toolbarButton = ((C1673606aB) config).i) == ToolbarButton.REVERSE_CAMERA || toolbarButton == ToolbarButton.REVERSE_MIRROR || toolbarButton == ToolbarButton.AUDIO_TOGGLE || ((behavior instanceof ToolbarAudioCommentBehavior) && !((ToolbarAudioCommentBehavior) behavior).e)) && !(config instanceof ExtendedToolbarButton.NetworkIcon)) {
            return;
        }
        dismiss();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog, X.InterfaceC1824506yW
    public View createItemView(ViewGroup parentView, float f, InterfaceC1822606yD interfaceC1822606yD) throws Throwable {
        InterfaceC1824506yW<Object> customView;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        if (interfaceC1822606yD != null && (customView = interfaceC1822606yD.getCustomView()) != null) {
            return customView.createItemView(parentView, f, null);
        }
        int itemWidth = getItemWidth(f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d4218, parentView, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        layoutParams.width = itemWidth;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
