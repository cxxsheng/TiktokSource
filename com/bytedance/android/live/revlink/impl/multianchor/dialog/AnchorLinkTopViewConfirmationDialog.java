package com.bytedance.android.live.revlink.impl.multianchor.dialog;

import X.AbstractC1443570nYm;
import X.C05F3;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1254790ieI;
import X.C1408090mdY;
import X.C1486800ogV;
import X.C1579790r6U;
import X.C15979067i;
import X.C1614380s0H;
import X.C1639270seQ;
import X.C170G;
import X.C1865307Ce;
import X.C20868716eg;
import X.C20869116ek;
import X.C20881216gh;
import X.C20881916go;
import X.C20898416jT;
import X.C20898916jY;
import X.C20899016jZ;
import X.C20900016jj;
import X.C20900116jk;
import X.C20901916k2;
import X.C20902216k5;
import X.C20903316kG;
import X.C20903816kL;
import X.C20903916kM;
import X.C20926216nx;
import X.C20936016pX;
import X.C20948816rb;
import X.C20962016tj;
import X.C20964416u7;
import X.C20981216wp;
import X.C20982016wx;
import X.C20986716xi;
import X.C21000816zz;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2481609hD;
import X.C268230AWk;
import X.C270180Abd;
import X.InterfaceC1162704Zy;
import X.InterfaceC15980067j;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC1647280srL;
import X.InterfaceC20867216eR;
import X.InterfaceC20872216fF;
import X.InterfaceC20887716hk;
import X.InterfaceC20896516jA;
import X.InterfaceC20897816jN;
import X.InterfaceC20902416k7;
import X.InterfaceC20907116ks;
import X.InterfaceC20908616l7;
import X.InterfaceC20941316qO;
import X.InterfaceC20961816th;
import X.InterfaceC20964616u9;
import X.InterfaceC210069172i;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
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
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnchorLinkTopViewConfirmationDialog extends CommonBottomDialog {
    public final Animation animationBgIn;
    public final Animation animationBgOut;
    public final Animation animationIn;
    public final Animation animationOut;
    public final CompositeDisposable cd;
    public DataCenter dataCenter;
    public final boolean isMoreThan4;
    public final IBaseUser mUser;
    public final InterfaceC1641580si9 messageManager;
    public final InterfaceC20907116ks multiService;
    public final InterfaceC210069172i pkService;
    public final IRoom room;
    public int type;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3917;
    }

    public final Animation getAnimationBgIn() {
        return this.animationBgIn;
    }

    public final Animation getAnimationBgOut() {
        return this.animationBgOut;
    }

    public final Animation getAnimationIn() {
        return this.animationIn;
    }

    public final Animation getAnimationOut() {
        return this.animationOut;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final InterfaceC210069172i getPkService() {
        return this.pkService;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public final int getType() {
        return this.type;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog
    public void onBackPressed() {
        goOut();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        INVOKESPECIAL_com_bytedance_android_live_revlink_impl_multianchor_dialog_AnchorLinkTopViewConfirmationDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        statShowEvent();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.cd.clear();
    }

    private final void goIn() {
        this.animationIn.setDuration(250L);
        Animation animation = this.animationIn;
        if (animation != null) {
            findViewById(R.id.b6r).startAnimation(animation);
        }
        Animation animation2 = this.animationBgIn;
        if (animation2 != null) {
            findViewById(R.id.ssz).startAnimation(animation2);
        }
        this.animationBgIn.setFillAfter(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goOut() {
        this.animationOut.setDuration(250L);
        Animation animation = this.animationOut;
        if (animation != null) {
            findViewById(R.id.b6r).startAnimation(animation);
        }
        this.animationOut.setAnimationListener(new Animation.AnimationListener() { // from class: X.1767
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation2) {
                this.a.dismiss();
            }
        });
        Animation animation2 = this.animationBgOut;
        if (animation2 != null) {
            findViewById(R.id.ssz).startAnimation(animation2);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        Disposable disposableSubscribe;
        super.onAttachedToWindow();
        InterfaceC1641580si9 interfaceC1641580si9 = this.messageManager;
        if (interfaceC1641580si9 != null) {
            C2481609hD.LIZIZ.getClass();
            Observable observableI91 = interfaceC1641580si9.i91(C2481609hD.LIZJ, false, null);
            if (observableI91 != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 45))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
            }
        }
    }

    private final Map<String, String> generateStatEventMap() {
        IRoom room;
        HashMap map = new HashMap();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            map.put("anchor_id", String.valueOf(C1639270seQ.LIZ(room.getOwner())));
        }
        map.put("room_status", "connection");
        map.put("anchor_cnt", ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkAnchorCount());
        return map;
    }

    private final void initRelinkOptions() {
        InterfaceC20941316qO interfaceC20941316qOLJ;
        List<IAnchorLinkUser> onlineUserList;
        Pair<List<String>, List<String>> pairII;
        boolean z;
        float f;
        InterfaceC20908616l7 interfaceC20908616l7LIZ;
        InterfaceC20897816jN interfaceC20897816jN;
        C20898416jT c20898416jTYi1;
        C21000816zz c21000816zz = C21000816zz.LIZ;
        c21000816zz.getClass();
        if (!((Boolean) C21000816zz.LJJI.getValue(c21000816zz, C21000816zz.LIZIZ[22])).booleanValue()) {
            return;
        }
        C20900116jk c20900116jkLJIIL = C20901916k2.LJIIL();
        if (c20900116jkLJIIL != null && (interfaceC20897816jN = c20900116jkLJIIL.LIZJ) != null && (c20898416jTYi1 = interfaceC20897816jN.Yi1()) != null && c20898416jTYi1.LJI()) {
            return;
        }
        float f2 = 0.4f;
        if (C20899016jZ.LIZ()) {
            C20898916jY c20898916jYLJJIJLIJ = C20901916k2.LJJIJLIJ();
            if (c20898916jYLJJIJLIJ == null || (interfaceC20908616l7LIZ = c20898916jYLJJIJLIJ.LIZ()) == null || (pairII = interfaceC20908616l7LIZ.II()) == null) {
                pairII = TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
            }
            List<String> first = pairII.getFirst();
            List<String> second = pairII.getSecond();
            if (!CollectionsKt___CollectionsKt.contains(first, C20986716xi.LIZJ())) {
                if (CollectionsKt___CollectionsKt.contains(second, C20986716xi.LIZJ())) {
                    first = second;
                } else {
                    first = CollectionsKt__CollectionsKt.emptyList();
                }
            }
            if (first.size() > 2 && c21000816zz.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            if (first.size() > 1 && !z) {
                UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.f_j_res_0x7f0a2cc6));
                UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.va8));
                View viewFindViewById = findViewById(R.id.va8);
                if (this.isMoreThan4) {
                    f = 0.4f;
                } else {
                    f = 1.0f;
                }
                viewFindViewById.setAlpha(f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.va8), C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 22)));
            }
        }
        if (C20982016wx.LIZJ() && (interfaceC20941316qOLJ = C20901916k2.LJ()) != null && (onlineUserList = interfaceC20941316qOLJ.getOnlineUserList()) != null && onlineUserList.size() > 2) {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.f_k_res_0x7f0a2cc7));
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.xpd));
            View viewFindViewById2 = findViewById(R.id.xpd);
            if (!this.isMoreThan4) {
                f2 = 1.0f;
            }
            viewFindViewById2.setAlpha(f2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.xpd), C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 23)));
        }
    }

    private final void statShowEvent() {
        Long lValueOf;
        Long lValueOf2;
        int iLIZJ;
        InterfaceC20941316qO linkUserCenter;
        String str;
        if (this.type == 3) {
            Map<String, String> mapGenerateStatEventMap = generateStatEventMap();
            mapGenerateStatEventMap.put("action_type", "show");
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapGenerateStatEventMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_quit_window", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        int i = this.type;
        if (i == 3 || i == 4) {
            HashMap map = new HashMap();
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            Integer numValueOf = null;
            if (c20903816kLLJIIIZ != null) {
                lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
            } else {
                lValueOf = null;
            }
            map.put("channel_id", String.valueOf(lValueOf));
            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL != null) {
                lValueOf2 = Long.valueOf(c20903316kGLJJJJIZL.LJIIJJI());
            } else {
                lValueOf2 = null;
            }
            map.put("pk_id", String.valueOf(lValueOf2));
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL != null) {
                iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
            } else {
                iLIZJ = 0;
            }
            if (C270180Abd.LIZ(iLIZJ, 4)) {
                numValueOf = 2;
            } else {
                InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
                if (interfaceC20872216fFLJJII != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null) {
                    numValueOf = Integer.valueOf(linkUserCenter.LLILZ());
                }
            }
            map.put("anchor_connect_status", String.valueOf(numValueOf));
            C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
            if (c20926216nxLJIIJJI == null || (str = c20926216nxLJIIJJI.LIZIZ) == null) {
                str = "";
            }
            map.put("source", str);
            C1148580fsz c1148580fsz2 = new C1148580fsz();
            new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(map);
            C20936016pX c20936016pX2 = new C20936016pX();
            c20936016pX2.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
            RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
            if (objLJFF2 != null) {
                ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_connection_quit_comfirm_show", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public final void setType(int i) {
        this.type = i;
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.multianchor.dialog.AnchorLinkTopViewConfirmationDialog$onAttachedToWindow$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, AnchorLinkTopViewConfirmationDialog.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((AnchorLinkTopViewConfirmationDialog) this.receiver).onMessage(p0);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_revlink_impl_multianchor_dialog_AnchorLinkTopViewConfirmationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_revlink_impl_multianchor_dialog_AnchorLinkTopViewConfirmationDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_revlink_impl_multianchor_dialog_AnchorLinkTopViewConfirmationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonBottomDialog);
        C1254790ieI.LIZ(commonBottomDialog);
    }

    public final void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
        this.dataCenter = dataCenter;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_revlink_impl_multianchor_dialog_AnchorLinkTopViewConfirmationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonBottomDialog commonBottomDialog) {
        Intrinsics.checkNotNull(commonBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_revlink_impl_multianchor_dialog_AnchorLinkTopViewConfirmationDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_revlink_impl_multianchor_dialog_AnchorLinkTopViewConfirmationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonBottomDialog commonBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_revlink_impl_multianchor_dialog_AnchorLinkTopViewConfirmationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_revlink_impl_multianchor_dialog_AnchorLinkTopViewConfirmationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_revlink_impl_multianchor_dialog_AnchorLinkTopViewConfirmationDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_revlink_impl_multianchor_dialog_AnchorLinkTopViewConfirmationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonBottomDialog);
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

    public final void onMessage(InterfaceC1638720sdX interfaceC1638720sdX) {
        if (interfaceC1638720sdX instanceof ILinkerMessageBridge) {
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) ((ILinkerMessageBridge) interfaceC1638720sdX).castTo(ILinkerMessage.class);
            if (((int) iLinkerMessageBridge.getScene()) != 7 && ((int) iLinkerMessageBridge.getScene()) != 2) {
                return;
            }
            int type = (int) iLinkerMessageBridge.getType();
            if ((type != 5 && type != 8) || !isShowing()) {
                return;
            }
            goOut();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_revlink_impl_multianchor_dialog_AnchorLinkTopViewConfirmationDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_revlink_impl_multianchor_dialog_AnchorLinkTopViewConfirmationDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonBottomDialog);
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

    private final void statClickEvent(String str) {
        if (this.type == 3) {
            Map<String, String> mapGenerateStatEventMap = generateStatEventMap();
            mapGenerateStatEventMap.put("action_type", "click");
            mapGenerateStatEventMap.put("click_content", str);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapGenerateStatEventMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_quit_window", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        NextLiveData<C20881216gh> nextLiveDataSk1;
        Observable observableLIZ;
        Disposable disposableSubscribe;
        super.onCreate(bundle);
        int i = this.type;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    ((TextView) findViewById(R.id.tv_confirm)).setText(R.string.__res_0x7f11a73c);
                }
            } else {
                ((TextView) findViewById(R.id.tv_confirm)).setText(R.string.__res_0x7f118ee3);
            }
        } else {
            ((TextView) findViewById(R.id.tv_confirm)).setText(R.string.__res_0x7f118ee4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.tv_confirm), new ACListenerS80S0100000_43(this, 0));
        initRelinkOptions();
        goIn();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.tv_cancel), new ACListenerS80S0100000_43(this, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ssz), new ACListenerS80S0100000_43(this, 2));
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataSk1 = interfaceC20896516jALIZ.sk1()) != null && (observableLIZ = C1614380s0H.LIZ(nextLiveDataSk1)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 20), 44))) != null) {
            this.cd.add(disposableSubscribe);
        }
    }

    public static final void onCreate$lambda$10(AnchorLinkTopViewConfirmationDialog anchorLinkTopViewConfirmationDialog, View view) {
        anchorLinkTopViewConfirmationDialog.statClickEvent("continue");
        anchorLinkTopViewConfirmationDialog.statClickEventV2("no", "quit");
        anchorLinkTopViewConfirmationDialog.goOut();
    }

    public static final Unit onCreate$lambda$12(AnchorLinkTopViewConfirmationDialog anchorLinkTopViewConfirmationDialog, AbstractC1443570nYm abstractC1443570nYm) {
        Intrinsics.checkNotNull(abstractC1443570nYm);
        C20881216gh c20881216gh = (C20881216gh) C1579790r6U.LIZIZ(abstractC1443570nYm);
        if (c20881216gh != null && !c20881216gh.LIZIZ && !c20881216gh.LIZJ) {
            anchorLinkTopViewConfirmationDialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static final Unit initRelinkOptions$lambda$17(AnchorLinkTopViewConfirmationDialog anchorLinkTopViewConfirmationDialog, View it) {
        List<IAnchorLinkUser> onlineUserList;
        Intrinsics.checkNotNullParameter(it, "it");
        if (anchorLinkTopViewConfirmationDialog.isMoreThan4) {
            ToastUtil.centerToast(R.string.__res_0x7f11a722);
            return Unit.INSTANCE;
        }
        anchorLinkTopViewConfirmationDialog.statClickEventV2("yes", "relink");
        InterfaceC20941316qO interfaceC20941316qOLJ = C20901916k2.LJ();
        if (interfaceC20941316qOLJ != null && (onlineUserList = interfaceC20941316qOLJ.getOnlineUserList()) != null && onlineUserList.size() == 2) {
            ToastUtil.centerToast(R.string.__res_0x7f11ad71);
        } else {
            C1408090mdY.LIZ(anchorLinkTopViewConfirmationDialog.getContext(), new SelectRelinkAnchorDialog());
        }
        anchorLinkTopViewConfirmationDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit initRelinkOptions$lambda$16(AnchorLinkTopViewConfirmationDialog anchorLinkTopViewConfirmationDialog, View it) {
        Pair<List<String>, List<String>> pairII;
        C20981216wp c20981216wpF9;
        InterfaceC20908616l7 interfaceC20908616l7LIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        if (anchorLinkTopViewConfirmationDialog.isMoreThan4) {
            ToastUtil.centerToast(R.string.__res_0x7f11a722);
            return Unit.INSTANCE;
        }
        anchorLinkTopViewConfirmationDialog.statClickEventV2("yes", "team_quit");
        if (C20899016jZ.LIZ()) {
            C20898916jY c20898916jYLJJIJLIJ = C20901916k2.LJJIJLIJ();
            if (c20898916jYLJJIJLIJ == null || (interfaceC20908616l7LIZ = c20898916jYLJJIJLIJ.LIZ()) == null || (pairII = interfaceC20908616l7LIZ.II()) == null) {
                pairII = TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
            }
            List<String> first = pairII.getFirst();
            List<String> second = pairII.getSecond();
            if (!CollectionsKt___CollectionsKt.contains(first, C20986716xi.LIZJ())) {
                if (CollectionsKt___CollectionsKt.contains(second, C20986716xi.LIZJ())) {
                    first = second;
                } else {
                    first = CollectionsKt__CollectionsKt.emptyList();
                }
            }
            if (first.size() > 1) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : first) {
                    if (!Intrinsics.areEqual(obj, C20986716xi.LIZJ())) {
                        arrayList.add(obj);
                    }
                }
                InterfaceC20907116ks interfaceC20907116ks = anchorLinkTopViewConfirmationDialog.multiService;
                if (interfaceC20907116ks != null && (c20981216wpF9 = interfaceC20907116ks.F9()) != null) {
                    c20981216wpF9.LJIIJ(20, 20, arrayList);
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    i++;
                    C20869116ek.LIZ(arrayList.size(), i, (String) obj2, true);
                }
                C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
                if (c20926216nxLJIIJJI != null) {
                    c20926216nxLJIIJJI.LIZIZ = "relink_team";
                    c20926216nxLJIIJJI.LIZLLL = "relink_team";
                }
            }
        } else {
            C1408090mdY.LIZ(anchorLinkTopViewConfirmationDialog.getContext(), new SelectRelinkAnchorDialog());
        }
        anchorLinkTopViewConfirmationDialog.dismiss();
        return Unit.INSTANCE;
    }

    private final void statClickEventV2(String str, String str2) {
        Long lValueOf;
        int iLIZJ;
        Integer numValueOf;
        InterfaceC20941316qO linkUserCenter;
        String str3;
        String strLIZJ;
        Long lValueOf2;
        String strLIZ;
        int i = this.type;
        if (i == 3 || i == 4) {
            HashMap map = new HashMap();
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            LiveMode streamType = null;
            if (c20903816kLLJIIIZ != null) {
                lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
            } else {
                lValueOf = null;
            }
            map.put("channel_id", String.valueOf(lValueOf));
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL != null) {
                iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
            } else {
                iLIZJ = 0;
            }
            if (C270180Abd.LIZ(iLIZJ, 4)) {
                numValueOf = 2;
            } else {
                InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
                if (interfaceC20872216fFLJJII != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null) {
                    numValueOf = Integer.valueOf(linkUserCenter.LLILZ());
                } else {
                    numValueOf = null;
                }
            }
            map.put("anchor_connect_status", String.valueOf(numValueOf));
            C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
            String strLJFF = "";
            if (c20926216nxLJIIJJI == null || (str3 = c20926216nxLJIIJJI.LIZIZ) == null) {
                str3 = "";
            }
            map.put("source", str3);
            map.put("selection", str);
            map.put("disconnect_scene", str2);
            if (this.type == 4 && (strLIZ = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService().LIZ()) != null && strLIZ.length() != 0) {
                map.put("transform_reason", String.valueOf(strLIZ));
            }
            C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI == null) {
                strLIZJ = "";
            } else {
                strLIZJ = c20900016jjLJJJJZI.LIZJ();
            }
            map.put("connection_type", strLIZJ);
            C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI2 != null) {
                strLJFF = c20900016jjLJJJJZI2.LJFF();
            }
            map.put("invite_mode", strLJFF);
            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL != null) {
                lValueOf2 = Long.valueOf(c20903316kGLJJJJIZL.LJIIJJI());
            } else {
                lValueOf2 = null;
            }
            map.put("pk_id", String.valueOf(lValueOf2));
            IRoom iRoomLIZ = C20986716xi.LIZ();
            if (iRoomLIZ != null) {
                streamType = iRoomLIZ.getStreamType();
            }
            if (streamType == LiveMode.SCREEN_RECORD) {
                map.put("source", "connection");
            }
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_quit_comfirm", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public static final void onCreate$lambda$9(AnchorLinkTopViewConfirmationDialog anchorLinkTopViewConfirmationDialog, View view) {
        Long lValueOf;
        String strLJIIIIZZ;
        String value;
        long jLIZJ;
        long jLIZJ2;
        InterfaceC210069172i interfaceC210069172i;
        InterfaceC20961816th interfaceC20961816thB9;
        long jLIZJ3;
        InterfaceC1162704Zy<String> interfaceC1162704ZyAl1;
        Integer numValueOf;
        InterfaceC20941316qO linkUserCenter;
        Long lValueOf2;
        Integer numValueOf2;
        InterfaceC20941316qO linkUserCenter2;
        anchorLinkTopViewConfirmationDialog.statClickEventV2("yes", "quit");
        int i = anchorLinkTopViewConfirmationDialog.type;
        long jLIZJ4 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        InterfaceC1647280srL pkService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
                        if (pkService != null) {
                            pkService.W2(false);
                        }
                        InterfaceC20964616u9 interfaceC20964616u9LJJIJIL = C20901916k2.LJJIJIL();
                        if (interfaceC20964616u9LJJIJIL != null) {
                            interfaceC20964616u9LJJIJIL.ld(0, "quit_link");
                        }
                        anchorLinkTopViewConfirmationDialog.dismiss();
                        return;
                    }
                    return;
                }
                anchorLinkTopViewConfirmationDialog.statClickEvent("quit");
                InterfaceC20902416k7 interfaceC20902416k7LJJ = C20901916k2.LJJ();
                if (interfaceC20902416k7LJJ != null) {
                    interfaceC20902416k7LJJ.LLJJIJI();
                }
                InterfaceC20907116ks interfaceC20907116ks = anchorLinkTopViewConfirmationDialog.multiService;
                if (interfaceC20907116ks != null) {
                    interfaceC20907116ks.Fg(7, null, false, "ceiling_view_leave", true);
                }
                InterfaceC20964616u9 interfaceC20964616u9LJJIJIL2 = C20901916k2.LJJIJIL();
                if (interfaceC20964616u9LJJIJIL2 != null) {
                    interfaceC20964616u9LJJIJIL2.ld(0, "quit_link");
                }
                anchorLinkTopViewConfirmationDialog.dismiss();
                return;
            }
            HashMap map = new HashMap();
            if (C20901916k2.LJJII() != null) {
                InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
                if (interfaceC20872216fFLJJII != null && (linkUserCenter2 = interfaceC20872216fFLJJII.getLinkUserCenter()) != null) {
                    numValueOf2 = Integer.valueOf(linkUserCenter2.LLILZ());
                } else {
                    numValueOf2 = null;
                }
                map.put("anchor_connect_status", String.valueOf(numValueOf2));
            }
            map.put("connection_type", "anchor");
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ != null) {
                lValueOf2 = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
            } else {
                lValueOf2 = null;
            }
            map.put("channel_id", String.valueOf(lValueOf2));
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            C20903916kM.LIZ(c20936016pX);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connectapplycancel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                if (anchorLinkTopViewConfirmationDialog.multiService != null && (!r2.getLinkUserCenter().LJFF().isEmpty())) {
                    IBaseUser iBaseUser = anchorLinkTopViewConfirmationDialog.multiService.getLinkUserCenter().LJFF().get(0);
                    if (anchorLinkTopViewConfirmationDialog.room != null) {
                        InterfaceC20961816th interfaceC20961816thB92 = anchorLinkTopViewConfirmationDialog.multiService.B9();
                        C20903816kL c20903816kLLJIIIZ2 = C20901916k2.LJIIIZ();
                        if (c20903816kLLJIIIZ2 != null) {
                            jLIZJ4 = c20903816kLLJIIIZ2.LIZJ();
                        }
                        interfaceC20961816thB92.LJFF(new C20962016tj(7, C1639270seQ.LIZ(iBaseUser), jLIZJ4, iBaseUser.getSecUid(), iBaseUser.getLiveRoomId(), 1, "ceiling_view_cancel_apply"), null);
                    }
                }
                anchorLinkTopViewConfirmationDialog.dismiss();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
        HashMap map2 = new HashMap();
        if (C20901916k2.LJJII() != null) {
            InterfaceC20872216fF interfaceC20872216fFLJJII2 = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII2 != null && (linkUserCenter = interfaceC20872216fFLJJII2.getLinkUserCenter()) != null) {
                numValueOf = Integer.valueOf(linkUserCenter.LLILZ());
            } else {
                numValueOf = null;
            }
            map2.put("anchor_connect_status", String.valueOf(numValueOf));
        }
        map2.put("connection_type", "anchor");
        C20903816kL c20903816kLLJIIIZ3 = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ3 != null) {
            lValueOf = Long.valueOf(c20903816kLLJIIIZ3.LIZJ());
        } else {
            lValueOf = null;
        }
        map2.put("channel_id", String.valueOf(lValueOf));
        C20903816kL c20903816kLLJIIIZ4 = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ4 != null) {
            strLJIIIIZZ = C20964416u7.LJIIIIZZ(c20903816kLLJIIIZ4.LJIIIIZZ());
        } else {
            strLJIIIIZZ = "";
        }
        map2.put("match_type", strLJIIIIZZ);
        C1148580fsz c1148580fsz2 = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz2.LIZ);
        C268230AWk c268230AWk = IBattleAttachedInfo.Companion;
        C20881916go c20881916goLJJIJIIJI = C20901916k2.LJJIJIIJI();
        if (c20881916goLJJIJIIJI != null && (interfaceC1162704ZyAl1 = c20881916goLJJIJIIJI.al1()) != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        C20948816rb.LJI(c1148680ft9, C20948816rb.LJ(c268230AWk, value));
        c1148680ft9.LIZIZ(map2);
        C20936016pX c20936016pX2 = new C20936016pX();
        C20903916kM.LIZ(c20936016pX2);
        c20936016pX2.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
        RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
        if (objLJFF2 != null) {
            ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_match_cancel_click", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL != null && C270180Abd.LIZ(interfaceC20887716hkLJIILIIL.LIZJ(), 4) && anchorLinkTopViewConfirmationDialog.mUser != null && (interfaceC210069172i = anchorLinkTopViewConfirmationDialog.pkService) != null && (interfaceC20961816thB9 = interfaceC210069172i.B9()) != null) {
                C20903816kL c20903816kLLJIIIZ5 = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ5 != null) {
                    jLIZJ3 = c20903816kLLJIIIZ5.LIZJ();
                } else {
                    jLIZJ3 = 0;
                }
                interfaceC20961816thB9.LJFF(new C20962016tj(1, C1639270seQ.LIZ(anchorLinkTopViewConfirmationDialog.mUser), jLIZJ3, anchorLinkTopViewConfirmationDialog.mUser.getSecUid(), anchorLinkTopViewConfirmationDialog.mUser.getLiveRoomId(), 0, "ceiling_view_canel_individual"), null);
            }
            if (anchorLinkTopViewConfirmationDialog.multiService != null && (!r2.getLinkUserCenter().LLILII().isEmpty())) {
                if (anchorLinkTopViewConfirmationDialog.mUser != null) {
                    for (IBaseUser iBaseUser2 : anchorLinkTopViewConfirmationDialog.multiService.getLinkUserCenter().LLILII()) {
                        if (TextUtils.equals(anchorLinkTopViewConfirmationDialog.mUser.getSecUid(), iBaseUser2.getSecUid())) {
                            InterfaceC20961816th interfaceC20961816thB93 = anchorLinkTopViewConfirmationDialog.multiService.B9();
                            C20903816kL c20903816kLLJIIIZ6 = C20901916k2.LJIIIZ();
                            if (c20903816kLLJIIIZ6 != null) {
                                jLIZJ2 = c20903816kLLJIIIZ6.LIZJ();
                            } else {
                                jLIZJ2 = 0;
                            }
                            interfaceC20961816thB93.LJFF(new C20962016tj(17, C1639270seQ.LIZ(iBaseUser2), jLIZJ2, iBaseUser2.getSecUid(), iBaseUser2.getLiveRoomId(), 0, "ceiling_view_canel_individual"), null);
                        }
                    }
                } else {
                    for (IBaseUser iBaseUser3 : anchorLinkTopViewConfirmationDialog.multiService.getLinkUserCenter().LLILII()) {
                        if (anchorLinkTopViewConfirmationDialog.room != null) {
                            InterfaceC20961816th interfaceC20961816thB94 = anchorLinkTopViewConfirmationDialog.multiService.B9();
                            C20903816kL c20903816kLLJIIIZ7 = C20901916k2.LJIIIZ();
                            if (c20903816kLLJIIIZ7 != null) {
                                jLIZJ = c20903816kLLJIIIZ7.LIZJ();
                            } else {
                                jLIZJ = 0;
                            }
                            interfaceC20961816thB94.LJFF(new C20962016tj(7, C1639270seQ.LIZ(iBaseUser3), jLIZJ, iBaseUser3.getSecUid(), iBaseUser3.getLiveRoomId(), 0, "ceiling_view_cancel_all"), null);
                        }
                    }
                }
            }
            anchorLinkTopViewConfirmationDialog.dismiss();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorLinkTopViewConfirmationDialog(int i, DataCenter dataCenter, Context context, IBaseUser iBaseUser) {
        IRoom room;
        C20902216k5 c20902216k5LJJIIZ;
        super(context);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        this.type = i;
        this.dataCenter = dataCenter;
        this.multiService = C20901916k2.LJIJI();
        this.pkService = C20901916k2.LJJIZ();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        this.room = room;
        this.animationBgIn = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f01030d);
        this.animationBgOut = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f01030e);
        this.animationIn = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f01030f);
        this.animationOut = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f010310);
        this.messageManager = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        this.cd = new CompositeDisposable();
        this.mUser = iBaseUser;
        boolean z = false;
        if (C170G.LIZ && (c20902216k5LJJIIZ = C20901916k2.LJJIIZ()) != null && c20902216k5LJJIIZ.LIZLLL()) {
            z = true;
        }
        this.isMoreThan4 = z;
    }
}
