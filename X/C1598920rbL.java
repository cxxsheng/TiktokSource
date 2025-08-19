package X;

import Y.AConsumerS106S0100000_19;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.interactivity.api.comment.data.IntercomChangeSyncData;
import com.bytedance.android.livesdk.interactivity.api.medialink.IMediaLinkOutService;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.revenue.service.interactivity.RevMockMessageSource;
import com.bytedance.android.livesdk.revenue.util.DataContextUtilsKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rbL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598920rbL implements InterfaceC1636030sZC, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1636030sZC
    public final void EG() {
        C1576360r0x.LJ();
    }

    @Override // X.InterfaceC1636030sZC
    public final void mY0() {
        C1576360r0x.LIZLLL();
    }

    @Override // X.InterfaceC1636030sZC
    public final Integer QC0() {
        C1576350r0w c1576350r0wLIZ = C1576360r0x.LIZ();
        if (c1576350r0wLIZ != null) {
            return Integer.valueOf(c1576350r0wLIZ.LJIIIZ);
        }
        return null;
    }

    @Override // X.InterfaceC1636030sZC
    public final Integer c21() {
        C1576350r0w c1576350r0wLIZ = C1576360r0x.LIZ();
        if (c1576350r0wLIZ != null) {
            return Integer.valueOf(c1576350r0wLIZ.LJIIIIZZ);
        }
        return null;
    }

    @Override // X.InterfaceC1636030sZC
    public final void ti1() {
        InterfaceC957230auM interfaceC957230auMLIZ = C946120acR.LIZ();
        if (interfaceC957230auMLIZ != null) {
            interfaceC957230auMLIZ.RS();
        }
    }

    @Override // X.InterfaceC1636030sZC
    public final InterfaceC1162204Zt<Integer> B20() {
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null) {
            return (InterfaceC1162204Zt) c1593530rSeLIZ.s.LIZ(c1593530rSeLIZ, C1593530rSe.B[17]);
        }
        return null;
    }

    @Override // X.InterfaceC1636030sZC
    public final C1598940rbN SH0() {
        IMediaLinkOutService iMediaLinkOutService = (IMediaLinkOutService) ServiceManager.getService(IMediaLinkOutService.class);
        if (iMediaLinkOutService != null) {
            return new C1598940rbN(iMediaLinkOutService);
        }
        return null;
    }

    @Override // X.InterfaceC1636030sZC
    public final Integer SL() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtHl1;
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null && (interfaceC1162204ZtHl1 = c1593530rSeLIZ.hl1()) != null) {
            return interfaceC1162204ZtHl1.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC1636030sZC
    public final Boolean g0() {
        WRDSSettingItem<IntercomChangeSyncData> wRDSSettingItemAl1;
        IntercomChangeSyncData intercomChangeSyncDataLIZJ;
        C1580630r7q c1580630r7qLJFF = C1578090r3k.LJFF();
        if (c1580630r7qLJFF != null && (wRDSSettingItemAl1 = c1580630r7qLJFF.al1()) != null && (intercomChangeSyncDataLIZJ = wRDSSettingItemAl1.LIZJ()) != null) {
            return Boolean.valueOf(intercomChangeSyncDataLIZJ.isInIntercom());
        }
        return null;
    }

    @Override // X.InterfaceC1636030sZC
    public final Integer l60() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtGl1;
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null && (interfaceC1162204ZtGl1 = c1593530rSeLIZ.gl1()) != null) {
            return interfaceC1162204ZtGl1.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC1636030sZC
    public final InterfaceC1162204Zt<Integer> pO0() {
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null) {
            return c1593530rSeLIZ.hl1();
        }
        return null;
    }

    @Override // X.InterfaceC1636030sZC
    public final InterfaceC1162204Zt<C959740ayP> qL() {
        InterfaceC1162204Zt interfaceC1162204Zt;
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) c1593530rSeLIZ.r.LIZ(c1593530rSeLIZ, C1593530rSe.B[16])) != null) {
            return DataContextUtilsKt.LIZIZ(interfaceC1162204Zt, new InterfaceC1630080sPb<C962410b2i, C959740ayP>() { // from class: X.0rbM
                @Override // X.InterfaceC1630080sPb
                public final C959740ayP LIZ(C962410b2i c962410b2i) {
                    C962410b2i x = c962410b2i;
                    Intrinsics.checkNotNullParameter(x, "x");
                    return new C959740ayP(x.LIZ, x.LIZIZ);
                }

                @Override // X.InterfaceC1630080sPb
                public final C962410b2i LIZIZ(C959740ayP c959740ayP) {
                    C959740ayP y = c959740ayP;
                    Intrinsics.checkNotNullParameter(y, "y");
                    return new C962410b2i(y.LIZ, y.LIZIZ);
                }
            });
        }
        return null;
    }

    @Override // X.InterfaceC1636030sZC
    public final Disposable xl0(AObjectS332S0100000_43 callback) {
        WRDSSettingItem<IntercomChangeSyncData> wRDSSettingItemAl1;
        Observable<C1608610rqy<IntercomChangeSyncData>> observableLIZIZ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1580630r7q c1580630r7qLJFF = C1578090r3k.LJFF();
        if (c1580630r7qLJFF != null && (wRDSSettingItemAl1 = c1580630r7qLJFF.al1()) != null && (observableLIZIZ = wRDSSettingItemAl1.LIZIZ()) != null) {
            return observableLIZIZ.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS916S0100000_32((Function1) callback, 948), 22));
        }
        return null;
    }

    @Override // X.InterfaceC1636030sZC
    public final void O70(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        InterfaceC957230auM interfaceC957230auMLIZ = C946120acR.LIZ();
        if (interfaceC957230auMLIZ != null) {
            interfaceC957230auMLIZ.oI0(context, schema);
        }
    }

    @Override // X.InterfaceC1636030sZC
    public final void w90(RevMockMessageSource mockBy, ISendGiftResult iSendGiftResult) {
        ILiteGiftProtocol iLiteGiftProtocolFindLiteGiftById;
        IImageModel image;
        Intrinsics.checkNotNullParameter(mockBy, "mockBy");
        if (C0UIF.LIZ[mockBy.ordinal()] == 1) {
            if (iSendGiftResult != null) {
                if (iSendGiftResult.getClientGiftSource() == 1 && iSendGiftResult.getGift() != null) {
                    iLiteGiftProtocolFindLiteGiftById = iSendGiftResult.getGift();
                } else {
                    iLiteGiftProtocolFindLiteGiftById = ((IGiftCoreService) ServiceManager.LJIIJ(IGiftCoreService.class)).findLiteGiftById(iSendGiftResult.getGiftId());
                }
                RxBus rxBusLIZJ = RxBus.LIZJ();
                String comment = iSendGiftResult.getComment();
                IText displayText = iSendGiftResult.getDisplayText();
                if (iLiteGiftProtocolFindLiteGiftById != null) {
                    image = iLiteGiftProtocolFindLiteGiftById.getImage();
                } else {
                    image = null;
                }
                rxBusLIZJ.LIZ(new C1575650qzo(comment, displayText, image));
                return;
            }
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.InterfaceC1636030sZC
    public final void jm0(String giftUniqueKey, boolean z, IImageModel iImageModel, String giftDescription, int i, long j, String giftComboCount, boolean z2, boolean z3, long j2) {
        Intrinsics.checkNotNullParameter(giftUniqueKey, "giftUniqueKey");
        Intrinsics.checkNotNullParameter(giftDescription, "giftDescription");
        Intrinsics.checkNotNullParameter(giftComboCount, "giftComboCount");
        RxBus rxBusLIZJ = RxBus.LIZJ();
        Intrinsics.checkNotNull(iImageModel, "null cannot be cast to non-null type com.bytedance.android.live.base.model.ImageModel");
        rxBusLIZJ.LIZ(new C1598860rbF(giftUniqueKey, z, iImageModel, giftDescription, i, j, giftComboCount, z2));
    }
}
