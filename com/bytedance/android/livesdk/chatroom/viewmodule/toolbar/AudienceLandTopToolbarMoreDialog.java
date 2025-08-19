package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.C04YG;
import X.C06RT;
import X.C078V;
import X.C078W;
import X.C07BA;
import X.C07FE;
import X.C0XNL;
import X.C1254790ieI;
import X.C1621630sBy;
import X.C1646530sq8;
import X.C1673506aA;
import X.C1771906q2;
import X.C1806106vY;
import X.C1806206vZ;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1162204Zt;
import X.InterfaceC1822606yD;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.GridLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_VS_PLAYER_SCALE;
import com.bytedance.android.livesdk.widget.CustomShaderRectView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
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
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class AudienceLandTopToolbarMoreDialog extends AbsAudienceToolbarButtonMoreDialog implements C07FE {
    public final String TAG;
    public CustomShaderRectView dividerView;
    public boolean mBlockLandscapeScale;
    public GridLayout mDynamicGridLayout;
    public GridLayout mFixGridLayout;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog, X.InterfaceC1788906sm
    public Fragment getLifecycleFragment() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // X.C07FE
    public int getActualContentWidth() {
        return UtilityKotlinExtentionsKt.LJIIJ(375);
    }

    private final void adjustDivider() {
        CustomShaderRectView customShaderRectView = this.dividerView;
        if (customShaderRectView != null) {
            TimonTransmit.android_view_View_post(customShaderRectView, new Runnable() { // from class: X.07Bs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CustomShaderRectView customShaderRectView2 = this.a.dividerView;
                    if (customShaderRectView2 != null) {
                        float f = 2;
                        customShaderRectView2.updateShader(new LinearGradient(0.0f, this.a.findViewById(R.id.divider).getMeasuredHeight() / f, this.a.findViewById(R.id.divider).getMeasuredWidth(), this.a.findViewById(R.id.divider).getMeasuredHeight() / f, new int[]{ViewCompat.MEASURED_SIZE_MASK, 872415231, 872415231}, new float[]{0.0f, 0.15f, 1.0f}, Shader.TileMode.CLAMP));
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        if (isLandscapeScaleEnable()) {
            return R.layout.__res_0x7f0d3a40;
        }
        return R.layout.__res_0x7f0d3a3f;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog
    public C078V getToolbarManager() {
        C06RT c06rtLIZLLL = C1673506aA.LIZLLL();
        Intrinsics.checkNotNull(c06rtLIZLLL, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        return c06rtLIZLLL;
    }

    private final int getBackgroundForNewStyle() {
        int maxLayoutButtonSize = getMaxLayoutButtonSize();
        if (maxLayoutButtonSize != 1) {
            if (maxLayoutButtonSize != 2) {
                return R.drawable.__res_0x7f0863a4;
            }
            return R.drawable.__res_0x7f0863a9;
        }
        return R.drawable.__res_0x7f0863a8;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog, com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        DataCenter mDataCenter = getMDataCenter();
        if (mDataCenter != null) {
            mDataCenter.lambda$put$1("data_predictor_more_entrance_shwo", Boolean.TRUE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.ViewGroup$LayoutParams] */
    private final void changeButtonListMargin() {
        ViewGroup.MarginLayoutParams layoutParams;
        if (this.mFixGridLayout != null && !isLandscapeScaleEnable()) {
            GridLayout gridLayout = this.mFixGridLayout;
            ViewGroup.LayoutParams layoutParams2 = null;
            if (gridLayout != null) {
                layoutParams = gridLayout.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                calculateListMargin(layoutParams);
                GridLayout gridLayout2 = this.mFixGridLayout;
                if (gridLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gridLayout2, layoutParams);
                }
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((ViewGroup.LayoutParams) layoutParams);
                calculateListMargin(marginLayoutParams);
                GridLayout gridLayout3 = this.mFixGridLayout;
                if (gridLayout3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gridLayout3, marginLayoutParams);
                }
            }
            GridLayout gridLayout4 = this.mDynamicGridLayout;
            if (gridLayout4 != null) {
                GridLayout gridLayout5 = this.mFixGridLayout;
                if (gridLayout5 != null) {
                    layoutParams2 = gridLayout5.getLayoutParams();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gridLayout4, layoutParams2);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog, com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (!this.mBlockLandscapeScale) {
            MatchRoomLandScapeAnimUtil.LIZ.LJI("AudienceLandTopToolbarMoreDialog");
        } else {
            MatchRoomLandScapeAnimUtil.LIZ.getClass();
            if (MatchRoomLandScapeAnimUtil.LIZJ.get("AudienceLandTopToolbarMoreDialog") != null) {
                MatchRoomLandScapeAnimUtil.LIZJ.remove("AudienceLandTopToolbarMoreDialog");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("---- releaseDialogWithKey: remove [");
            sb.append("AudienceLandTopToolbarMoreDialog");
            sb.append("], now size:");
            sb.append(MatchRoomLandScapeAnimUtil.LIZJ.size());
            sb.append(" ---- ");
            ALogger.i("MatchRoomAnimUtil", StringBuilderCache.release(sb));
        }
        this.mBlockLandscapeScale = false;
        super.dismiss();
    }

    public final boolean isLandscapeScaleEnable() {
        InterfaceC1162204Zt<Room> room;
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        if (value != null && value.isMergeVSRoom()) {
            Boolean value2 = LIVE_ENABLE_VS_PLAYER_SCALE.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            return value2.booleanValue();
        }
        C1646530sq8 c1646530sq8 = C1646530sq8.LIZ;
        if (c1646530sq8.getValue().LJIILIIL() && c1646530sq8.getValue().LJIIJJI()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog
    public void onButtonLoaded() {
        int visibility;
        changeButtonListMargin();
        Iterator<Pair<ViewGroup, Integer>> it = getMGridLayoutList().iterator();
        while (true) {
            visibility = 8;
            if (!it.hasNext()) {
                break;
            }
            Pair<ViewGroup, Integer> next = it.next();
            ViewGroup first = next.getFirst();
            if (next.getFirst().getChildCount() > 0) {
                visibility = 0;
            }
            UIUtils.setViewVisibility(first, visibility);
        }
        adjustDivider();
        CustomShaderRectView customShaderRectView = this.dividerView;
        GridLayout gridLayout = this.mDynamicGridLayout;
        if (gridLayout != null) {
            visibility = gridLayout.getVisibility();
        }
        UIUtils.setViewVisibility(customShaderRectView, visibility);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog
    public void onCreateView() {
        super.onCreateView();
        View viewFindViewById = findViewById(R.id.container);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(getBackgroundForNewStyle());
            LayoutParamExtensionsKt.LJIIJ(viewFindViewById, Math.min(C1621630sBy.LJIL(), C1621630sBy.LJJI()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 634));
        }
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            if (isLandscapeScaleEnable()) {
                window.setLayout(UtilityKotlinExtentionsKt.LJIIJ(375), -1);
            } else {
                window.setLayout(-2, -1);
            }
            window.setGravity(8388693);
        }
        View viewFindViewById2 = findViewById(R.id.rjr);
        if (viewFindViewById2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewFindViewById2);
        }
        this.dividerView = (CustomShaderRectView) findViewById(R.id.divider);
        GridLayout gridLayout = (GridLayout) findViewById(R.id.z_l);
        GridLayout gridLayout2 = null;
        if (gridLayout != null) {
            getMGridLayoutList().add(TuplesKt.to(gridLayout, 1));
        } else {
            gridLayout = null;
        }
        this.mDynamicGridLayout = gridLayout;
        GridLayout gridLayout3 = (GridLayout) findViewById(R.id.ywz);
        if (gridLayout3 != null) {
            getMGridLayoutList().add(TuplesKt.to(gridLayout3, 2));
            gridLayout3.setPadding(gridLayout3.getPaddingLeft(), C1621630sBy.LIZJ(26.0f), gridLayout3.getPaddingRight(), gridLayout3.getPaddingBottom());
            gridLayout2 = gridLayout3;
        }
        this.mFixGridLayout = gridLayout2;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog) {
        super.show();
        DialogLancet.injectIfEnable(absAudienceToolbarButtonMoreDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(absAudienceToolbarButtonMoreDialog);
        C1254790ieI.LIZ(absAudienceToolbarButtonMoreDialog);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceLandTopToolbarMoreDialog(Context context) {
        super(context, true, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "AudienceLandTopToolbarMoreDialog";
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog) {
        Intrinsics.checkNotNull(absAudienceToolbarButtonMoreDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(absAudienceToolbarButtonMoreDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(absAudienceToolbarButtonMoreDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(absAudienceToolbarButtonMoreDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(absAudienceToolbarButtonMoreDialog);
        } else {
            ModalEventMonitor.record(3, absAudienceToolbarButtonMoreDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(absAudienceToolbarButtonMoreDialog);
        }
    }

    private final void calculateListMargin(ViewGroup.MarginLayoutParams marginLayoutParams) {
        int maxLayoutButtonSize = getMaxLayoutButtonSize();
        if (maxLayoutButtonSize != 1 && maxLayoutButtonSize != 2) {
            marginLayoutParams.rightMargin = UtilityKotlinExtentionsKt.LJIIJ(20);
        } else {
            marginLayoutParams.rightMargin = UtilityKotlinExtentionsKt.LJIIJ(45);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(absAudienceToolbarButtonMoreDialog);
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

    public void com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog__onClick$___twin___(View view) {
        C1806206vZ c1806206vZ;
        ExtendedToolbarButton extendedToolbarButton;
        Object tag = null;
        if (view != null) {
            tag = view.getTag();
        }
        if ((tag instanceof C1806206vZ) && (c1806206vZ = (C1806206vZ) tag) != null && (extendedToolbarButton = c1806206vZ.a) != null && Intrinsics.areEqual(extendedToolbarButton.LJFF(), "PREDICTOR_GUESS") && isLandscapeScaleEnable()) {
            this.mBlockLandscapeScale = true;
        }
        super.onClick(view);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AbsAudienceToolbarButtonMoreDialog absAudienceToolbarButtonMoreDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(absAudienceToolbarButtonMoreDialog);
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

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog
    public void onViewCreated(View view) {
        DataCenter mDataCenter;
        DataCenter mDataCenter2 = getMDataCenter();
        if ((mDataCenter2 != null && DataCenterExtensionsKt.isMergeVSRoom(mDataCenter2) && LIVE_ENABLE_VS_PLAYER_SCALE.INSTANCE.getValue().booleanValue()) || ((mDataCenter = getMDataCenter()) != null && !DataCenterExtensionsKt.isMergeVSRoom(mDataCenter) && C1646530sq8.LIZ.getValue().LJIIJ())) {
            MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = MatchRoomLandScapeAnimUtil.LIZ;
            String str = this.TAG;
            matchRoomLandScapeAnimUtil.getClass();
            MatchRoomLandScapeAnimUtil.LJIJI(str, this, -1);
        }
        super.onViewCreated(view);
    }

    public static void com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AudienceLandTopToolbarMoreDialog audienceLandTopToolbarMoreDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(audienceLandTopToolbarMoreDialog, view);
        } else {
            OperateMonitor.onClick(view, audienceLandTopToolbarMoreDialog.getClass().getName());
            com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(audienceLandTopToolbarMoreDialog, view);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog
    public void afterItemClick(ExtendedToolbarButton config, C078W behavior) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        C1806106vY.LIZ.LIZIZ(config.LJFF());
        C1673506aA.LIZLLL().LIZLLL(ToolbarButton.MORE, new C07BA(false));
        if (!(behavior instanceof C1771906q2)) {
            dismiss();
        }
    }

    public static void com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AudienceLandTopToolbarMoreDialog audienceLandTopToolbarMoreDialog, View view) {
        String simpleName;
        audienceLandTopToolbarMoreDialog.com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(audienceLandTopToolbarMoreDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.AudienceLandTopToolbarMoreDialog", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AudienceLandTopToolbarMoreDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AbsAudienceToolbarButtonMoreDialog, X.InterfaceC1824506yW
    public View createItemView(ViewGroup parentView, float f, InterfaceC1822606yD interfaceC1822606yD) throws Throwable {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d4278, parentView, false);
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(10);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        LayoutParamExtensionsKt.LJIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, iLJIIJ);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
