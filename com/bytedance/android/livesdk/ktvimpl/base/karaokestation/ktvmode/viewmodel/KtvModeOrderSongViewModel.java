package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.viewmodel;

import X.C07ED;
import X.C0PS0;
import X.C1621630sBy;
import X.C2562509uG;
import X.C2565909uo;
import X.C270130AbY;
import X.C270160Abb;
import X.C311420C2n;
import X.C314320CDr;
import X.C648770PQa;
import X.C648850PQi;
import X.InterfaceC271390Ada;
import X.InterfaceC648860PQj;
import X.InterfaceC655600Pgp;
import Y.AObjectS145S0100000_5;
import android.content.Context;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.viewmodel.KtvModeOrderSongViewModel;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvChorusActionMessage;
import com.bytedance.android.livesdk.message.model.KtvChorusPermissionMessage;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.message.model.PermissionType;
import com.bytedance.android.livesdk.message.model.RTChorusOperateType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import java.lang.ref.WeakReference;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS10S2101000_5;
import kotlin.jvm.internal.ALambdaS6S2301000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KtvModeOrderSongViewModel extends BaseOrderSongViewModel {
    public static final /* synthetic */ int S = 0;
    public MusicPanel P;
    public boolean Q;
    public final C270130AbY R;

    @Override // X.InterfaceC655010Pfs
    public final ModeType n41() {
        return ModeType.KTV_MODE;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void initData() {
        IWRDSMessageManager iWRDSMessageManager;
        IWRDSMessageManager iWRDSMessageManager2;
        super.initData();
        if (KtvSettingHelper.LJIJ()) {
            C648770PQa c648770PQa = C311420C2n.c;
            AObjectS145S0100000_5 aObjectS145S0100000_5 = new AObjectS145S0100000_5(this, 10);
            c648770PQa.getClass();
            C648770PQa.LJIIIZ(this, aObjectS145S0100000_5);
        }
        IMessageManager iMessageManagerFl1 = fl1();
        if (iMessageManagerFl1 != null) {
            iMessageManagerFl1.addMessageListener(MessageType.KTV_CHORUS_ACTION_MESSAGE.getIntType(), this);
        }
        IMessageManager iMessageManagerFl12 = fl1();
        if ((iMessageManagerFl12 instanceof IWRDSMessageManager) && (iWRDSMessageManager2 = (IWRDSMessageManager) iMessageManagerFl12) != null) {
            iWRDSMessageManager2.addWRDSMessageListener(MessageType.KTV_CHORUS_ACTION_MESSAGE.getIntType(), this);
        }
        IMessageManager iMessageManagerFl13 = fl1();
        if (iMessageManagerFl13 != null) {
            iMessageManagerFl13.addMessageListener(MessageType.KTV_CHORUS_PERMISSION_MESSAGE.getIntType(), this);
        }
        IMessageManager iMessageManagerFl14 = fl1();
        if ((iMessageManagerFl14 instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManagerFl14) != null) {
            iWRDSMessageManager.addWRDSMessageListener(MessageType.KTV_CHORUS_PERMISSION_MESSAGE.getIntType(), this);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel
    public final boolean kl1(MusicPanel musicPanel) {
        InteractiveSongUserInfo interactiveSongUserInfo;
        InteractiveSongUserInfo interactiveSongUserInfo2;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        String idString = null;
        if (KtvSettingHelper.LJIJ()) {
            OrderInfo orderInfoLJJ = musicPanel.getMusic().LJJ();
            if (orderInfoLJJ != null && (interactiveSongUserInfo2 = orderInfoLJJ.topUser) != null) {
                idString = interactiveSongUserInfo2.getIdString();
            }
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            currentUserIdStr.toString();
            if (!Intrinsics.areEqual(idString, currentUserIdStr)) {
                C311420C2n.c.getClass();
                if (C648770PQa.LJI() && C648770PQa.LJIIIIZZ()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        OrderInfo orderInfoLJJ2 = musicPanel.getMusic().LJJ();
        if (orderInfoLJJ2 != null && (interactiveSongUserInfo = orderInfoLJJ2.topUser) != null) {
            idString = interactiveSongUserInfo.getIdString();
        }
        String currentUserIdStr2 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr2.toString();
        return Intrinsics.areEqual(idString, currentUserIdStr2);
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        KtvChorusActionMessage ktvChorusActionMessage;
        Integer msgType;
        Context context;
        super.onMessage(iMessage);
        if ((iMessage instanceof KtvChorusActionMessage) && (msgType = (ktvChorusActionMessage = (KtvChorusActionMessage) iMessage).getMsgType()) != null && msgType.intValue() == 1) {
            C2565909uo giftSentContent = ktvChorusActionMessage.getGiftSentContent();
            if (giftSentContent != null && Intrinsics.areEqual(giftSentContent.b, Boolean.TRUE)) {
                WeakReference<Context> weakReference = this.x;
                if (weakReference != null) {
                    context = weakReference.get();
                } else {
                    context = null;
                }
                MusicPanel musicPanel = this.P;
                if (context != null && musicPanel != null) {
                    Oa0(context, musicPanel, null, null);
                }
                this.P = null;
            }
            C2565909uo giftSentContent2 = ktvChorusActionMessage.getGiftSentContent();
            if (giftSentContent2 != null && Intrinsics.areEqual(giftSentContent2.c, Boolean.TRUE)) {
                RxBus.LIZJ().LIZ(new C270160Abb());
            }
        }
        if (iMessage instanceof KtvChorusPermissionMessage) {
            if (!this.Q) {
                this.Q = true;
            } else if (isAnchor() || KtvUtilsKt.LJIIIZ()) {
                int i = this.R.LIZ;
                PermissionType permissionType = PermissionType.SendAssignGift;
                if (i == permissionType.getValue()) {
                    KtvChorusPermissionMessage ktvChorusPermissionMessage = (KtvChorusPermissionMessage) iMessage;
                    if (this.R.LIZ != ktvChorusPermissionMessage.getOrderPermissionType()) {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae6c));
                    } else {
                        C2562509uG c2562509uG = this.R.LIZJ;
                        if (c2562509uG != null && !Intrinsics.areEqual(c2562509uG, ktvChorusPermissionMessage.getOrderSongGift())) {
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae6c));
                        }
                    }
                }
                if (this.R.LIZIZ == permissionType.getValue()) {
                    KtvChorusPermissionMessage ktvChorusPermissionMessage2 = (KtvChorusPermissionMessage) iMessage;
                    if (this.R.LIZIZ != ktvChorusPermissionMessage2.getJoinPermissionType()) {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae6b));
                    } else {
                        C2562509uG c2562509uG2 = this.R.LIZLLL;
                        if (c2562509uG2 != null && !Intrinsics.areEqual(c2562509uG2, ktvChorusPermissionMessage2.getJoinChorusGift())) {
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae6b));
                        }
                    }
                }
            }
            C270130AbY c270130AbY = this.R;
            KtvChorusPermissionMessage ktvChorusPermissionMessage3 = (KtvChorusPermissionMessage) iMessage;
            c270130AbY.LIZ = ktvChorusPermissionMessage3.getOrderPermissionType();
            c270130AbY.LIZIZ = ktvChorusPermissionMessage3.getJoinPermissionType();
            c270130AbY.LIZJ = ktvChorusPermissionMessage3.getOrderSongGift();
            c270130AbY.LIZLLL = ktvChorusPermissionMessage3.getJoinChorusGift();
            C648850PQi.LIZLLL = ktvChorusPermissionMessage3.getJoinPermissionType();
            C648850PQi.LIZJ = ktvChorusPermissionMessage3.getOrderPermissionType();
        }
    }

    public KtvModeOrderSongViewModel(InterfaceC271390Ada interfaceC271390Ada, InterfaceC655600Pgp interfaceC655600Pgp, C0PS0 c0ps0) {
        super(interfaceC271390Ada, interfaceC655600Pgp, c0ps0);
        this.R = new C270130AbY(0);
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel, X.InterfaceC655010Pfs
    public final void Qz(Throwable th, int i, RTChorusOperateType type, MusicPanel musicPanel, String str, String str2) {
        int i2;
        C2562509uG c2562509uG;
        String str3;
        String str4;
        InterfaceC648860PQj interfaceC648860PQjLIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (i == 4004521) {
            this.P = musicPanel;
            RTChorusOperateType rTChorusOperateType = RTChorusOperateType.ORDER_SONG;
            if (type == rTChorusOperateType) {
                i2 = this.R.LIZ;
            } else {
                i2 = this.R.LIZIZ;
            }
            if (type == rTChorusOperateType) {
                c2562509uG = this.R.LIZJ;
            } else {
                c2562509uG = this.R.LIZLLL;
            }
            PermissionType permissionType = PermissionType.FansClub;
            final boolean z = true;
            if (i2 != permissionType.getValue() && i2 != PermissionType.Subscribe.getValue() && i2 != PermissionType.SendAssignGift.getValue()) {
                if (i2 == PermissionType.Fans.getValue()) {
                    if (type != RTChorusOperateType.JOIN_CHORUS) {
                        z = false;
                    }
                    if (InterfaceC648860PQj.LLLIIIL != null && (interfaceC648860PQjLIZ = C314320CDr.LIZ()) != null) {
                        interfaceC648860PQjLIZ.LLFZ(z, !z, new C07ED() { // from class: X.0AbX
                            @Override // X.C07ED
                            public final void onFollowFail() {
                            }

                            @Override // X.C07ED
                            public final void LIZ() {
                                Context context;
                                if (z) {
                                    ToastUtil.centerToast(R.string.__res_0x7f119ec9);
                                    RxBus.LIZJ().LIZ(new C270160Abb());
                                    return;
                                }
                                ToastUtil.centerToast(R.string.__res_0x7f119ec8);
                                WeakReference<Context> weakReference = this.x;
                                if (weakReference != null) {
                                    context = weakReference.get();
                                } else {
                                    context = null;
                                }
                                KtvModeOrderSongViewModel ktvModeOrderSongViewModel = this;
                                MusicPanel musicPanel2 = ktvModeOrderSongViewModel.P;
                                if (context != null && musicPanel2 != null) {
                                    ktvModeOrderSongViewModel.Oa0(context, musicPanel2, null, null);
                                }
                                this.P = null;
                            }
                        });
                        return;
                    }
                    return;
                }
                ExceptionUtils.handleException(C1621630sBy.LJI(), th);
                return;
            }
            if (i2 == permissionType.getValue()) {
                str3 = "fans_club";
            } else if (i2 == PermissionType.Subscribe.getValue()) {
                str3 = "vip";
            } else if (i2 == PermissionType.SendAssignGift.getValue()) {
                str3 = "gift";
            } else {
                str3 = "";
            }
            if (type == rTChorusOperateType) {
                str4 = "order_limit";
            } else {
                str4 = "join_limit";
            }
            C648850PQi.LJIIL(MapsKt__MapsKt.mapOf(TuplesKt.to("limit_type", str4), TuplesKt.to("popup_type", str3)));
            com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt.LJIIJJI(type, Integer.valueOf(i2), c2562509uG, new ALambdaS10S2101000_5(str4, str3, type, i2, 1), new ALambdaS6S2301000_43(i2, this, type, c2562509uG, str4, str3, 1));
            return;
        }
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
    }
}
