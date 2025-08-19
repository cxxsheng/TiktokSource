package com.bytedance.android.live.broadcastgame.opengame.view;

import X.C07IB;
import X.C0XF0;
import X.C1248504no;
import X.C1254790ieI;
import X.C1389905Pi;
import X.C1428370nAG;
import X.C1459330nyC;
import X.C1505605oB;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C849740XEz;
import X.InterfaceC1458490nwq;
import Y.ACListenerS16S0200000_2;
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
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.utils.KtExtensionKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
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
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class RewardMsgCenterDialog extends CommonBottomDialog {
    public final /* synthetic */ C1428370nAG $$delegate_0;
    public C849740XEz adapter;
    public final boolean isInLandScape;
    public final InterfaceC1458490nwq msgQueue;
    public final PanelType panelType;

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.LIZ(disposable);
    }

    public void dispose() {
        this.$$delegate_0.LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a8a;
    }

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.$$delegate_0.LIZJ(d);
    }

    public final void fetchData() {
        doLoadData();
    }

    public final InterfaceC1458490nwq getMsgQueue() {
        return this.msgQueue;
    }

    public final PanelType getPanelType() {
        return this.panelType;
    }

    public final boolean isInLandScape() {
        return this.isInLandScape;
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
        autoDispose(KtExtensionKt.LIZIZ(RxUtilKt.LJ(observableLIZIZ), new ALambdaS914S0100000_30(this, 671)));
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_RewardMsgCenterDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void doLoadData() {
        if (this.msgQueue == null) {
            findViewById(R.id.vdi).setVisibility(8);
            findViewById(R.id.uje).setVisibility(0);
            ((LoadingStatusView) findViewById(R.id.uje)).LIZIZ();
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.msgQueue.getAll());
            getAdapter().setItems(arrayList);
            getAdapter().notifyDataSetChanged();
            findViewById(R.id.vdi).setVisibility(0);
            findViewById(R.id.uje).setVisibility(8);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_RewardMsgCenterDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_RewardMsgCenterDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_RewardMsgCenterDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonBottomDialog);
        C1254790ieI.LIZ(commonBottomDialog);
    }

    public final void setAdapter(C849740XEz c849740XEz) {
        Intrinsics.checkNotNullParameter(c849740XEz, "<set-?>");
        this.adapter = c849740XEz;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_RewardMsgCenterDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonBottomDialog commonBottomDialog) {
        Intrinsics.checkNotNull(commonBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_RewardMsgCenterDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_RewardMsgCenterDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonBottomDialog commonBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_RewardMsgCenterDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_RewardMsgCenterDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        }
    }

    public final void setHeight(PanelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.v8j), new FrameLayout.LayoutParams(-1, type.getHeight()));
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_RewardMsgCenterDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_RewardMsgCenterDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonBottomDialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_RewardMsgCenterDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_view_RewardMsgCenterDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonBottomDialog);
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
        super.onCreate(bundle);
        setHeight(this.panelType);
        ((RecyclerView) findViewById(R.id.vdi)).setLayoutManager(new SSLinearLayoutManager(getContext()));
        setAdapter(new C849740XEz());
        C849740XEz adapter = getAdapter();
        final ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 419);
        adapter.LLLLJI(C1389905Pi.class, new C0XF0<C1389905Pi, C1248504no>(aLambdaS861S0100000_30) { // from class: X.05Pg
            public final Function0<Unit> b;

            {
                Intrinsics.checkNotNullParameter(aLambdaS861S0100000_30, "onClick");
                this.b = aLambdaS861S0100000_30;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3ff5, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1248504no(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1389905Pi c1389905Pi) {
                String strSubstring;
                C1248504no holder = (C1248504no) viewHolder;
                C1389905Pi item = c1389905Pi;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.b.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119903, item.LJFF, Integer.valueOf(item.LJ), LiveCoinConfigUtils.INSTANCE.getCurrencyDesc(), Integer.valueOf(item.LIZLLL)));
                TextView textView = holder.c;
                try {
                    String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(item.LJI));
                    Intrinsics.checkNotNull(str);
                    strSubstring = str.substring(11, 16);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.mes.ope115", "forda", "java/lang/Exception", ProfileManager.VERSION);
                    strSubstring = "";
                }
                textView.setText(strSubstring);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(item, holder, 72));
            }
        });
        ((RecyclerView) findViewById(R.id.vdi)).setAdapter(getAdapter());
        if (this.isInLandScape) {
            Window window = getWindow();
            if (window != null && (attributes = window.getAttributes()) != null) {
                attributes.width = C1621630sBy.LIZJ(395.0f);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setGravity(5);
            }
            View viewFindViewById = findViewById(R.id.v8j);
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
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3967, (ViewGroup) null);
        View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3968, (ViewGroup) null);
        LoadingStatusView loadingStatusView = (LoadingStatusView) findViewById(R.id.uje);
        C07IB c07ib = new C07IB(getContext());
        c07ib.LIZIZ = new DouyinLoadingLayout(getContext());
        c07ib.LIZJ = viewInflate;
        c07ib.LIZLLL = viewInflate2;
        loadingStatusView.setBuilder(c07ib);
        fetchData();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardMsgCenterDialog(Context context, InterfaceC1458490nwq interfaceC1458490nwq, PanelType panelType, boolean z) {
        super(context, z, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        this.$$delegate_0 = new C1428370nAG();
        this.msgQueue = interfaceC1458490nwq;
        this.panelType = panelType;
        this.isInLandScape = z;
    }
}
