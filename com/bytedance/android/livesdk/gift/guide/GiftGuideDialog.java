package com.bytedance.android.livesdk.gift.guide;

import O.O;
import X.C0XNL;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1148730ftE;
import X.C1254790ieI;
import X.C1295704vQ;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C1597000rYF;
import X.C1611370rvQ;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1641980sin;
import X.C1644670sn8;
import X.C1645340soD;
import X.C1645650soi;
import X.C1647620srt;
import X.C1649330sue;
import X.C1649570sv2;
import X.C1649860svV;
import X.C1774606qT;
import X.C17PT;
import X.C1865307Ce;
import X.C20924216nd;
import X.C20936016pX;
import X.C21150017ix;
import X.C21155217jn;
import X.C21223317um;
import X.C2140208Jx;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C633220Olp;
import X.C658270Pl8;
import X.C945080aal;
import X.InterfaceC1486810ogW;
import X.InterfaceC1487800oi7;
import X.InterfaceC1529905s6;
import X.InterfaceC1639870sfO;
import X.InterfaceC1644390smg;
import X.InterfaceC1645420soL;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.InterfaceC21151817jF;
import Y.AActionS592S0100000_32;
import Y.ACListenerS23S0301000_32;
import Y.ACListenerS66S0101000_32;
import Y.AConsumerS119S0100000_32;
import Y.AConsumerS189S0000000_32;
import Y.AConsumerS283S0200000_32;
import Y.AObjectS125S0000000_32;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdk.gift.guide.GiftGuideDialog;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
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
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public class GiftGuideDialog extends BaseLiveDialog implements View.OnClickListener {
    public HSImageView avatarImage;
    public View blankView;
    public TextView descText;
    public long guideShowDuration;
    public Boolean isOverTime;
    public Disposable loginDisable;
    public final IBaseUser mAnchor;
    public final InterfaceC1529905s6 mCallback;
    public View mContainerView;
    public DataCenter mDataCenter;
    public String mDescription;
    public Disposable mDisposable;
    public final String mEnterLiveSource;
    public final long mGiftId;
    public boolean mIsSending;
    public final IRoom mRoom;
    public final long mType;
    public final IBaseUser mUser;
    public TextView nickText;
    public final String preffix;
    public TextView sendGiftBtn;
    public Disposable sendGiftDisposable;
    public long startTime;

    private String getFirstChargeDealPrice() {
        return "";
    }

    public static /* synthetic */ void lambda$sendGift$7(Throwable th) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendGift$8() {
        this.mIsSending = false;
    }

    private boolean vigoShouldShowFirstChargeGuide() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
    public void show() {
        if (!((Boolean) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_GUIDE_SHOW, Boolean.TRUE)).booleanValue()) {
            return;
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        boolean zBooleanValue = ((Boolean) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_GUIDE_SHOW_AUTO_DISMISS, Boolean.FALSE)).booleanValue();
        this.startTime = System.currentTimeMillis();
        if (zBooleanValue) {
            Observable<Long> observableTimer = Observable.timer(10L, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.mDisposable = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32(this, 444));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void sendGift() {
        long j = this.mGiftId;
        SendGiftSource sendGiftSource = SendGiftSource.Guide;
        String giftSourceLog = sendGiftSource.getSourceName();
        Intrinsics.checkNotNullParameter(giftSourceLog, "giftSourceLog");
        long j2 = 0;
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        Object[] objArr4 = 0 == true ? 1 : 0;
        Object[] objArr5 = 0 == true ? 1 : 0;
        Object[] objArr6 = 0 == true ? 1 : 0;
        Object[] objArr7 = 0 == true ? 1 : 0;
        Object[] objArr8 = 0 == true ? 1 : 0;
        Object[] objArr9 = 0 == true ? 1 : 0;
        Object[] objArr10 = 0 == true ? 1 : 0;
        Object[] objArr11 = 0 == true ? 1 : 0;
        Object[] objArr12 = 0 == true ? 1 : 0;
        Object[] objArr13 = 0 == true ? 1 : 0;
        Object[] objArr14 = 0 == true ? 1 : 0;
        Object[] objArr15 = 0 == true ? 1 : 0;
        Object[] objArr16 = 0 == true ? 1 : 0;
        Object[] objArr17 = 0 == true ? 1 : 0;
        Object[] objArr18 = 0 == true ? 1 : 0;
        Object[] objArr19 = 0 == true ? 1 : 0;
        Object[] objArr20 = 0 == true ? 1 : 0;
        Object[] objArr21 = 0 == true ? 1 : 0;
        Object[] objArr22 = 0 == true ? 1 : 0;
        Object[] objArr23 = 0 == true ? 1 : 0;
        Object[] objArr24 = 0 == true ? 1 : 0;
        Object[] objArr25 = 0 == true ? 1 : 0;
        Object[] objArr26 = 0 == true ? 1 : 0;
        Object[] objArr27 = 0 == true ? 1 : 0;
        Object[] objArr28 = 0 == true ? 1 : 0;
        Object[] objArr29 = 0 == true ? 1 : 0;
        Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> observableLJIILJJIL = C1641980sin.LJIILJJIL(new C1645340soD(j, sendGiftSource, null, objArr, 0, 125, giftSourceLog, objArr2, objArr3, objArr4, 0 == true ? 1 : 0, objArr5, objArr6, 0 == true ? 1 : 0, objArr7, 0 == true ? 1 : 0, 0 == true ? 1 : 0, objArr8, j2, objArr9, 0 == true ? 1 : 0, objArr10, 0 == true ? 1 : 0, 0 == true ? 1 : 0, objArr11, objArr12, objArr13, objArr14, objArr15, objArr16, objArr17, 0 == true ? 1 : 0, j2, objArr18, objArr19, 0 == true ? 1 : 0, objArr20, objArr21, objArr22, objArr23, objArr24, objArr25, 0 == true ? 1 : 0, objArr26, objArr27, objArr28, objArr29, -128, 262143), 1);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.sendGiftDisposable = observableLJIILJJIL.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32(this, 446), new AConsumerS189S0000000_32(9), new AActionS592S0100000_32(this, 46));
    }

    private void setNickText() {
        if (this.nickText == null) {
            return;
        }
        IBaseUser iBaseUser = this.mUser;
        if (iBaseUser != null && !StringUtils.isEmpty(iBaseUser.getNickName())) {
            StringBuffer stringBuffer = new StringBuffer("@");
            stringBuffer.append(this.mUser.getNickName());
            this.nickText.setText(stringBuffer.toString());
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("@");
            stringBuffer2.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a17c));
            this.nickText.setText(stringBuffer2.toString());
        }
        if (((Boolean) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_GUIDE_SHOW_SPECIAL_NICK, Boolean.FALSE)).booleanValue()) {
            IBaseUser iBaseUser2 = this.mUser;
            if (iBaseUser2 != null && !StringUtils.isEmpty(iBaseUser2.getNickName())) {
                this.nickText.setText(getContext().getResources().getString(R.string.__res_0x7f119955, this.mUser.getNickName()));
            } else {
                this.nickText.setText(getContext().getResources().getString(R.string.__res_0x7f119956));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        String str;
        super.dismiss();
        ((InterfaceC1639870sfO) C1486680ogJ.LIZ(InterfaceC1639870sfO.class)).Mp0();
        Disposable disposable = this.mDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.mDisposable.dispose();
        }
        Disposable disposable2 = this.loginDisable;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.loginDisable.dispose();
        }
        Disposable disposable3 = this.sendGiftDisposable;
        if (disposable3 != null && !disposable3.isDisposed()) {
            this.sendGiftDisposable.dispose();
        }
        boolean zBooleanValue = this.isOverTime.booleanValue();
        long j = this.mGiftId;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("gift_id", String.valueOf(j));
        if (zBooleanValue) {
            str = "overtime";
        } else {
            str = "manual";
        }
        linkedHashMap.put("close_type", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_guide_popup_close", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            this.isOverTime = Boolean.FALSE;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void onSendGiftViewClick() throws Throwable {
        String value;
        HashMap map = new HashMap();
        map.put("room_id", String.valueOf(this.mRoom.getId()));
        map.put("anchor_id", String.valueOf(this.mRoom.getAnchorId()));
        map.put("guide_style", "convenient_gift");
        map.put("gift_id", String.valueOf(this.mGiftId));
        C1645650soi.LJJJLIIL("gift_guide_popup_click", map);
        if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
            Disposable disposable = this.mDisposable;
            if (disposable != null && !disposable.isDisposed()) {
                this.mDisposable.dispose();
            }
            this.guideShowDuration -= System.currentTimeMillis() - this.startTime;
            this.startTime = System.currentTimeMillis();
            ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).i1(getContext(), new AObjectS125S0000000_32(7)).subscribe(new LiveEmptyObserver<IBaseUser>() { // from class: X.0svR
                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                public final void onNext(Object obj) {
                    this.a.showAfterLogin(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                }

                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                public final void onSubscribe(Disposable disposable2) {
                    this.a.loginDisable = disposable2;
                }

                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                public final void onError(Throwable th) {
                    super.onError(th);
                    GiftGuideDialog giftGuideDialog = this.a;
                    giftGuideDialog.showAfterLogin(giftGuideDialog.guideShowDuration);
                }
            });
            return;
        }
        if (((C17PT) C1486680ogJ.LIZ(C17PT.class)).interceptOperation("gift")) {
            return;
        }
        if (vigoShouldShowFirstChargeGuide()) {
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(getOwnerActivity());
            if (fragmentActivityLIZIZ != null) {
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ != null) {
                    value = giftContextLIZIZ.ml1().getValue();
                } else {
                    value = "";
                }
                ((IRechargeService) ServiceManager.getService(IRechargeService.class)).showRechargeDialogFragment(fragmentActivityLIZIZ, new C21155217jn(true, "gift_guide_popup", "", 0L, false, -1, -1, "guide", "call", new C21150017ix(value, "", 0L, 0L, 0L, 1, (C1647620srt) null, (InterfaceC1645420soL) null), null, null, null, null, ""), (InterfaceC21151817jF) null);
            }
            dismiss();
            return;
        }
        IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(this.mGiftId, null);
        if (iGiftLJIIIIZZ == null) {
            return;
        }
        HashSet hashSet = (HashSet) C1649330sue.LIZLLL.getValue(null, C1649330sue.LIZ[2]);
        int diamondCount = iGiftLJIIIIZZ.getDiamondCount();
        if (diamondCount >= 2 && !hashSet.contains(String.valueOf(diamondCount))) {
            C2140208Jx c2140208Jx = new C2140208Jx(getContext());
            c2140208Jx.setTitle(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a17b, Integer.valueOf(diamondCount), LiveCoinConfigUtils.INSTANCE.getCurrency()));
            C1774606qT.LIZIZ().LIZ();
            C1649570sv2 c1649570sv2Uv = ((InterfaceC1644390smg) C1486680ogJ.LIZ(InterfaceC1644390smg.class)).Uv(6, getContext());
            c1649570sv2Uv.LIZLLL(c2140208Jx);
            c1649570sv2Uv.LIZ(0, R.string.__res_0x7f11a17a, new ACListenerS23S0301000_32(this, hashSet, diamondCount, iGiftLJIIIIZZ, 2));
            c1649570sv2Uv.LIZ(1, R.string.__res_0x7f11a179, new ACListenerS66S0101000_32(iGiftLJIIIIZZ, diamondCount, 1));
            c1649570sv2Uv.LJI(new DialogInterface.OnDismissListener() { // from class: X.0svS
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    GiftGuideDialog.lambda$onSendGiftViewClick$5(dialogInterface);
                }
            });
            c1649570sv2Uv.LJIIIZ();
        } else {
            sendGift();
        }
        long id = iGiftLJIIIIZZ.getId();
        HashMap map2 = new HashMap();
        map2.put("gift_id", String.valueOf(id));
        map2.put("money", String.valueOf(diamondCount));
        map2.put("alert_click", "money_change");
        map2.put("page_from", "guide");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_send_alert_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseLiveDialog baseLiveDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseLiveDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseLiveDialog baseLiveDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseLiveDialog);
        C1254790ieI.LIZ(baseLiveDialog);
    }

    public static /* synthetic */ void lambda$onSendGiftViewClick$5(DialogInterface dialogInterface) {
        C1774606qT.LIZIZ().LIZLLL();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseLiveDialog baseLiveDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(baseLiveDialog);
        }
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStart$10(Long l) {
        if (isShowing()) {
            this.isOverTime = Boolean.TRUE;
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAfterLogin$9(Long l) {
        if (isShowing()) {
            this.isOverTime = Boolean.TRUE;
            dismiss();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseLiveDialog baseLiveDialog) {
        Intrinsics.checkNotNull(baseLiveDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseLiveDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseLiveDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseLiveDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseLiveDialog baseLiveDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseLiveDialog);
        } else {
            ModalEventMonitor.record(3, baseLiveDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseLiveDialog);
        }
    }

    public static /* synthetic */ Unit lambda$onSendGiftViewClick$2(InterfaceC1487800oi7 interfaceC1487800oi7) {
        interfaceC1487800oi7.setMessage(C1621630sBy.LJJIII(R.string.__res_0x7f11a563));
        interfaceC1487800oi7.setSource("gift_guide");
        interfaceC1487800oi7.LIZ(-1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$sendGift$6(ExtraResponse extraResponse) {
        C1649860svV c1649860svV = (C1649860svV) this.mCallback;
        if (c1649860svV.LIZ.getViewInterface() != null) {
            c1649860svV.LIZ.getViewInterface().dismissGuideDialog();
        }
    }

    public void com_bytedance_android_livesdk_gift_guide_GiftGuideDialog__onClick$___twin___(View view) throws Throwable {
        if (view.getId() == R.id.ey5) {
            dismiss();
        } else {
            if (view.getId() != R.id._2_b_res_0x7f0abdc7) {
                return;
            }
            onSendGiftViewClick();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseLiveDialog baseLiveDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseLiveDialog);
        if (baseLiveDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseLiveDialog instanceof BottomSheetDialog) || (baseLiveDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseLiveDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseLiveDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseLiveDialog);
    }

    public void showAfterLogin(long j) {
        if (j > 0 && j <= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            Observable<Long> observableTimer = Observable.timer(j, TimeUnit.MILLISECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.mDisposable = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32(this, 445));
            return;
        }
        dismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseLiveDialog baseLiveDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseLiveDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseLiveDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
                c2252541CzJ.LJIIIIZZ(baseLiveDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseLiveDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseLiveDialog));
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        boolean zBooleanValue;
        RelativeLayout.LayoutParams layoutParams;
        int screenWidth;
        int screenWidth2;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3983);
        this.avatarImage = (HSImageView) findViewById(R.id.iv_avatar);
        this.nickText = (TextView) findViewById(R.id._2r__res_0x7f0abaea);
        this.descText = (TextView) findViewById(R.id.tv_desc);
        this.sendGiftBtn = (TextView) findViewById(R.id._2_b_res_0x7f0abdc7);
        this.blankView = findViewById(R.id.ey5);
        this.mContainerView = findViewById(R.id.ez__res_0x7f0a2489);
        if (((Boolean) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KET_GIFT_GUIDE_SHOW_BLANK_HINT, Boolean.FALSE)).booleanValue()) {
            this.blankView.setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f119f3d));
        }
        DataCenter dataCenter = this.mDataCenter;
        Boolean bool = Boolean.TRUE;
        if (dataCenter.get("data_is_portrait", (String) bool) != null) {
            zBooleanValue = ((Boolean) this.mDataCenter.get("data_is_portrait", (String) bool)).booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (!zBooleanValue) {
            if (getWindow() != null) {
                getWindow().setDimAmount(0.0f);
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                float fLIZJ = C1621630sBy.LIZJ(20.0f);
                Context context = getContext();
                if (context == null) {
                    screenWidth = 0;
                } else {
                    screenWidth = UIUtils.getScreenWidth(context);
                    int screenHeight = UIUtils.getScreenHeight(context);
                    if (screenHeight <= screenWidth) {
                        screenWidth = screenHeight;
                    }
                }
                attributes.verticalMargin = fLIZJ / screenWidth;
                float fLIZJ2 = C1621630sBy.LIZJ(34.0f);
                Context context2 = getContext();
                if (context2 == null) {
                    screenWidth2 = 0;
                } else {
                    screenWidth2 = UIUtils.getScreenWidth(context2);
                    int screenHeight2 = UIUtils.getScreenHeight(context2);
                    if (screenHeight2 >= screenWidth2) {
                        screenWidth2 = screenHeight2;
                    }
                }
                attributes.horizontalMargin = fLIZJ2 / screenWidth2;
                getWindow().setAttributes(attributes);
            }
            if (this.mContainerView.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) this.mContainerView.getLayoutParams();
            } else {
                layoutParams = new RelativeLayout.LayoutParams(this.mContainerView.getLayoutParams());
            }
            layoutParams.addRule(11);
            layoutParams.addRule(21);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mContainerView, layoutParams);
        }
        setCanceledOnTouchOutside(true);
        ImageLoader.LJFF(this.avatarImage, this.mAnchor.getAvatarThumb());
        setNickText();
        IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(this.mGiftId, null);
        if (TextUtils.isEmpty(this.mDescription) || iGiftLJIIIIZZ == null) {
            this.mDescription = getContext().getResources().getString(((Integer) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_GUIDE_SEND_GIFT_TIP_STR, Integer.valueOf(R.string.__res_0x7f11af0a))).intValue());
            iGiftLJIIIIZZ = GiftManagerKt.LJIIL();
        }
        try {
            if (vigoShouldShowFirstChargeGuide()) {
                SpannableString spannableString = new SpannableString(this.mDescription);
                highlightChargeReward(spannableString, this.mDescription, getFirstChargeDealPrice());
                this.descText.setText(spannableString);
            } else {
                new StringBuilder();
                SpannableString spannableString2 = new SpannableString(O.C(this.mDescription, " "));
                Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(iGiftLJIIIIZZ.getImage());
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS283S0200000_32(this, spannableString2, 10), new AConsumerS283S0200000_32(this, spannableString2, 9));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.gu.gif47", "oc", "java/lang/Exception", ProfileManager.VERSION);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.sendGiftBtn, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.blankView, this);
        if (vigoShouldShowFirstChargeGuide()) {
            this.sendGiftBtn.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f1192e7, C633220Olp.LIZ(), getFirstChargeDealPrice()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(SpannableString spannableString, Throwable th) {
        C21223317um.LIZIZ("GiftGuideDialog", "load bitmap fail", th);
        this.descText.setText(spannableString);
    }

    public static void com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(GiftGuideDialog giftGuideDialog, View view) throws Throwable {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(giftGuideDialog, view);
        } else {
            OperateMonitor.onClick(view, giftGuideDialog.getClass().getName());
            com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(giftGuideDialog, view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(SpannableString spannableString, Bitmap bitmap) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext().getResources(), bitmap.copy(Bitmap.Config.ARGB_8888, true));
        int iLIZJ = C1621630sBy.LIZJ(16.0f);
        bitmapDrawable.setBounds(0, 0, iLIZJ, iLIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C1597000rYF(bitmapDrawable), spannableString.length() - 1, spannableString.length(), 33);
        this.descText.setText(spannableString);
    }

    public static void com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(GiftGuideDialog giftGuideDialog, View view) throws Throwable {
        String simpleName;
        giftGuideDialog.com_bytedance_android_livesdk_gift_guide_GiftGuideDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(giftGuideDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.gu.gif47", "com_bytedance_android_livesdk_gift_guide_GiftGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private void highlightChargeReward(SpannableString spannableString, String str, String str2) {
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf >= 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f061e23)), iIndexOf, str2.length() + iIndexOf, 33);
        }
    }

    public static /* synthetic */ void lambda$onSendGiftViewClick$4(ILiteGiftProtocol iLiteGiftProtocol, int i, DialogInterface dialogInterface, int i2) {
        C1148730ftE.LIZ(i, iLiteGiftProtocol.getId(), "cancel");
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onSendGiftViewClick$3(HashSet hashSet, int i, ILiteGiftProtocol iLiteGiftProtocol, DialogInterface dialogInterface, int i2) {
        hashSet.clear();
        hashSet.add(String.valueOf(i));
        KProperty<Object>[] kPropertyArr = C1649330sue.LIZ;
        C1649330sue.LIZLLL.setValue(null, C1649330sue.LIZ[2], hashSet);
        dialogInterface.dismiss();
        sendGift();
        C1148730ftE.LIZ(i, iLiteGiftProtocol.getId(), "confirm");
    }

    public GiftGuideDialog(Context context, IRoom iRoom, IBaseUser iBaseUser, InterfaceC1529905s6 interfaceC1529905s6, long j, String str, long j2, String str2, DataCenter dataCenter) {
        super(context, ((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue());
        this.preffix = "@";
        this.mIsSending = false;
        this.isOverTime = Boolean.FALSE;
        this.guideShowDuration = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.startTime = 0L;
        this.mRoom = iRoom;
        this.mAnchor = iRoom.getOwner();
        this.mUser = iBaseUser;
        this.mCallback = interfaceC1529905s6;
        this.mGiftId = j;
        this.mDescription = str;
        this.mType = j2;
        this.mEnterLiveSource = str2;
        this.mDataCenter = dataCenter;
    }
}
