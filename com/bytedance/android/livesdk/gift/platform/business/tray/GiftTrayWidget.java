package com.bytedance.android.livesdk.gift.platform.business.tray;

import X.AbstractC1638210sci;
import X.C1486800ogV;
import X.C1593260rSD;
import X.C15979067i;
import X.C1611220rvB;
import X.C1616880s4J;
import X.C1621630sBy;
import X.C1633706Lc;
import X.C1635880sYx;
import X.C1635890sYy;
import X.C1635900sYz;
import X.C1638160scd;
import X.C1638230sck;
import X.C1638260scn;
import X.C1638280scp;
import X.C1638350scw;
import X.C1638570sdI;
import X.C1638690sdU;
import X.C1638800sdf;
import X.C1641050shI;
import X.C1642320sjL;
import X.C1643510slG;
import X.C1644670sn8;
import X.C1647850ssG;
import X.C17O1;
import X.C17PT;
import X.C21223317um;
import X.C21248617yr;
import X.C658270Pl8;
import X.C671070QDu;
import X.C836350Wkg;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1593270rSE;
import X.InterfaceC15980067j;
import X.InterfaceC1604640rkZ;
import X.InterfaceC1638000scN;
import X.InterfaceC1638250scm;
import X.InterfaceC1638790sde;
import X.InterfaceC1639350seY;
import X.InterfaceC1640540sgT;
import X.InterfaceC1640640sgd;
import X.InterfaceC1702306eo;
import X.InterfaceC1733306jo;
import X.InterfaceC674670QRq;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.gift.tray.DialogStatus;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.chatroom.event.NormalGiftEndEvent;
import com.bytedance.android.livesdk.chatroom.event.WannaSendGiftEvent;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.effectDialog.GiftTrayDialog;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayIdleStateMachine;
import com.bytedance.android.livesdk.gift.platform.business.tray2.GiftTrayMessageManager;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.revenue.condition.RevConditionType;
import com.bytedance.android.livesdk.revenue.experience.RevExpBizScene;
import com.bytedance.android.livesdk.revenue.user.RevLiveFollowScene;
import com.bytedance.android.livesdk.revenue.vs.RevPlayViewControl$Key;
import com.bytedance.android.livesdk.revenue.vs.RevPlayViewControl$Style;
import com.bytedance.android.livesdk.revenue.vs.RevPlayViewControl$Type;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public class GiftTrayWidget extends LiveRecyclableWidget implements Observer<KVData>, InterfaceC1640540sgT, InterfaceC1593270rSE {
    public IRoom b;
    public AbstractC1638210sci c;
    public View d;
    public boolean e;
    public ViewPropertyAnimator f;
    public ViewPropertyAnimator g;
    public ViewPropertyAnimator h;
    public GiftTrayIdleStateMachine i;
    public GiftTrayDialog l;
    public Disposable q;
    public Boolean a = Boolean.FALSE;
    public final CompositeDisposable j = new CompositeDisposable();
    public final HashSet<String> k = new HashSet<>();

    /* renamed from: m, reason: collision with root package name */
    public final C1635880sYx f6531m = new InterfaceC674670QRq() { // from class: X.0sYx
        @Override // X.InterfaceC674670QRq
        public void onSpecialEffectEvent(IGiftMessage iGiftMessage) {
            DataCenter dataCenter;
            if (iGiftMessage != null && (dataCenter = this.LIZ.dataCenter) != null) {
                dataCenter.lambda$put$1("cmd_show_special_group_gift", iGiftMessage);
            }
        }

        @Override // X.InterfaceC674670QRq
        public void onTrayClickEvent(NormalGiftMessage normalGiftMessage) {
            IBaseUser owner;
            long totalMoney;
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1644100smD interfaceC1644100smD = (InterfaceC1644100smD) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1644100smD.class);
            if (interfaceC1644100smD != null && !interfaceC1644100smD.oU0(PaidInteractEntry.CONTROL_ENTRY_GIFT)) {
                return;
            }
            this.LIZ.Lg(normalGiftMessage);
            IRoom iRoom = this.LIZ.b;
            IGiftMessage iGiftMessageLJIILLIIL = null;
            if (iRoom != null) {
                owner = iRoom.getOwner();
            } else {
                owner = null;
            }
            if (normalGiftMessage != null) {
                iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL();
            }
            long totalCount = 0;
            if (normalGiftMessage != null) {
                totalMoney = normalGiftMessage.getTotalMoney();
                totalCount = normalGiftMessage.getTotalCount();
            } else {
                totalMoney = 0;
            }
            C1645650soi.LJJIJ(owner, iGiftMessageLJIILLIIL, "gift", totalMoney, totalCount, normalGiftMessage);
        }

        @Override // X.InterfaceC674670QRq
        public void onAvatarClickEvent(String userId, NormalGiftMessage normalGiftMessage) {
            IBaseUser owner;
            long totalMoney;
            Intrinsics.checkNotNullParameter(userId, "userId");
            this.LIZ.Kg(userId);
            C1634890sXM.LIZ(normalGiftMessage);
            IRoom iRoom = this.LIZ.b;
            IGiftMessage iGiftMessageLJIILLIIL = null;
            if (iRoom != null) {
                owner = iRoom.getOwner();
            } else {
                owner = null;
            }
            if (normalGiftMessage != null) {
                iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL();
            }
            long totalCount = 0;
            if (normalGiftMessage != null) {
                totalMoney = normalGiftMessage.getTotalMoney();
                totalCount = normalGiftMessage.getTotalCount();
            } else {
                totalMoney = 0;
            }
            C1645650soi.LJJIJ(owner, iGiftMessageLJIILLIIL, "head_portrait", totalMoney, totalCount, normalGiftMessage);
        }

        @Override // X.InterfaceC674670QRq
        public void onGiftEndEvent(IBaseUser iBaseUser, String str, long j, IGiftMessage iGiftMessage, long j2) {
            ICommonMessageData commonData;
            int diamondCount;
            long groupCount;
            long repeatCount;
            IImageModel userLabel;
            boolean zIsBannedInChat;
            long giftTimeStamp;
            IPublicAreaCommon publicAreaCommon;
            boolean useRoomMessage;
            IPublicAreaCommon publicAreaCommon2;
            IGift gift;
            NormalGiftEndEvent normalGiftEndEvent = new NormalGiftEndEvent(j, iBaseUser, str);
            IGift iGiftLJI = null;
            if (iGiftMessage != null) {
                commonData = iGiftMessage.getCommonData();
            } else {
                commonData = null;
            }
            normalGiftEndEvent.LJIIL = commonData;
            normalGiftEndEvent.LIZLLL = j2;
            if (iGiftMessage != null && (gift = iGiftMessage.getGift()) != null) {
                diamondCount = gift.getDiamondCount();
            } else {
                diamondCount = 0;
            }
            normalGiftEndEvent.LJ = diamondCount;
            long receiveTime = 0;
            if (iGiftMessage != null) {
                groupCount = iGiftMessage.getGroupCount();
            } else {
                groupCount = 0;
            }
            normalGiftEndEvent.LJFF = groupCount;
            if (iGiftMessage != null) {
                repeatCount = iGiftMessage.getRepeatCount();
            } else {
                repeatCount = 0;
            }
            normalGiftEndEvent.LJI = repeatCount;
            if (iGiftMessage != null && (publicAreaCommon2 = iGiftMessage.getPublicAreaCommon()) != null) {
                userLabel = publicAreaCommon2.getUserLabel();
            } else {
                userLabel = null;
            }
            normalGiftEndEvent.LJII = userLabel;
            if (iGiftMessage != null) {
                zIsBannedInChat = iGiftMessage.isBannedInChat();
            } else {
                zIsBannedInChat = false;
            }
            normalGiftEndEvent.LJIILIIL = zIsBannedInChat;
            if (iGiftMessage != null) {
                giftTimeStamp = iGiftMessage.getGiftTimeStamp();
            } else {
                giftTimeStamp = 0;
            }
            normalGiftEndEvent.LJIIIIZZ = giftTimeStamp;
            if (iGiftMessage != null) {
                receiveTime = iGiftMessage.getReceiveTime();
            }
            normalGiftEndEvent.LJIIIZ = receiveTime;
            if (iGiftMessage != null) {
                publicAreaCommon = iGiftMessage.getPublicAreaCommon();
            } else {
                publicAreaCommon = null;
            }
            normalGiftEndEvent.LJIILJJIL = publicAreaCommon;
            if (iGiftMessage != null) {
                useRoomMessage = iGiftMessage.getUseRoomMessage();
            } else {
                useRoomMessage = false;
            }
            normalGiftEndEvent.LJIIJ = useRoomMessage;
            if (iGiftMessage != null && (iGiftLJI = GiftUtilsKt.LJI(iGiftMessage)) != null && iGiftLJI.getType() == 8) {
                return;
            }
            normalGiftEndEvent.setGift(iGiftLJI);
            DataCenter dataCenter = this.LIZ.dataCenter;
            if (dataCenter == null) {
                return;
            }
            dataCenter.lambda$put$1("data_normal_gift_end_event", normalGiftEndEvent);
        }
    };
    public final C1635890sYy n = new InterfaceC674670QRq() { // from class: X.0sYy
        @Override // X.InterfaceC674670QRq
        public void onGiftEndEvent(IBaseUser iBaseUser, String str, long j, IGiftMessage iGiftMessage, long j2) {
        }

        @Override // X.InterfaceC674670QRq
        public void onSpecialEffectEvent(IGiftMessage iGiftMessage) {
            if (iGiftMessage != null) {
                DataCenter dataCenter = this.LIZ.dataCenter;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("cmd_show_special_group_gift", iGiftMessage);
                }
                ((InterfaceC1605860rmX) C658270Pl8.LIZ(InterfaceC1605860rmX.class)).bA0(RevConditionType.SHOW_GIFT_EFFECT);
            }
        }

        @Override // X.InterfaceC674670QRq
        public void onTrayClickEvent(NormalGiftMessage normalGiftMessage) {
            IBaseUser owner;
            long totalMoney;
            this.LIZ.Lg(normalGiftMessage);
            IRoom iRoom = this.LIZ.b;
            IGiftMessage iGiftMessageLJIILLIIL = null;
            if (iRoom != null) {
                owner = iRoom.getOwner();
            } else {
                owner = null;
            }
            if (normalGiftMessage != null) {
                iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL();
            }
            long totalCount = 0;
            if (normalGiftMessage != null) {
                totalMoney = normalGiftMessage.getTotalMoney();
                totalCount = normalGiftMessage.getTotalCount();
            } else {
                totalMoney = 0;
            }
            C1645650soi.LJJIJ(owner, iGiftMessageLJIILLIIL, "gift", totalMoney, totalCount, normalGiftMessage);
        }

        @Override // X.InterfaceC674670QRq
        public void onAvatarClickEvent(String userId, NormalGiftMessage normalGiftMessage) {
            IBaseUser owner;
            long totalMoney;
            Intrinsics.checkNotNullParameter(userId, "userId");
            this.LIZ.Kg(userId);
            IRoom iRoom = this.LIZ.b;
            IGiftMessage iGiftMessageLJIILLIIL = null;
            if (iRoom != null) {
                owner = iRoom.getOwner();
            } else {
                owner = null;
            }
            if (normalGiftMessage != null) {
                iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL();
            }
            long totalCount = 0;
            if (normalGiftMessage != null) {
                totalMoney = normalGiftMessage.getTotalMoney();
                totalCount = normalGiftMessage.getTotalCount();
            } else {
                totalMoney = 0;
            }
            C1645650soi.LJJIJ(owner, iGiftMessageLJIILLIIL, "head_portrait", totalMoney, totalCount, normalGiftMessage);
        }
    };
    public final C1638230sck o = new InterfaceC1638790sde() { // from class: X.0sck
        @Override // X.InterfaceC1638790sde
        public final void LIZ() {
            DataCenter dataCenter = this.LIZ.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_top_gift_tray_busy", Boolean.FALSE);
            }
        }

        @Override // X.InterfaceC1638790sde
        public final void LIZIZ() {
            DataCenter dataCenter = this.LIZ.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_bottom_gift_tray_busy", Boolean.FALSE);
            }
        }

        @Override // X.InterfaceC1638790sde
        public final void LIZJ() {
            DataCenter dataCenter = this.LIZ.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_top_gift_tray_busy", Boolean.TRUE);
            }
        }

        @Override // X.InterfaceC1638790sde
        public final void LIZLLL() {
            DataCenter dataCenter = this.LIZ.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_bottom_gift_tray_busy", Boolean.TRUE);
            }
        }

        @Override // X.InterfaceC1638790sde
        public final void LJ() {
            GiftTrayIdleStateMachine giftTrayIdleStateMachine = this.LIZ.i;
            if (giftTrayIdleStateMachine != null) {
                C1638300scr event = C1638300scr.LIZ;
                Intrinsics.checkNotNullParameter(event, "event");
                giftTrayIdleStateMachine.LIZIZ.transition(event, null);
            }
        }

        @Override // X.InterfaceC1638790sde
        public final void onIdle() {
            GiftTrayIdleStateMachine giftTrayIdleStateMachine = this.LIZ.i;
            if (giftTrayIdleStateMachine != null) {
                C1638350scw event = C1638350scw.LIZ;
                Intrinsics.checkNotNullParameter(event, "event");
                giftTrayIdleStateMachine.LIZIZ.transition(event, null);
            }
        }
    };
    public final AObjectS169S0100000_32 p = new AObjectS169S0100000_32(this, 29);

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Bc() {
        return C1593260rSD.LIZIZ(this);
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Wb() {
        return C1593260rSD.LIZJ(this);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a158";
    }

    @Override // X.InterfaceC1593270rSE
    public String na() {
        return "GiftTrayWidget";
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ boolean o7() {
        return C1593260rSD.LIZ();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 1431;
    }

    @Override // X.InterfaceC1593270rSE
    public final Boolean f5() {
        return this.a;
    }

    @Override // X.InterfaceC1593270rSE
    public final View getContentView() {
        return findViewById(R.id.jyn);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        if (Jg()) {
            return R.layout.__res_0x7f0d438c;
        }
        return R.layout.__res_0x7f0d438e;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
        AbstractC1638210sci abstractC1638210sci = this.c;
        if (abstractC1638210sci != null) {
            abstractC1638210sci.setBlockingState(false);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        AbstractC1638210sci abstractC1638210sci = this.c;
        if (abstractC1638210sci != null) {
            abstractC1638210sci.setBlockingState(true);
        }
    }

    public final boolean Jg() {
        IRoom iRoom;
        boolean zIsMediaRoom;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            iRoom = (IRoom) dataCenter.get("data_room");
        } else {
            iRoom = null;
        }
        if (isScreenPortrait()) {
            return false;
        }
        boolean z = this.e;
        if (iRoom != null) {
            zIsMediaRoom = iRoom.isMediaRoom();
        } else {
            zIsMediaRoom = false;
        }
        if (!C671070QDu.LIZ(z, zIsMediaRoom)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        AbstractC1638210sci abstractC1638210sci;
        C1633706Lc.LIZLLL(this);
        if (isViewValid() && (abstractC1638210sci = this.c) != null) {
            abstractC1638210sci.LIZJ();
        }
        this.a = Boolean.FALSE;
        int i = C1638280scp.LIZ;
        C1638690sdU.LIZ().i = null;
        C1638690sdU.LIZ().l = false;
        C1638690sdU.LIZ().n = false;
        C1638690sdU.LIZ().f6535m = false;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        Disposable disposable = this.q;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j.clear();
        GiftTrayDialog giftTrayDialog = this.l;
        if (giftTrayDialog != null) {
            giftTrayDialog.dismiss();
        }
        this.k.clear();
        ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService().LJIIZILJ(this.p);
    }

    @Override // X.InterfaceC1593270rSE
    public final void Xf(Boolean bool) {
        this.a = bool;
    }

    public final void Ig(C1647850ssG c1647850ssG) {
        DialogStatus dialogStatus;
        if (c1647850ssG != null) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1639350seY interfaceC1639350seY = (InterfaceC1639350seY) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1639350seY.class);
            if (interfaceC1639350seY != null) {
                if (c1647850ssG.LIZIZ) {
                    dialogStatus = DialogStatus.DIALOG_OPEN;
                } else {
                    dialogStatus = DialogStatus.DIALOG_CLOSE;
                }
                interfaceC1639350seY.W10(dialogStatus, c1647850ssG.LIZ);
            }
        }
    }

    public final void Kg(String str) {
        if (str.length() != 0) {
            IRoom iRoom = this.b;
            if (iRoom != null && iRoom.isStar()) {
                return;
            }
            IRoom iRoom2 = this.b;
            if (iRoom2 != null && iRoom2.isKoiRoom()) {
                return;
            }
            ((C17PT) C658270Pl8.LIZ(C17PT.class)).gr0(str, ((C17PT) C658270Pl8.LIZ(C17PT.class)).d20(RevLiveFollowScene.ProfilePublicScreen));
        }
    }

    @Override // X.InterfaceC1640540sgT
    public final void L5(IGiftMessage message) {
        IGift iGiftLIZJ;
        Intrinsics.checkNotNullParameter(message, "message");
        if (Jg() && (iGiftLIZJ = GiftUtilsKt.LIZJ(message)) != null) {
            message.setGift(iGiftLIZJ);
            if (this.b != null) {
                C1638690sdU.LIZ().LJII(message);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        if (i != 1 && i != 4) {
            if (i == 128) {
                C1638690sdU.LIZ().f6535m = true;
                return;
            } else if (i == 16) {
                View viewFindViewById = findViewById(R.id.jyn);
                if (viewFindViewById == null) {
                    return;
                }
                C1638160scd.LIZLLL(viewFindViewById);
                return;
            }
        } else {
            if (new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_GIFT_TRAY_SET_INVISIBLE_WHEN_CLEAR_SCREEN
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                View viewFindViewById2 = findViewById(R.id.jyn);
                if (viewFindViewById2 != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(viewFindViewById2);
                }
            } else {
                View viewFindViewById3 = findViewById(R.id.jyn);
                if (viewFindViewById3 != null) {
                    C1638160scd.LIZLLL(viewFindViewById3);
                }
            }
            C1638690sdU.LIZ().n = true;
        }
        if (i == 2) {
            if (!((InterfaceC1638250scm) C658270Pl8.LIZ(InterfaceC1638250scm.class)).H31() || !isViewValid()) {
                return;
            }
            ALogger.d("PauseAnim", "GiftTrayWidget pauseAnimation");
            C1638690sdU.LIZ().l = true;
            AbstractC1638210sci abstractC1638210sci = this.c;
            if (abstractC1638210sci == null) {
                return;
            }
            abstractC1638210sci.LJI();
            return;
        }
        if (i != 256) {
            return;
        }
        C1638690sdU.LIZ().f6535m = true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        if (i != 1 && i != 4) {
            if (i == 128) {
                C1638690sdU.LIZ().f6535m = false;
                return;
            } else if (i == 16) {
                View viewFindViewById = findViewById(R.id.jyn);
                if (viewFindViewById == null) {
                    return;
                }
                C1638160scd.LJ(viewFindViewById);
                return;
            }
        } else {
            View viewFindViewById2 = findViewById(R.id.jyn);
            if (viewFindViewById2 != null) {
                C1638160scd.LJ(viewFindViewById2);
            }
            C1638690sdU.LIZ().n = false;
        }
        if (i == 2) {
            if (!((InterfaceC1638250scm) C658270Pl8.LIZ(InterfaceC1638250scm.class)).H31() || !isViewValid()) {
                return;
            }
            ALogger.d("PauseAnim", "GiftTrayWidget resumeAnimation");
            C1638690sdU.LIZ().l = false;
            AbstractC1638210sci abstractC1638210sci = this.c;
            if (abstractC1638210sci == null) {
                return;
            }
            abstractC1638210sci.LJII();
            return;
        }
        if (i != 256) {
            return;
        }
        C1638690sdU.LIZ().f6535m = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ad A[PHI: r4
      0x00ad: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String) binds: [B:37:0x00a9, B:10:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lg(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r12) {
        /*
            r11 = this;
            r5 = 0
            if (r12 == 0) goto La8
            com.bytedance.android.livesdk.message.model.IGiftMessage r0 = r12.LJIILLIIL()
            if (r0 == 0) goto La8
            com.bytedance.android.livesdk.gift.model.GiftTrayInfo r0 = r0.getTrayInfo()
            if (r0 == 0) goto La8
            java.lang.String r4 = r0.getTraySchemaUrl()
        L13:
            com.bytedance.android.livesdk.message.model.IGiftMessage r0 = r12.LJIILLIIL()
            if (r0 == 0) goto Lad
            com.bytedance.android.livesdk.gift.model.GiftTrayInfo r6 = r0.getTrayInfo()
        L1d:
            r3 = 0
            java.lang.String r2 = ""
            if (r6 == 0) goto L98
            long r9 = r6.getOriginGiftId()
            long r0 = r6.getBuffLevel()
            int r8 = (int) r0
            java.lang.String r6 = r6.getToolbarCardName()
            kotlin.Triple r7 = new kotlin.Triple
            java.lang.Long r1 = java.lang.Long.valueOf(r9)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r7.<init>(r1, r0, r6)
        L3c:
            java.lang.Object r0 = r7.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            java.lang.Object r6 = r7.getSecond()
            java.lang.Number r6 = (java.lang.Number) r6
            int r8 = r6.intValue()
            java.lang.Object r7 = r7.getThird()
            java.lang.String r7 = (java.lang.String) r7
            if (r8 != 0) goto Lc3
            int r6 = r7.length()
            if (r6 > 0) goto Lc3
            if (r4 == 0) goto L94
            int r0 = r4.length()
            if (r0 == 0) goto L94
            if (r12 == 0) goto L94
            long r0 = r12.b
            java.lang.Class<com.bytedance.android.live.gift.IGiftService> r6 = com.bytedance.android.live.gift.IGiftService.class
            com.bytedance.android.live.base.IService r6 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r6)
            com.bytedance.android.live.gift.IGiftService r6 = (com.bytedance.android.live.gift.IGiftService) r6
            com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol r1 = r6.findLiteGiftById(r0)
            if (r1 == 0) goto L94
            com.bytedance.android.livesdk.gift.model.GiftPreviewInfo r0 = r1.getGiftPreviewInfo()
            if (r0 == 0) goto L94
            boolean r0 = r1.isDisplayedOnPanel()
            if (r0 == 0) goto Lb0
            com.bytedance.android.livesdk.gift.model.GiftPreviewInfo r0 = r1.getGiftPreviewInfo()
            if (r0 == 0) goto Lb0
            long r8 = r0.getLockStatus()
            long r6 = com.bytedance.android.livesdk.gift.model.GiftPreviewInfo.UNLOCKED
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 != 0) goto Lb0
        L94:
            th(r12, r3, r2, r2, r5)
            return
        L98:
            kotlin.Triple r7 = new kotlin.Triple
            r0 = 0
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r7.<init>(r1, r0, r2)
            goto L3c
        La8:
            r4 = r5
            if (r12 == 0) goto Lad
            goto L13
        Lad:
            r6 = r5
            goto L1d
        Lb0:
            java.lang.Class<X.0WEg> r0 = X.InterfaceC824070WEg.class
            X.06Cg r2 = X.C1486800ogV.LIZ(r0)
            X.0WEg r2 = (X.InterfaceC824070WEg) r2
            android.content.Context r1 = r11.context
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.S(r1, r4)
            return
        Lc3:
            java.lang.Class<com.bytedance.android.live.gift.IGiftService> r3 = com.bytedance.android.live.gift.IGiftService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r3)
            com.bytedance.android.live.gift.IGiftService r3 = (com.bytedance.android.live.gift.IGiftService) r3
            com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol r0 = r3.findLiteGiftById(r0)
            if (r4 != 0) goto Ld2
            r4 = r2
        Ld2:
            th(r12, r8, r7, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget.Lg(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage):void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.c = (AbstractC1638210sci) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jyn);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.blw);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C836350Wkg c836350Wkg = new C836350Wkg();
            int iLJ = C1621630sBy.LJ(R.color.__res_0x7f062054);
            c836350Wkg.LIZIZ.setColors(new int[]{iLJ, C1621630sBy.LJ(R.color.__res_0x7f062055)});
            c836350Wkg.LIZJ.setColor(iLJ);
            c836350Wkg.invalidateSelf();
            c836350Wkg.LIZ = C1641050shI.LIZIZ(12);
            c836350Wkg.invalidateSelf();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(c836350Wkg);
        }
        AbstractC1638210sci abstractC1638210sci = this.c;
        if (abstractC1638210sci != null) {
            abstractC1638210sci.setOnGiftTrayIdleStateListener(this.o);
        }
        AbstractC1638210sci abstractC1638210sci2 = this.c;
        if (abstractC1638210sci2 != null) {
            abstractC1638210sci2.setAlpha(1.0f);
        }
        if (((C1638260scn) C1643510slG.LJIILL.getValue(null, C1643510slG.LIZ[14])).LIZ()) {
            AbstractC1638210sci abstractC1638210sci3 = this.c;
            if (abstractC1638210sci3 != null) {
                abstractC1638210sci3.setHasFixSize(true);
            }
            C21223317um.LIZLLL("ttlive_gift", "gift measure opt enabled");
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        IRoomAuthStatus roomAuthStatus;
        AbstractC1638210sci abstractC1638210sci;
        Integer num;
        IRoom iRoom;
        IRoom iRoom2;
        IRoomAuthStatus roomAuthStatus2;
        Integer num2;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            int i = 8;
            int i2 = 0;
            switch (key.hashCode()) {
                case -2104158356:
                    if (key.equals("data_xt_landscape_tab_change")) {
                        Integer num3 = (Integer) kVData.getData();
                        if (num3 != null && num3.intValue() == 0) {
                            UIUtils.setViewVisibility(this.contentView, 0);
                            break;
                        } else {
                            UIUtils.setViewVisibility(this.contentView, 8);
                            break;
                        }
                    }
                    break;
                case -1511579579:
                    if (key.equals("cmd_resume_gift_message") && isViewValid()) {
                        AbstractC1638210sci abstractC1638210sci2 = this.c;
                        if (abstractC1638210sci2 != null) {
                            abstractC1638210sci2.LJIIIIZZ();
                        }
                        AbstractC1638210sci abstractC1638210sci3 = this.c;
                        if (abstractC1638210sci3 != null && abstractC1638210sci3.LJ()) {
                            View view = this.d;
                            if (view != null) {
                                C1638160scd.LIZLLL(view);
                            }
                            GiftTrayIdleStateMachine giftTrayIdleStateMachine = this.i;
                            if (giftTrayIdleStateMachine != null) {
                                C1638350scw event = C1638350scw.LIZ;
                                Intrinsics.checkNotNullParameter(event, "event");
                                giftTrayIdleStateMachine.LIZIZ.transition(event, null);
                                break;
                            }
                        }
                    }
                    break;
                case -1203988366:
                    if (key.equals("data_room_gift_status")) {
                        IRoom iRoom3 = this.b;
                        if (iRoom3 != null && (roomAuthStatus = iRoom3.getRoomAuthStatus()) != null && roomAuthStatus.isEnableGift()) {
                            i = 0;
                        }
                        String key2 = kVData.getKey();
                        Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
                        uh(i, key2);
                        break;
                    }
                    break;
                case -763908145:
                    if (key.equals("cmd_clear_gift_message") && isViewValid() && (abstractC1638210sci = this.c) != null) {
                        abstractC1638210sci.LIZJ();
                        break;
                    }
                    break;
                case -708170936:
                    if (key.equals("cmd_normal_gift_layout_height_update") && (num = (Integer) kVData.getData()) != null) {
                        num.intValue();
                        if (isViewValid() && getContext() != null) {
                            ViewGroup.LayoutParams layoutParams = this.contentView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                            layoutParams2.height = num.intValue();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.contentView, layoutParams2);
                            break;
                        }
                    }
                    break;
                case 294674590:
                    if (key.equals("data_keyboard_status_douyin") && kVData.getData() != null) {
                        Object data = kVData.getData();
                        Intrinsics.checkNotNull(data);
                        if (!((Boolean) data).booleanValue()) {
                            i = 0;
                        }
                        String key3 = kVData.getKey();
                        Intrinsics.checkNotNullExpressionValue(key3, "getKey(...)");
                        uh(i, key3);
                        break;
                    }
                    break;
                case 309908432:
                    if (key.equals("data_media_introduction_showing") && (iRoom = this.b) != null && iRoom.isMediaRoom() && (iRoom2 = this.b) != null && (roomAuthStatus2 = iRoom2.getRoomAuthStatus()) != null && roomAuthStatus2.isEnableGift()) {
                        if (Intrinsics.areEqual(kVData.getData(), Boolean.TRUE)) {
                            i2 = 4;
                        }
                        String key4 = kVData.getKey();
                        Intrinsics.checkNotNullExpressionValue(key4, "getKey(...)");
                        uh(i2, key4);
                        break;
                    }
                    break;
                case 333436001:
                    if (key.equals("cmd_gift_dialog_switch")) {
                        Ig((C1647850ssG) kVData.getData());
                        break;
                    }
                    break;
                case 1666309114:
                    if (key.equals("cmd_normal_gift_landscape_lock_translate") && (num2 = (Integer) kVData.getData()) != null) {
                        num2.intValue();
                        ViewPropertyAnimator viewPropertyAnimator = this.h;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.cancel();
                        }
                        this.h = null;
                        ViewPropertyAnimator viewPropertyAnimatorTranslationY = this.contentView.animate().setDuration(200L).translationY(num2.intValue());
                        this.h = viewPropertyAnimatorTranslationY;
                        if (viewPropertyAnimatorTranslationY != null) {
                            viewPropertyAnimatorTranslationY.start();
                        }
                        GiftTrayDialog giftTrayDialog = this.l;
                        if (giftTrayDialog != null && (window = giftTrayDialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                            ObjectAnimator duration = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "translationY", num2.intValue()).setDuration(200L);
                            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                            duration.start();
                            break;
                        }
                    }
                    break;
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        boolean z;
        Disposable disposableG31;
        Disposable disposableG312;
        PublishSubject publishSubjectSo0;
        Disposable disposableSubscribe;
        FrameLayout.LayoutParams layoutParams;
        InterfaceC1162704Zy interfaceC1162704Zy;
        boolean zBooleanValue;
        C1611220rvB c1611220rvBNm0;
        C1633706Lc.LIZJ(this);
        if (((InterfaceC1638250scm) C658270Pl8.LIZ(InterfaceC1638250scm.class)).wK()) {
            return;
        }
        GiftTrayMessageManager giftTrayMessageManagerLIZ = C1638690sdU.LIZ();
        InterfaceC1638000scN interfaceC1638000scN = (InterfaceC1638000scN) C658270Pl8.LIZ(InterfaceC1638000scN.class);
        boolean z2 = true;
        int i = 0;
        if (interfaceC1638000scN != null && (c1611220rvBNm0 = interfaceC1638000scN.Nm0(RevExpBizScene.DEGRADE_BUSINESS_REVENUE_GIFT_TRAY)) != null && c1611220rvBNm0.LIZ) {
            z = true;
        } else {
            z = false;
        }
        giftTrayMessageManagerLIZ.o = z;
        AbstractC1638210sci abstractC1638210sci = this.c;
        if (abstractC1638210sci != null) {
            abstractC1638210sci.LJIIJ(this.f6531m, this.n);
        }
        AbstractC1638210sci abstractC1638210sci2 = this.c;
        if (abstractC1638210sci2 != null) {
            abstractC1638210sci2.LIZIZ();
        }
        this.i = new GiftTrayIdleStateMachine(this);
        IRoom iRoom = (IRoom) this.dataCenter.get("data_room");
        this.b = iRoom;
        if (iRoom != null) {
            Boolean bool = (Boolean) this.dataCenter.get("data_is_anchor");
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.e = zBooleanValue;
            AbstractC1638210sci abstractC1638210sci3 = this.c;
            if (abstractC1638210sci3 != null) {
                abstractC1638210sci3.LJIIIZ(iRoom.getOrientation(), this.e, iRoom.isMediaRoom(), iRoom.getOwner());
            }
            AbstractC1638210sci abstractC1638210sci4 = this.c;
            if (abstractC1638210sci4 != null) {
                Object obj = this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                abstractC1638210sci4.setPortrait(((Boolean) obj).booleanValue());
            }
            uh(0, "widgetOnLoad");
        }
        GiftTrayDialog giftTrayDialog = this.l;
        if (giftTrayDialog != null) {
            giftTrayDialog.dismiss();
        }
        Disposable disposableSubscribe2 = null;
        this.l = null;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        GiftTrayDialog giftTrayDialog2 = new GiftTrayDialog(context);
        this.l = giftTrayDialog2;
        AbstractC1638210sci abstractC1638210sci5 = this.c;
        if (abstractC1638210sci5 != null) {
            abstractC1638210sci5.setAboveDialog(giftTrayDialog2);
        }
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("data_xt_landscape_tab_change", this);
        dataCenter.observeForever("data_keyboard_status_douyin", this);
        dataCenter.observe("cmd_normal_gift_layout_height_update", this, true);
        dataCenter.observe("cmd_gift_dialog_switch", this);
        dataCenter.observe("data_room_gift_status", this);
        dataCenter.observe("data_media_introduction_showing", this);
        dataCenter.observe("cmd_clear_gift_message", this);
        dataCenter.observe("cmd_resume_gift_message", this);
        dataCenter.observeForever("data_keyboard_status_douyin", this);
        dataCenter.observe("cmd_normal_gift_landscape_lock_translate", this);
        dataCenter.observe("cmd_what_audience_join_self_link", this);
        Ig((C1647850ssG) this.dataCenter.get("cmd_gift_dialog_switch"));
        ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService().LJIILLIIL(this.p);
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) giftContextLIZIZ.V0.LIZ(giftContextLIZIZ, GiftContext.p2[63])) != null) {
            DataContextExtensionKt.LIZIZ(interfaceC1162704Zy, new ALambdaS887S0100000_3(this, 769));
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd == null || !interfaceC1640640sgd.AE()) {
            z2 = false;
        }
        if (z2 && interfaceC1640640sgd.LLJJIJIIJIL()) {
            AbstractC1638210sci abstractC1638210sci6 = this.c;
            if ((abstractC1638210sci6 instanceof View) && abstractC1638210sci6 != null) {
                ViewGroup.LayoutParams layoutParams2 = this.contentView.getLayoutParams();
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                    i = layoutParams.bottomMargin;
                }
                float fLJJIJ = C1621630sBy.LJJIJ(i) - interfaceC1640640sgd.LLLFF();
                InterfaceC1733306jo interfaceC1733306jo = (InterfaceC1733306jo) C658270Pl8.LIZ(InterfaceC1733306jo.class);
                RevPlayViewControl$Key revPlayViewControl$Key = RevPlayViewControl$Key.GiftTray;
                RevPlayViewControl$Type revPlayViewControl$Type = RevPlayViewControl$Type.BOTTOM;
                RevPlayViewControl$Style revPlayViewControl$Style = RevPlayViewControl$Style.ATTACH;
                DataCenter dataCenter2 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                interfaceC1733306jo.vD(revPlayViewControl$Key, revPlayViewControl$Type, revPlayViewControl$Style, abstractC1638210sci6, fLJJIJ, dataCenter2);
            }
        }
        InterfaceC1604640rkZ interfaceC1604640rkZLJII = C1635900sYz.LJII();
        if (interfaceC1604640rkZLJII != null && (publishSubjectSo0 = interfaceC1604640rkZLJII.so0()) != null && (disposableSubscribe = publishSubjectSo0.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 403), 219))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.j);
        }
        AbstractC1638210sci abstractC1638210sci7 = this.c;
        if (abstractC1638210sci7 != null) {
            abstractC1638210sci7.setDataCenter(this.dataCenter);
        }
        C17O1 c17o1 = (C17O1) C658270Pl8.LIZ(C17O1.class);
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        Observable<Boolean> observableLIZ = c17o1.hF(dataCenter3).LIZ();
        if (observableLIZ != null) {
            disposableSubscribe2 = observableLIZ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 404), 219));
        }
        this.q = disposableSubscribe2;
        InterfaceC1638000scN interfaceC1638000scN2 = (InterfaceC1638000scN) C658270Pl8.LIZ(InterfaceC1638000scN.class);
        if (interfaceC1638000scN2 != null && (disposableG312 = interfaceC1638000scN2.G31(RevExpBizScene.DEGRADE_BUSINESS_REVENUE_GIFT_TRAY, new C1616880s4J() { // from class: X.0sd2
            @Override // X.C1616880s4J, X.InterfaceC1611270rvG
            public boolean LIZJ() {
                C1638690sdU.LIZ().o = true;
                GiftTrayMessageManager giftTrayMessageManagerLIZ2 = C1638690sdU.LIZ();
                ((HashMap) giftTrayMessageManagerLIZ2.d).clear();
                ((ArrayList) giftTrayMessageManagerLIZ2.c).clear();
                giftTrayMessageManagerLIZ2.q.LIZ();
                ((LinkedHashMap) giftTrayMessageManagerLIZ2.e).clear();
                ((LinkedHashMap) giftTrayMessageManagerLIZ2.f).clear();
                giftTrayMessageManagerLIZ2.j = true;
                return super.LIZJ();
            }
        })) != null) {
            RxUtilKt.LIZIZ(disposableG312, this.j);
        }
        InterfaceC1638000scN interfaceC1638000scN3 = (InterfaceC1638000scN) C658270Pl8.LIZ(InterfaceC1638000scN.class);
        if (interfaceC1638000scN3 != null && (disposableG31 = interfaceC1638000scN3.G31(RevExpBizScene.DEGRADE_BUSINESS_REVENUE_GIFT_TRAY_ANIMATION, new C1616880s4J() { // from class: X.0scl
        })) != null) {
            RxUtilKt.LIZIZ(disposableG31, this.j);
        }
    }

    public final void uh(int i, String str) {
        boolean z;
        boolean z2;
        IRoomAuthStatus roomAuthStatus;
        if (i == 0) {
            this.k.remove(str);
        } else {
            this.k.add(str);
        }
        IRoom iRoom = this.b;
        boolean z3 = true;
        if (iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null && !roomAuthStatus.isEnableGift()) {
            z = true;
        } else {
            z = false;
        }
        ViewGroup viewGroupProvideContainer = null;
        int i2 = 8;
        if (z || (!isScreenPortrait() && !Jg())) {
            UIUtils.setViewVisibility(this.containerView, 8);
            GiftTrayDialog giftTrayDialog = this.l;
            if (giftTrayDialog != null) {
                viewGroupProvideContainer = giftTrayDialog.provideContainer();
            }
            UIUtils.setViewVisibility(viewGroupProvideContainer, 8);
            AbstractC1638210sci abstractC1638210sci = this.c;
            if (abstractC1638210sci != null) {
                abstractC1638210sci.setContainerVisible(false);
            }
            AbstractC1638210sci abstractC1638210sci2 = this.c;
            if (abstractC1638210sci2 != null) {
                abstractC1638210sci2.LJIIJJI(false);
                return;
            }
            return;
        }
        if (this.k.isEmpty()) {
            i2 = 0;
        }
        UIUtils.setViewVisibility(this.containerView, i2);
        GiftTrayDialog giftTrayDialog2 = this.l;
        if (giftTrayDialog2 != null) {
            viewGroupProvideContainer = giftTrayDialog2.provideContainer();
        }
        UIUtils.setViewVisibility(viewGroupProvideContainer, i2);
        AbstractC1638210sci abstractC1638210sci3 = this.c;
        if (abstractC1638210sci3 != null) {
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            abstractC1638210sci3.setContainerVisible(z2);
        }
        AbstractC1638210sci abstractC1638210sci4 = this.c;
        if (abstractC1638210sci4 == null) {
            return;
        }
        if (i2 != 0) {
            z3 = false;
        }
        abstractC1638210sci4.LJIIJJI(z3);
    }

    public static void th(NormalGiftMessage normalGiftMessage, int i, String str, String str2, ILiteGiftProtocol iLiteGiftProtocol) {
        IGiftMessage iGiftMessageLJIILLIIL;
        IGift gift;
        String strLJJIIJ;
        int i2;
        long id;
        InterfaceC1162204Zt<C1642320sjL> interfaceC1162204ZtWl1;
        C1642320sjL value;
        IGiftMessage iGiftMessageLJIILLIIL2;
        GiftTrayInfo trayInfo;
        IGiftMessage iGiftMessageLJIILLIIL3;
        IGift iGiftLIZJ;
        IGift iGiftLIZJ2;
        InterfaceC1702306eo<C1638800sdf> interfaceC1702306eoZl1;
        InterfaceC1702306eo<C1638800sdf> interfaceC1702306eoZl12;
        if (normalGiftMessage != null && (iGiftMessageLJIILLIIL3 = normalGiftMessage.LJIILLIIL()) != null) {
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1702306eoZl12 = giftContextLIZIZ.zl1()) != null && interfaceC1702306eoZl12.getValue() != null) {
                iGiftLIZJ = GiftUtilsKt.LIZJ(iGiftMessageLJIILLIIL3);
                if (iGiftLIZJ == null) {
                    iGiftLIZJ = (IGift) ((FlexModel) C21248617yr.LIZLLL(IGift.class));
                }
            } else {
                iGiftLIZJ = null;
            }
            iGiftMessageLJIILLIIL3.setGift(iGiftLIZJ);
            if (iGiftMessageLJIILLIIL3.getGift() == null) {
                GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ2 != null && (interfaceC1702306eoZl1 = giftContextLIZIZ2.zl1()) != null && interfaceC1702306eoZl1.getValue() != null) {
                    iGiftLIZJ2 = GiftUtilsKt.LIZJ(iGiftMessageLJIILLIIL3);
                    if (iGiftLIZJ2 == null) {
                        iGiftLIZJ2 = (IGift) ((FlexModel) C21248617yr.LIZLLL(IGift.class));
                    }
                } else {
                    iGiftLIZJ2 = null;
                }
                iGiftMessageLJIILLIIL3.setGift(iGiftLIZJ2);
            }
        }
        if (normalGiftMessage instanceof C1638570sdI) {
            gift = GiftManagerKt.LJIIIIZZ(normalGiftMessage.b, null);
        } else if (normalGiftMessage == null || (iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) == null) {
            return;
        } else {
            gift = iGiftMessageLJIILLIIL.getGift();
        }
        if (gift != null) {
            Bundle bundle = new Bundle();
            bundle.putString("gift_show_from", "tab");
            if (normalGiftMessage == null || (iGiftMessageLJIILLIIL2 = normalGiftMessage.LJIILLIIL()) == null || (trayInfo = iGiftMessageLJIILLIIL2.getTrayInfo()) == null || (strLJJIIJ = trayInfo.getToast()) == null) {
                strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a7b7, gift.getName());
            }
            GiftContext giftContextLIZIZ3 = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ3 != null && (interfaceC1162204ZtWl1 = giftContextLIZIZ3.wl1()) != null && (value = interfaceC1162204ZtWl1.getValue()) != null) {
                i2 = value.LIZJ;
            } else {
                i2 = 0;
            }
            RxBus rxBusLIZJ = RxBus.LIZJ();
            if (iLiteGiftProtocol != null) {
                id = iLiteGiftProtocol.getId();
            } else {
                id = gift.getId();
            }
            Intrinsics.checkNotNull(strLJJIIJ);
            rxBusLIZJ.LIZ(new WannaSendGiftEvent((IBaseUser) null, new LocateGiftInfo(i2, id, strLJJIIJ, 1, true, i, str, str2, ""), bundle, "", i2, (JSONObject) null));
        }
    }
}
