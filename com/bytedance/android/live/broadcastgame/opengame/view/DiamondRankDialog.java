package com.bytedance.android.live.broadcastgame.opengame.view;

import X.C07IB;
import X.C0XF0;
import X.C1254790ieI;
import X.C1428370nAG;
import X.C1458540nwv;
import X.C1458570nwy;
import X.C1458580nwz;
import X.C1459330nyC;
import X.C1463530o4y;
import X.C1475750oOg;
import X.C1505605oB;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C782420Uft;
import X.C849740XEz;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import Y.ASListenerS3S0100000_7;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcastgame.opengame.network.AnchorGameNetApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.utils.KtExtensionKt;
import com.bytedance.android.live.core.utils.CountDisplayUtil;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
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
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class DiamondRankDialog extends CommonBottomDialog {
    public final /* synthetic */ C1428370nAG $$delegate_0;
    public C849740XEz adapter;
    public final String appId;
    public final C1463530o4y gameItem;
    public final boolean isInLandScape;
    public final PanelType panelType;
    public final long roomId;

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.LIZ(disposable);
    }

    public void dispose() {
        this.$$delegate_0.LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3966;
    }

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.$$delegate_0.LIZJ(d);
    }

    public final void fetchRankList() {
        doLoadData();
    }

    public final String getAppId() {
        return this.appId;
    }

    public final C1463530o4y getGameItem() {
        return this.gameItem;
    }

    public final PanelType getPanelType() {
        return this.panelType;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final boolean isInLandScape() {
        return this.isInLandScape;
    }

    public final void reloadData() {
        doLoadData();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        dispose();
    }

    public final C849740XEz getAdapter() {
        C849740XEz c849740XEz = this.adapter;
        if (c849740XEz != null) {
            return c849740XEz;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1459330nyC.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        autoDispose(KtExtensionKt.LIZIZ(RxUtilKt.LJ(observableLIZIZ), new ALambdaS914S0100000_30(this, 660)));
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_DiamondRankDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void doLoadData() {
        findViewById(R.id.vdi).setVisibility(8);
        findViewById(R.id.uje).setVisibility(0);
        ((LoadingStatusView) findViewById(R.id.uje)).LIZLLL();
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        Observable observableZip = Observable.zip(((AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class)).getTotalDiamonds(this.appId, this.roomId), ((AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class)).getDiamondRankList(this.appId, this.roomId), new BiFunction() { // from class: X.0nwu
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [T, X.0nwt] */
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                C1430760nE7 t1 = (C1430760nE7) obj;
                C1430760nE7 t2 = (C1430760nE7) obj2;
                Intrinsics.checkNotNullParameter(t1, "t1");
                Intrinsics.checkNotNullParameter(t2, "t2");
                C1430760nE7 c1430760nE7 = new C1430760nE7();
                T data = t1.data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                T data2 = t2.data;
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                c1430760nE7.data = new C1458520nwt((C1475750oOg) data, (C1458550nww) data2);
                return c1430760nE7;
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
        RxUtilKt.LJ(observableZip).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 658), 301), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 659), 301));
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_DiamondRankDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_DiamondRankDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_DiamondRankDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonBottomDialog);
        C1254790ieI.LIZ(commonBottomDialog);
    }

    public final void setAdapter(C849740XEz c849740XEz) {
        Intrinsics.checkNotNullParameter(c849740XEz, "<set-?>");
        this.adapter = c849740XEz;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_DiamondRankDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonBottomDialog commonBottomDialog) {
        Intrinsics.checkNotNull(commonBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_DiamondRankDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_DiamondRankDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonBottomDialog commonBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_DiamondRankDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_DiamondRankDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.isInLandScape && z) {
            C1505605oB.LIZJ(getWindow());
        }
    }

    public final void setHeight(PanelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.s6f), new FrameLayout.LayoutParams(-1, type.getHeight()));
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_DiamondRankDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_DiamondRankDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonBottomDialog);
        if (commonBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((commonBottomDialog instanceof BottomSheetDialog) || (commonBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (commonBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(commonBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_DiamondRankDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_DiamondRankDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(commonBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(commonBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(commonBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(commonBottomDialog));
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        GradientDrawable gradientDrawable;
        WindowManager.LayoutParams attributes;
        WindowManager.LayoutParams attributes2;
        super.onCreate(bundle);
        setHeight(this.panelType);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.u_j_res_0x7f0a8bba), new ACListenerS40S0100000_2(this, 282));
        ((RecyclerView) findViewById(R.id.vdi)).setLayoutManager(new SSLinearLayoutManager(getContext()));
        setAdapter(new C849740XEz());
        getAdapter().LLLLJI(C1458580nwz.class, new C0XF0<C1458580nwz, C1458570nwy>() { // from class: X.0nwx
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3965, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1458570nwy(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1458580nwz c1458580nwz) {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                C1458570nwy holder = (C1458570nwy) viewHolder;
                C1458580nwz item = c1458580nwz;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                int adapterPosition = holder.getAdapterPosition();
                holder.a.setText(String.valueOf(adapterPosition));
                TextView textView = holder.a;
                if (adapterPosition != 1) {
                    if (adapterPosition != 2) {
                        if (adapterPosition != 3) {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff");
                        } else {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3AF00");
                        }
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF6421");
                    }
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF2935");
                }
                textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                HSImageView hSImageView = holder.b;
                String str = item.LIZJ;
                ImageUtil.LJIIL(hSImageView, new ImageModel(str, CollectionsKt__CollectionsKt.mutableListOf(str)));
                holder.c.setText(item.LIZIZ);
                TextView textView2 = holder.d;
                String douyinChineseDisplayCount = CountDisplayUtil.getDouyinChineseDisplayCount(item.LIZLLL);
                Intrinsics.checkNotNullExpressionValue(douyinChineseDisplayCount, "getDouyinChineseDisplayCount(...)");
                textView2.setText(douyinChineseDisplayCount);
            }
        });
        getAdapter().LLLLJI(C1475750oOg.class, new C0XF0<C1475750oOg, C782420Uft>() { // from class: X.0Uus
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1475750oOg c1475750oOg) {
                C782420Uft holder = (C782420Uft) viewHolder;
                C1475750oOg item = c1475750oOg;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                TextView textView = holder.a;
                String douyinChineseDisplayCount = CountDisplayUtil.getDouyinChineseDisplayCount(item.LIZ);
                Intrinsics.checkNotNullExpressionValue(douyinChineseDisplayCount, "getDouyinChineseDisplayCount(...)");
                textView.setText(douyinChineseDisplayCount);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3969, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C782420Uft(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        });
        ((RecyclerView) findViewById(R.id.vdi)).setAdapter(getAdapter());
        ((RecyclerView) findViewById(R.id.vdi)).addOnScrollListener(new ASListenerS3S0100000_7(this, 3));
        OfflineImageUtils offlineImageUtils = OfflineImageUtils.INSTANCE;
        offlineImageUtils.loadImage((HSImageView) findViewById(R.id.bxr), "/broadcastgame/ttlive_bg_open_panel.png");
        if (this.isInLandScape) {
            Window window = getWindow();
            if (window != null) {
                window.setGravity(5);
            }
            Window window2 = getWindow();
            if (window2 != null && (attributes2 = window2.getAttributes()) != null) {
                attributes2.width = C1621630sBy.LIZJ(395.0f);
            }
            Window window3 = getWindow();
            if (window3 != null && (attributes = window3.getAttributes()) != null) {
                attributes.type = 1000;
            }
            View viewFindViewById = findViewById(R.id.s6f);
            if (viewFindViewById != null) {
                Drawable background = viewFindViewById.getBackground();
                if (background instanceof GradientDrawable) {
                    gradientDrawable = (GradientDrawable) background;
                } else {
                    gradientDrawable = null;
                }
                float fLIZIZ = C1621630sBy.LIZIZ(12.0f);
                if (gradientDrawable != null) {
                    gradientDrawable.setCornerRadii(new float[]{fLIZIZ, fLIZIZ, 0.0f, 0.0f, 0.0f, 0.0f, fLIZIZ, fLIZIZ});
                }
                LayoutParamExtensionsKt.LJIIJ(viewFindViewById, C1621630sBy.LJIILL(getContext()).heightPixels);
            }
            C1505605oB.LIZJ(getWindow());
            offlineImageUtils.loadImage((HSImageView) findViewById(R.id.bxr), "/broadcastgame/ttlive_bg_game_anchor_consumer_list.png");
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3967, (ViewGroup) null);
        View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3968, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.x73);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 283));
        LoadingStatusView loadingStatusView = (LoadingStatusView) findViewById(R.id.uje);
        C07IB c07ib = new C07IB(getContext());
        c07ib.LIZIZ = new DouyinLoadingLayout(getContext());
        c07ib.LIZJ = viewInflate;
        c07ib.LIZLLL = viewInflate2;
        loadingStatusView.setBuilder(c07ib);
        fetchRankList();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiamondRankDialog(Context context, String appId, long j, C1463530o4y c1463530o4y, PanelType panelType, boolean z) {
        super(context, z, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        this.$$delegate_0 = new C1428370nAG();
        this.appId = appId;
        this.roomId = j;
        this.gameItem = c1463530o4y;
        this.panelType = panelType;
        this.isInLandScape = z;
    }
}
