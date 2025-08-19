package com.bytedance.android.live.broadcastgame.xplay;

import X.C06SV;
import X.C1254790ieI;
import X.C1358205Dd;
import X.C1358405Df;
import X.C1428370nAG;
import X.C1459330nyC;
import X.C1461820o2D;
import X.C1461840o2F;
import X.C1462070o2c;
import X.C1464310o6E;
import X.C1464610o6i;
import X.C1467060oAf;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1358105Dc;
import X.InterfaceC644650PAe;
import Y.ACListenerS257S0200000_30;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS67S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.opengame.utils.KtExtensionKt;
import com.bytedance.android.live.broadcastgame.xplay.XplayMoreDialog;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class XplayMoreDialog extends CommonStandardBottomDialog {
    public final /* synthetic */ C1428370nAG $$delegate_0;
    public boolean introCardEnable;
    public final InterfaceC1358105Dc itemClickListener;
    public C1358205Dd mAdapter;
    public final C1464610o6i newEnv;
    public final Function0<Unit> quit;
    public boolean recordShowIntroCard;
    public final C1461840o2F xplayInternalContext;

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.LIZ(disposable);
    }

    public void dispose() {
        this.$$delegate_0.LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d43bb;
    }

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.$$delegate_0.LIZJ(d);
    }

    public final Function0<Unit> getQuit() {
        return this.quit;
    }

    private final InterfaceC1358105Dc getItemClickListener() {
        return new InterfaceC1358105Dc() { // from class: X.0o2C
            @Override // X.InterfaceC1358105Dc
            public final void LIZ(XplayMoreDialog pluginMoreDialog, View view) {
                Intrinsics.checkNotNullParameter(pluginMoreDialog, "pluginMoreDialog");
                Intrinsics.checkNotNullParameter(view, "view");
                LiveDialog.Builder builder = new LiveDialog.Builder(this.LIZ.newEnv.LIZ, 4);
                builder.LJFF(R.string.__res_0x7f11b3dd);
                builder.LIZIZ(1, R.string.__res_0x7f11a859, new DialogInterface.OnClickListener() { // from class: X.0o2E
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                builder.LIZIZ(0, R.string.__res_0x7f11a85a, new ACListenerS257S0200000_30(this.LIZ, pluginMoreDialog, 12));
                builder.LIZLLL(0, true);
                builder.LJII();
                C1464610o6i c1464610o6i = this.LIZ.newEnv;
                C1460720o0R.LJFF(0L, c1464610o6i.LJII.LIZJ, "退出功能", "barrage", Boolean.valueOf(c1464610o6i.LIZLLL), this.LIZ.newEnv.LJII.LIZIZ);
                XplayMoreDialog xplayMoreDialog = this.LIZ;
                C1464310o6E c1464310o6E = xplayMoreDialog.newEnv.LJII;
                String str = c1464310o6E.LIZIZ;
                String str2 = c1464310o6E.LIZJ;
                String string = xplayMoreDialog.getContext().getString(R.string.__res_0x7f11b3e7);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C1462070o2c.LIZ(str, str2, string);
            }

            @Override // X.InterfaceC1358105Dc
            public final void LIZIZ(CommonStandardBottomDialog pluginMoreDialog, View view, C1358405Df item) {
                Intrinsics.checkNotNullParameter(pluginMoreDialog, "pluginMoreDialog");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(item, "item");
                C1464610o6i c1464610o6i = this.LIZ.newEnv;
                C1460720o0R.LJFF(0L, c1464610o6i.LJII.LIZJ, item.LIZIZ, "barrage", Boolean.valueOf(c1464610o6i.LIZLLL), this.LIZ.newEnv.LJII.LIZIZ);
                switch (item.LIZ) {
                    case 13:
                    case 14:
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1 = this.LIZ.xplayInternalContext.al1();
                        boolean z = true;
                        if (this.LIZ.xplayInternalContext.al1().getValue().booleanValue()) {
                            z = false;
                        }
                        interfaceC1162204ZtAl1.setValue(Boolean.valueOf(z));
                        this.LIZ.reportAnchorFunctionPageClick(C1462070o2c.LIZ, item);
                        pluginMoreDialog.dismiss();
                        break;
                    case 15:
                        C1461840o2F c1461840o2F = this.LIZ.xplayInternalContext;
                        ((InterfaceC1616790s4A) c1461840o2F.f.LIZ(c1461840o2F, C1461840o2F.j[4])).LIZ(Unit.INSTANCE);
                        this.LIZ.reportAnchorFunctionPageClick(C1462070o2c.LIZ, item);
                        pluginMoreDialog.dismiss();
                        break;
                    case 16:
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1 = this.LIZ.xplayInternalContext.bl1();
                        Boolean bool = Boolean.TRUE;
                        interfaceC1162204ZtBl1.setValue(bool);
                        pluginMoreDialog.dismiss();
                        this.LIZ.reportAnchorFunctionPageClick(C1462070o2c.LIZ, item);
                        C0QFP.f.getClass();
                        C0QFP c0qfpLIZ = C0QFO.LIZ();
                        if (c0qfpLIZ != null) {
                            c0qfpLIZ.Zk1().setValue(bool);
                        }
                        ToastUtil.centerToast("悬浮窗已开启");
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl12 = this.LIZ.xplayInternalContext.bl1();
                        Boolean bool2 = Boolean.FALSE;
                        interfaceC1162204ZtBl12.setValue(bool2);
                        pluginMoreDialog.dismiss();
                        this.LIZ.reportAnchorFunctionPageClick(C1462070o2c.LIZ, item);
                        C0QFP.f.getClass();
                        C0QFP c0qfpLIZ2 = C0QFO.LIZ();
                        if (c0qfpLIZ2 != null) {
                            c0qfpLIZ2.Zk1().setValue(bool2);
                        }
                        ToastUtil.centerToast("悬浮窗已关闭，恢复直播间展示");
                        break;
                }
            }
        };
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        dispose();
    }

    public final C1464310o6E getXplayGameItem() {
        return this.newEnv.LJII;
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        if (needShowClearScreen()) {
            updateClearScreenState();
        }
    }

    private final boolean needShowKeyBoardIcon() {
        C1464610o6i c1464610o6i = this.newEnv;
        if (!c1464610o6i.LIZLLL) {
            return false;
        }
        C1464310o6E c1464310o6E = c1464610o6i.LJII;
        PublishSubject<Unit> publishSubject = C1467060oAf.LIZ;
        if (c1464310o6E == null || c1464310o6E.LJIIJJI == null) {
            return false;
        }
        return true;
    }

    private final boolean isFloatWindowSupported() {
        IInteractService iInteractService;
        Integer numValueOf;
        if (this.xplayInternalContext.Zk1().getValue() == XplayScene.Video) {
            return true;
        }
        if (this.xplayInternalContext.Zk1().getValue() == XplayScene.TalkRoom && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (numValueOf = Integer.valueOf(iInteractService.getCurrentUiLayout())) != null) {
            if (numValueOf.intValue() == 15) {
                return true;
            }
            numValueOf.intValue();
        }
        return false;
    }

    private final boolean needShowCaptureIcon() {
        IInteractService iInteractService;
        if ((this.xplayInternalContext.Zk1().getValue() != XplayScene.TalkRoom || ((iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && iInteractService.getCurrentUiLayout() == 15)) && this.newEnv.LIZLLL && C1461820o2D.LIZ.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    private final boolean needShowClearScreen() {
        IInteractService iInteractService;
        Integer numValueOf;
        if ((this.xplayInternalContext.Zk1().getValue() == XplayScene.TalkRoom && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (numValueOf = Integer.valueOf(iInteractService.getCurrentUiLayout())) != null && numValueOf.intValue() == 16) || !this.newEnv.LIZLLL || isFloatWindowSupported()) {
            return false;
        }
        return true;
    }

    public void initRv() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.cj2);
        if (recyclerView != null) {
            C1358205Dd dialogAdapter = getDialogAdapter(this, getItemList$default(this, false, false, 1, null));
            this.mAdapter = dialogAdapter;
            recyclerView.setAdapter(dialogAdapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            final int iLIZ = (int) C06SV.LIZ(recyclerView.getContext(), 26.0f);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iLIZ) { // from class: X.05UJ
                public final int a;

                {
                    this.a = iLIZ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildLayoutPosition(view) != 0) {
                        outRect.left = this.a;
                    }
                }
            });
        }
    }

    public final void traceQuit() {
        IInteractService iInteractService;
        InterfaceC644650PAe linkMicGameTraceUtils;
        C1464610o6i c1464610o6i = this.newEnv;
        if (c1464610o6i.LIZLLL && c1464610o6i.LJFF == XplayScene.TalkRoom && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (linkMicGameTraceUtils = iInteractService.getLinkMicGameTraceUtils()) != null) {
            linkMicGameTraceUtils.LIZ(0, "onClickDanmuQuitButton", "", true);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, android.app.Dialog
    public void show() {
        C1358205Dd c1358205Dd = this.mAdapter;
        if (c1358205Dd != null) {
            List<C1358405Df> newList = getItemList(this.introCardEnable, this.recordShowIntroCard);
            Intrinsics.checkNotNullParameter(newList, "newList");
            c1358205Dd.b.clear();
            c1358205Dd.b.addAll(newList);
            c1358205Dd.notifyDataSetChanged();
        }
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1459330nyC.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        autoDispose(KtExtensionKt.LIZIZ(RxUtilKt.LJ(observableLIZIZ), new ALambdaS914S0100000_30(this, 718)));
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateClearScreenState() {
        /*
            r4 = this;
            X.0QFO r0 = X.C0QFP.f
            r0.getClass()
            X.0QFP r0 = X.C0QFO.LIZ()
            if (r0 == 0) goto L56
            X.04Zt r0 = r0.Zk1()
            if (r0 == 0) goto L56
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            if (r0 != r1) goto L56
        L1e:
            r3 = 2131369258(0x7f0a1d2a, float:1.835849E38)
            r2 = 2131369259(0x7f0a1d2b, float:1.8358491E38)
            r0 = 2131369257(0x7f0a1d29, float:1.8358487E38)
            if (r1 == 0) goto L58
            android.view.View r1 = r4.findViewById(r0)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r0 = 2131257826(0x7f0869e2, float:1.8132478E38)
            com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIIJJI(r1, r0)
            android.view.View r1 = r4.findViewById(r2)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0 = 2131859040(0x7f119660, float:1.9351885E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
            android.view.View r1 = r4.findViewById(r3)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0 = 2131859042(0x7f119662, float:1.935189E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
            return
        L56:
            r1 = 0
            goto L1e
        L58:
            android.view.View r1 = r4.findViewById(r0)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r0 = 2131257824(0x7f0869e0, float:1.8132474E38)
            com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIIJJI(r1, r0)
            android.view.View r1 = r4.findViewById(r2)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0 = 2131858321(0x7f119391, float:1.9350427E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
            android.view.View r1 = r4.findViewById(r3)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0 = 2131858324(0x7f119394, float:1.9350433E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.xplay.XplayMoreDialog.updateClearScreenState():void");
    }

    private final String getClickPosition(C1358405Df c1358405Df) {
        return c1358405Df.LIZIZ;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonStandardBottomDialog);
        C1254790ieI.LIZ(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(CommonStandardBottomDialog commonStandardBottomDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(commonStandardBottomDialog);
        }
        super.onStart();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        Intrinsics.checkNotNull(commonStandardBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonStandardBottomDialog commonStandardBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonStandardBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonStandardBottomDialog);
        if (commonStandardBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((commonStandardBottomDialog instanceof BottomSheetDialog) || (commonStandardBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (commonStandardBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(commonStandardBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_xplay_XplayMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonStandardBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(commonStandardBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(commonStandardBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(commonStandardBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(commonStandardBottomDialog));
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initRv();
        UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.h1k));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.h1k), new ACListenerS40S0100000_2(this, 299));
        ((TextView) findViewById(R.id.ob2)).setText(this.newEnv.LJII.LIZJ);
        String str = this.newEnv.LJII.LJ;
        GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) ((DraweeView) findViewById(R.id.icon)).getHierarchy();
        ((SimpleDraweeView) findViewById(R.id.icon)).setActualImageResource(R.color.__res_0x7f06214f);
        genericDraweeHierarchy.setPlaceholderImage(R.color.__res_0x7f06214f);
        genericDraweeHierarchy.setFailureImage(R.color.__res_0x7f06214f);
        ((DraweeView) findViewById(R.id.icon)).setHierarchy(genericDraweeHierarchy);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.title_bar), new ACListenerS43S0100000_6(this, 97));
        if (str.length() > 0) {
            DraweeView draweeView = (DraweeView) findViewById(R.id.icon);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setUri(Uri.parse(str));
            draweeView.setController(pipelineDraweeControllerBuilder.build());
        }
        if (getXplayGameItem().LJIILIIL.length() > 0) {
            findViewById(R.id.ti6).setVisibility(0);
            ((TextView) findViewById(R.id.ti7)).setText(getXplayGameItem().LJIILIIL);
        }
        if (needShowClearScreen()) {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.du9));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.du9), new ACListenerS67S0100000_30(this, 13));
        } else {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.du9));
        }
    }

    public C1358205Dd getDialogAdapter(XplayMoreDialog dialog, List<C1358405Df> items) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(items, "items");
        return new C1358205Dd(this, items);
    }

    public final void reportAnchorFunctionPageClick(C1462070o2c c1462070o2c, C1358405Df c1358405Df) {
        String str = getXplayGameItem().LIZIZ;
        String str2 = getXplayGameItem().LIZJ;
        String clickPosition = getClickPosition(c1358405Df);
        c1462070o2c.getClass();
        C1462070o2c.LIZ(str, str2, clickPosition);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<X.C1358405Df> getItemList(boolean r7, boolean r8) {
        /*
            r6 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            boolean r0 = r6.isFloatWindowSupported()
            if (r0 == 0) goto L4a
            X.0QFO r0 = X.C0QFP.f
            r0.getClass()
            X.0QFP r0 = X.C0QFO.LIZ()
            if (r0 == 0) goto Lbb
            X.04Zt r0 = r0.Zk1()
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            r0 = 1
            if (r1 != r0) goto Lbb
        L29:
            java.lang.String r2 = "getString(...)"
            if (r0 == 0) goto L9d
            X.05Df r4 = new X.05Df
            android.content.Context r1 = r6.getContext()
            r0 = 2131866596(0x7f11b3e4, float:1.936721E38)
            java.lang.String r3 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            X.05Dc r2 = r6.itemClickListener
            r1 = 17
            r0 = 2131260220(0x7f08733c, float:1.8137334E38)
            r4.<init>(r1, r3, r0, r2)
            r5.add(r4)
        L4a:
            boolean r0 = r6.needShowCaptureIcon()
            if (r0 == 0) goto L73
            X.0o2F r0 = r6.xplayInternalContext
            X.04Zt r0 = r0.al1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L8b
            X.05Df r4 = new X.05Df
            X.05Dc r3 = r6.itemClickListener
            r2 = 14
            java.lang.String r1 = "关闭摄像头"
            r0 = 2131257825(0x7f0869e1, float:1.8132476E38)
            r4.<init>(r2, r1, r0, r3)
            r5.add(r4)
        L73:
            boolean r0 = r6.needShowKeyBoardIcon()
            if (r0 == 0) goto L8a
            X.05Df r4 = new X.05Df
            X.05Dc r3 = r6.itemClickListener
            r2 = 15
            java.lang.String r1 = "玩法键盘"
            r0 = 2131257828(0x7f0869e4, float:1.8132482E38)
            r4.<init>(r2, r1, r0, r3)
            r5.add(r4)
        L8a:
            return r5
        L8b:
            X.05Df r4 = new X.05Df
            X.05Dc r3 = r6.itemClickListener
            r2 = 13
            java.lang.String r1 = "打开摄像头"
            r0 = 2131257829(0x7f0869e5, float:1.8132484E38)
            r4.<init>(r2, r1, r0, r3)
            r5.add(r4)
            goto L73
        L9d:
            X.05Df r4 = new X.05Df
            android.content.Context r1 = r6.getContext()
            r0 = 2131866598(0x7f11b3e6, float:1.9367215E38)
            java.lang.String r3 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            X.05Dc r2 = r6.itemClickListener
            r1 = 16
            r0 = 2131260222(0x7f08733e, float:1.8137338E38)
            r4.<init>(r1, r3, r0, r2)
            r5.add(r4)
            goto L4a
        Lbb:
            r0 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.xplay.XplayMoreDialog.getItemList(boolean, boolean):java.util.List");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XplayMoreDialog(Context context, C1464610o6i newEnv, C1461840o2F xplayInternalContext, Function0<Unit> quit) {
        super(context, false, true, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayInternalContext, "xplayInternalContext");
        Intrinsics.checkNotNullParameter(quit, "quit");
        this.$$delegate_0 = new C1428370nAG();
        this.newEnv = newEnv;
        this.xplayInternalContext = xplayInternalContext;
        this.quit = quit;
        this.itemClickListener = getItemClickListener();
    }

    public static /* synthetic */ List getItemList$default(XplayMoreDialog xplayMoreDialog, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            return xplayMoreDialog.getItemList(z, z2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getItemList");
    }
}
