package com.bytedance.android.livesdk.gift.platform.core.manager;

import X.C1486800ogV;
import X.C15979067i;
import X.C1638550sdG;
import X.C1646440spz;
import X.C1650630swk;
import X.C658270Pl8;
import X.InterfaceC1486810ogW;
import X.InterfaceC15980067j;
import X.InterfaceC1638830sdi;
import X.InterfaceC1638840sdj;
import X.InterfaceC1642330sjM;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.gift.GiftType;
import com.bytedance.android.livesdk.chatroom.event.NormalGiftEndEvent;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftEffectManager;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftRoomEffectSwitchService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.message.model.IAssetMessage;
import com.bytedance.android.livesdk.message.model.IBindingGiftMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftEffectManager {
    public static WeakReference<DataCenter> LIZIZ;
    public static long LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LIZ = true;
    public static final CompositeDisposable LJFF = new CompositeDisposable();
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(164));

    public static boolean LIZ(IBaseUser iBaseUser) {
        if (iBaseUser == null) {
            return true;
        }
        return !Intrinsics.areEqual(iBaseUser.getIdString(), ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString());
    }

    @JvmStatic
    public static final boolean LIZIZ(IRoom iRoom, Object obj) throws Resources.NotFoundException {
        Integer numValueOf;
        IGift iGiftLJIIIIZZ;
        DataCenter dataCenter;
        if ((LIZ && !LIZLLL) || LJ || obj == null) {
            return false;
        }
        IBaseUser fromUser = null;
        if (obj instanceof IGiftMessage) {
            IGiftMessage iGiftMessage = (IGiftMessage) obj;
            if (!iGiftMessage.isBannedInChat() && LIZ(iGiftMessage.getFromUser()) && iRoom != null) {
                IGift gift = iGiftMessage.getGift();
                if (gift != null) {
                    numValueOf = Integer.valueOf(gift.getType());
                } else {
                    numValueOf = null;
                }
                if (GiftManagerKt.LJIJ(numValueOf) == GiftType.NORMAL_GIFT && iGiftMessage.getRepeatEnd() == 1) {
                    ICommonMessageData commonData = iGiftMessage.getCommonData();
                    C1638550sdG c1638550sdG = new C1638550sdG();
                    IGift gift2 = iGiftMessage.getGift();
                    if (gift2 != null) {
                        NormalGiftMessage normalGiftMessageLIZ = c1638550sdG.LIZ(iGiftMessage, gift2, iRoom.getOwner(), true);
                        NormalGiftEndEvent normalGiftEndEvent = new NormalGiftEndEvent(normalGiftMessageLIZ.b, normalGiftMessageLIZ.e, normalGiftMessageLIZ.q);
                        normalGiftEndEvent.LJIIL = commonData;
                        normalGiftEndEvent.LJIILIIL = iGiftMessage.isBannedInChat();
                        normalGiftEndEvent.LJIIIIZZ = iGiftMessage.getGiftTimeStamp();
                        normalGiftEndEvent.LJIIIZ = iGiftMessage.getReceiveTime();
                        normalGiftEndEvent.LJIILJJIL = iGiftMessage.getPublicAreaCommon();
                        normalGiftEndEvent.LJIIJ = iGiftMessage.getUseRoomMessage();
                        if (iGiftMessage.getClientGiftSource() == 1 && iGiftMessage.getGift() != null) {
                            iGiftLJIIIIZZ = iGiftMessage.getGift();
                        } else {
                            iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(iGiftMessage.getGiftId(), null);
                        }
                        if (iGiftLJIIIIZZ == null || iGiftLJIIIIZZ.getType() != 8) {
                            normalGiftEndEvent.setGift(iGiftLJIIIIZZ);
                            WeakReference<DataCenter> weakReference = LIZIZ;
                            if (weakReference != null && (dataCenter = weakReference.get()) != null) {
                                dataCenter.lambda$put$1("data_normal_gift_end_event", normalGiftEndEvent);
                            }
                        }
                    }
                }
            }
            return LIZ(iGiftMessage.getFromUser());
        }
        if (obj instanceof IBindingGiftMessage) {
            IGiftMessage giftMessage = ((IBindingGiftMessage) obj).getGiftMessage();
            if (giftMessage != null) {
                fromUser = giftMessage.getFromUser();
            }
            return LIZ(fromUser);
        }
        if (obj instanceof IAssetMessage) {
            return LIZ(((IAssetMessage) obj).getFromUser());
        }
        if (!(obj instanceof NormalGiftMessage)) {
            return false;
        }
        return LIZ(((NormalGiftMessage) obj).e);
    }

    public static void LIZJ(Context context, DataCenter dataCenter, long j) {
        Object objLJFF;
        WeakReference<DataCenter> weakReference;
        DataCenter dataCenter2;
        DataCenter dataCenter3;
        WeakReference<DataCenter> weakReference2;
        DataCenter dataCenter4;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        Disposable disposableSubscribe = ((InterfaceC1638840sdj) C658270Pl8.LIZ(InterfaceC1638840sdj.class)).bt0().subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(184), 223), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(135), 223));
        CompositeDisposable compositeDisposable = LJFF;
        RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        RxUtilKt.LIZIZ(((InterfaceC1638830sdi) C658270Pl8.LIZ(InterfaceC1638830sdi.class)).mX().subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(185), 223), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(136), 223)), compositeDisposable);
        LIZIZ = new WeakReference<>(dataCenter);
        new WeakReference(context);
        boolean zLIZIZ = true;
        if (LIZJ != j) {
            LIZ = true;
        }
        LJ = false;
        LIZLLL = false;
        LIZJ = j;
        Lazy lazy = LJI;
        dataCenter.removeObserver("cmd_gift_effect_is_open", (Observer) lazy.getValue());
        dataCenter.lambda$put$1("cmd_gift_effect_is_open", Boolean.valueOf(LIZ));
        WeakReference<DataCenter> weakReference3 = LIZIZ;
        if (weakReference3 != null) {
            weakReference3.get();
        }
        if (!GiftUtilsKt.LJIIZILJ()) {
            dataCenter.observe("cmd_gift_effect_is_open", (Observer) lazy.getValue());
        }
        C15979067i c15979067i = InterfaceC15980067j.LJJLIL;
        c15979067i.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && interfaceC1642330sjM.isAnchor() && (weakReference2 = LIZIZ) != null && (dataCenter4 = weakReference2.get()) != null) {
            dataCenter4.observe("cmd_widget_loaded", new Observer() { // from class: X.0sdm
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    DataCenter dataCenter5;
                    if (!((C1638880sdn) C1646460sq1.LIZJ.getValue(null, C1646460sq1.LIZ[1])).LIZ()) {
                        C1649330sue.LJJLI.setValue(null, C1649330sue.LIZ[57], Boolean.TRUE);
                    }
                    WeakReference<DataCenter> weakReference4 = GiftEffectManager.LIZIZ;
                    if (weakReference4 != null && (dataCenter5 = weakReference4.get()) != null) {
                        dataCenter5.lambda$put$1("cmd_toggle_gift_video_view", Boolean.valueOf(C1649330sue.LJIJJ()));
                    }
                }
            });
        }
        c15979067i.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if ((interfaceC1642330sjM2 != null && interfaceC1642330sjM2.isAnchor()) || !C1646440spz.LJIIIZ().LIZJ()) {
            return;
        }
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftRoomEffectSwitchService.class);
        } else {
            objLJFF = null;
        }
        GiftRoomEffectSwitchService giftRoomEffectSwitchService = (GiftRoomEffectSwitchService) objLJFF;
        if (giftRoomEffectSwitchService != null) {
            zLIZIZ = giftRoomEffectSwitchService.LIZIZ();
        }
        LIZ = zLIZIZ;
        WeakReference<DataCenter> weakReference4 = LIZIZ;
        if ((weakReference4 != null && (dataCenter3 = weakReference4.get()) != null && Intrinsics.areEqual(dataCenter3.get("cmd_gift_effect_is_open", (String) Boolean.TRUE), Boolean.valueOf(zLIZIZ))) || (weakReference = LIZIZ) == null || (dataCenter2 = weakReference.get()) == null) {
            return;
        }
        dataCenter2.lambda$put$1("cmd_gift_effect_is_open", Boolean.valueOf(zLIZIZ));
    }
}
