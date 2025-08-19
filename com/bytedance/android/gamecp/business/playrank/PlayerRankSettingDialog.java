package com.bytedance.android.gamecp.business.playrank;

import X.AbstractC19782212Lh;
import X.AnonymousClass1208;
import X.C05DN;
import X.C0WPH;
import X.C0WPI;
import X.C0XNL;
import X.C1254790ieI;
import X.C1618880s7X;
import X.C1865307Ce;
import X.C19552811Vb;
import X.C19704211wL;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS107S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.facebook.drawee.view.GenericDraweeView;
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
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PlayerRankSettingDialog extends BaseGamePromoteDialogV2 {
    public final C0WPI callback;
    public TextView contentTv;
    public final String from;

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int getLayoutId() {
        return R.layout.__res_0x7f0d1418;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public Integer getBackgroundId() {
        return Integer.valueOf(R.drawable.__res_0x7f0858de);
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int[] initDialogSize() {
        return new int[]{-1, C826900WPd.LIZIZ(364.0f), C826900WPd.LIZIZ(393.0f), -2};
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2, com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        String str;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        String from = this.from;
        Intrinsics.checkNotNullParameter(from, "from");
        Pair[] pairArr = new Pair[1];
        if (Intrinsics.areEqual(from, "live_prop")) {
            str = "prop";
        } else {
            str = "game";
        }
        pairArr[0] = TuplesKt.to("page_type", str);
        C19552811Vb.LJI("livesdk_game_promote_user_gammer_rank_join_confirm_show", new String[]{"Room", "PageSourceLog"}, MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initView() {
        String strLJIIJ;
        this.contentTv = (TextView) findViewById(R.id.tv_content);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        String str = C19704211wL.LIZ;
        sb.append(str);
        sb.append("/obj/live-android/ttlive_game_promote_player_rank_bg.png");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(str);
        sb2.append("/obj/live-android/ttlive_game_promote_player_rank_icon.png");
        String strRelease2 = StringBuilderCache.release(sb2);
        GenericDraweeView genericDraweeView = (GenericDraweeView) findViewById(R.id.b1);
        ImageModel imageModel = new ImageModel();
        imageModel.setUrls(CollectionsKt__CollectionsKt.arrayListOf(strRelease));
        C1618880s7X.LIZIZ(genericDraweeView, imageModel);
        GenericDraweeView genericDraweeView2 = (GenericDraweeView) findViewById(R.id.iv_icon);
        ImageModel imageModel2 = new ImageModel();
        imageModel2.setUrls(CollectionsKt__CollectionsKt.arrayListOf(strRelease2));
        C1618880s7X.LIZIZ(genericDraweeView2, imageModel2);
        if (Intrinsics.areEqual(this.from, "live_prop")) {
            strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1198ad);
        } else {
            strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1198ac);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strLJIIJ);
        String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f1198a4);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getString(...)");
        C0WPH.LIZ(spannableStringBuilder, strLJIIJ2, new C05DN(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"), new ALambdaS851S0100000_20(this, 17)));
        spannableStringBuilder.append((CharSequence) C826900WPd.LJIIJ(R.string.__res_0x7f1198aa));
        TextView textView = this.contentTv;
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        TextView textView2 = this.contentTv;
        if (textView2 != null) {
            textView2.setText(spannableStringBuilder);
        }
        View viewFindViewById = findViewById(R.id.tv_confirm);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new View.OnClickListener() { // from class: com.bytedance.android.gamecp.business.playrank.PlayerRankSettingDialog.initView.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass4.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass4 anonymousClass4, View view) {
                    Observable<AbstractC19782212Lh<Object>> downloadPlayerRankStatus;
                    String simpleName;
                    Observable<AbstractC19782212Lh<Object>> observableObserveOn;
                    Disposable disposableSubscribe;
                    if (Intrinsics.areEqual(PlayerRankSettingDialog.this.from, "live_prop")) {
                        Lazy lazy = LiveBroadcastBaseClient.LIZ;
                        downloadPlayerRankStatus = ((GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class)).setPropPlayerRankStatus(2, 0);
                    } else {
                        Lazy lazy2 = LiveBroadcastBaseClient.LIZ;
                        downloadPlayerRankStatus = ((GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class)).setDownloadPlayerRankStatus(2, 0);
                    }
                    if (downloadPlayerRankStatus != null && (observableObserveOn = downloadPlayerRankStatus.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(PlayerRankSettingDialog.this, 29), 5), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(11), 5))) != null) {
                        AnonymousClass1208.LIZ(disposableSubscribe, PlayerRankSettingDialog.this.getMCompositeDisposable());
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(System.currentTimeMillis());
                            sb3.append(",2,");
                            sb3.append(anonymousClass4.toString());
                            sb3.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb3.append(simpleName);
                            sb3.append(',');
                            sb3.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb3.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.playrank.PlayerRankSettingDialog$initView$4", "com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDialog$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View viewFindViewById2 = findViewById(R.id.tv_cancel);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 113));
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        super.show();
        DialogLancet.injectIfEnable(baseGamePromoteDialogV2);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseGamePromoteDialogV2);
        C1254790ieI.LIZ(baseGamePromoteDialogV2);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        Intrinsics.checkNotNull(baseGamePromoteDialogV2, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseGamePromoteDialogV2);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseGamePromoteDialogV2);
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseGamePromoteDialogV2);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseGamePromoteDialogV2);
        } else {
            ModalEventMonitor.record(3, baseGamePromoteDialogV2.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseGamePromoteDialogV2);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseGamePromoteDialogV2);
        if (baseGamePromoteDialogV2 instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseGamePromoteDialogV2 instanceof BottomSheetDialog) || (baseGamePromoteDialogV2 instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseGamePromoteDialogV2.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseGamePromoteDialogV2, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseGamePromoteDialogV2);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseGamePromoteDialogV2 baseGamePromoteDialogV2) {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseGamePromoteDialogV2);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseGamePromoteDialogV2 instanceof Dialog) && baseGamePromoteDialogV2 != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseGamePromoteDialogV2);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseGamePromoteDialogV2 instanceof Dialog) && baseGamePromoteDialogV2 != null) {
                c2252541CzJ.LJIIIIZZ(baseGamePromoteDialogV2);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseGamePromoteDialogV2 instanceof Dialog) && baseGamePromoteDialogV2 != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseGamePromoteDialogV2);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseGamePromoteDialogV2 instanceof Dialog) && baseGamePromoteDialogV2 != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseGamePromoteDialogV2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerRankSettingDialog(Context context, String from, C0WPI c0wpi) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        this.from = from;
        this.callback = c0wpi;
    }
}
