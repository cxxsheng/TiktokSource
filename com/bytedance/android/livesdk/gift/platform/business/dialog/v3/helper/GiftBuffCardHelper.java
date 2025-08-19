package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.AbstractC21117617dj;
import X.C1641980sin;
import X.C1643770slg;
import X.C1651860syj;
import X.C1651930syq;
import X.C1652290szQ;
import X.C1652300szR;
import X.C1652520szn;
import X.C21102117bE;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108217cD;
import X.C21201217rD;
import X.C21201317rE;
import X.C21201417rF;
import X.C21248617yr;
import X.InterfaceC1643320skx;
import X.InterfaceC1643410sl6;
import X.InterfaceC21102317bG;
import X.InterfaceC21117017dd;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model.ImageType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftBuffCardBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftBuffCardViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDIYCardBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDIYViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class GiftBuffCardHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* loaded from: classes27.dex */
    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:49:0x00b8  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static X.C1652300szR LJFF(com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo r9) {
            /*
                Method dump skipped, instructions count: 252
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper.GiftBuffCardHelper.Companion.LJFF(com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo):X.0szR");
        }

        public static C1652300szR LIZLLL(IImageModel iImageModel, IImageModel iImageModel2) {
            ImageType imageType;
            if (iImageModel2 != null) {
                imageType = ImageType.DynamicImage;
            } else {
                imageType = ImageType.ImageModel;
            }
            return new C1652300szR(imageType, iImageModel, iImageModel2, null, 8);
        }

        public static IGift LJI(C21102117bE c21102117bE, GiftVerticalState verticalState) {
            C1651860syj iconModel;
            Intrinsics.checkNotNullParameter(c21102117bE, "<this>");
            Intrinsics.checkNotNullParameter(verticalState, "verticalState");
            InterfaceC21102317bG businessState = verticalState.toBusinessState((AbstractC1652270szO) c21102117bE);
            if ((businessState instanceof GiftListBusinessState.GiftSelected) && (iconModel = ((GiftListBusinessState.GiftSelected) businessState).getIconModel()) != null) {
                return iconModel.LIZ;
            }
            return null;
        }

        public static C1652520szn LJIIIIZZ(DIYGiftCardInfo dIYGiftCardInfo, IGift iGift) {
            long id;
            if (dIYGiftCardInfo == null) {
                return null;
            }
            C1652300szR c1652300szRLJFF = LJFF(dIYGiftCardInfo);
            if (iGift != null) {
                id = iGift.getId();
            } else {
                id = 0;
            }
            return new C1652520szn(dIYGiftCardInfo, c1652300szRLJFF, id);
        }

        public static boolean LIZ(DIYGiftCardInfo dIYGiftCardInfo, DIYGiftCardInfo dIYGiftCardInfo2) {
            if (dIYGiftCardInfo == null || dIYGiftCardInfo2 == null) {
                return false;
            }
            if (!C1651930syq.LJI(C1651930syq.LJFF(dIYGiftCardInfo), C1651930syq.LJFF(dIYGiftCardInfo2))) {
                if (TextUtils.isEmpty(dIYGiftCardInfo.getCardName()) || TextUtils.isEmpty(dIYGiftCardInfo2.getCardName()) || !TextUtils.equals(dIYGiftCardInfo.getCardName(), dIYGiftCardInfo2.getCardName())) {
                    return false;
                }
                return true;
            }
            return true;
        }

        public static C1652290szQ LJII(IGiftBuffInfo iGiftBuffInfo, IGift iGift) {
            IImageModel image;
            long id;
            if (iGiftBuffInfo == null) {
                return null;
            }
            IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(iGiftBuffInfo.getBuffGiftId(), null);
            if (iGiftLJIIIIZZ == null || (image = iGiftLJIIIIZZ.getImage()) == null) {
                image = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
            }
            IImageModel dynamicGiftIcon = iGiftBuffInfo.getDynamicGiftIcon();
            if (iGift != null) {
                id = iGift.getId();
            } else {
                id = 0;
            }
            return new C1652290szQ(iGiftBuffInfo, image, dynamicGiftIcon, id);
        }

        public static C1652520szn LJ(C21102717bK c21102717bK, GiftVerticalState verticalState) {
            Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
            Intrinsics.checkNotNullParameter(verticalState, "verticalState");
            C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
            boolean z = false;
            Object obj = 0;
            InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ.LIZ(c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(101)), AFLambdaS402S0000000_43.get$arr$(102)).LIZ.invoke();
            if (interfaceC21117017dd != null) {
                AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
                try {
                    Object objLIZJ = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                    int i = ((AbstractC21117617dj) interfaceC21117017dd).c;
                    Object obj2 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                    if (obj2 != null) {
                        obj = obj2;
                    }
                    if (i > ((Number) obj).intValue()) {
                        z = true;
                    }
                    C21102117bE c21102117bE = C21102117bE.LIZ;
                    c21102117bE.getClass();
                    InterfaceC21102317bG businessState = ((GiftDIYViewState) objLIZJ).toBusinessState(c21102117bE);
                    if (businessState instanceof GiftDIYCardBusinessState.DIYSelected) {
                        return new C1652520szn((DIYGiftCardInfo) AbstractC1652570szs.LIZIZ(((GiftDIYCardBusinessState.DIYSelected) businessState).getDiyCard().getDiyCardInfo()), LJFF((DIYGiftCardInfo) AbstractC1652570szs.LIZIZ(((GiftDIYCardBusinessState.DIYSelected) businessState).getDiyCard().getDiyCardInfo())), ((GiftDIYCardBusinessState.DIYSelected) businessState).getOriginId());
                    }
                    if (z) {
                        c21102717bK.LIZIZ();
                    }
                    return null;
                } finally {
                    c21102717bK.LIZJ.put(interfaceC21117017dd, Integer.valueOf(abstractC21117617dj.c));
                }
            }
            return null;
        }

        public static Pair LIZIZ(int i, IImageModel iImageModel, IImageModel iImageModel2) {
            return TuplesKt.to(Integer.valueOf(i), LIZLLL(iImageModel, iImageModel2));
        }

        public static C1652290szQ LIZJ(C21102717bK c21102717bK, C1643770slg giftListService, GiftVerticalState verticalState) {
            IImageModel image;
            long id;
            Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
            Intrinsics.checkNotNullParameter(giftListService, "giftListService");
            Intrinsics.checkNotNullParameter(verticalState, "verticalState");
            C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
            C21108217cD c21108217cDLIZ = c21108117cCLIZ.LIZ(c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(99)), AFLambdaS402S0000000_43.get$arr$(100));
            boolean z = false;
            Object obj = 0;
            InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) c21108217cDLIZ.LIZ.invoke();
            if (interfaceC21117017dd == null) {
                return null;
            }
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
            try {
                Object objLIZJ = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                int i = ((AbstractC21117617dj) interfaceC21117017dd).c;
                Object obj2 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                if (obj2 != null) {
                    obj = obj2;
                }
                if (i > ((Number) obj).intValue()) {
                    z = true;
                }
                C21102117bE c21102117bE = C21102117bE.LIZ;
                c21102117bE.getClass();
                InterfaceC21102317bG businessState = ((GiftBuffCardViewState) objLIZJ).toBusinessState(c21102117bE);
                if (businessState instanceof GiftBuffCardBusinessState.BuffSelected) {
                    IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(((IGiftBuffInfo) AbstractC1652570szs.LIZIZ(((GiftBuffCardBusinessState.BuffSelected) businessState).getBuffCard().getBuffInfo())).getBuffGiftId(), null);
                    IGiftBuffInfo iGiftBuffInfo = (IGiftBuffInfo) AbstractC1652570szs.LIZIZ(((GiftBuffCardBusinessState.BuffSelected) businessState).getBuffCard().getBuffInfo());
                    if (iGiftLJIIIIZZ == null || (image = iGiftLJIIIIZZ.getImage()) == null) {
                        image = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
                    }
                    IImageModel dynamicGiftIcon = ((IGiftBuffInfo) AbstractC1652570szs.LIZIZ(((GiftBuffCardBusinessState.BuffSelected) businessState).getBuffCard().getBuffInfo())).getDynamicGiftIcon();
                    IGift iGiftLJI = LJI(c21102117bE, verticalState);
                    if (iGiftLJI != null) {
                        id = iGiftLJI.getId();
                    } else {
                        id = 0;
                    }
                    return new C1652290szQ(iGiftBuffInfo, image, dynamicGiftIcon, id);
                }
                if (z) {
                    c21102717bK.LIZIZ();
                }
                return null;
            } finally {
                c21102717bK.LIZJ.put(interfaceC21117017dd, Integer.valueOf(abstractC21117617dj.c));
            }
        }

        public static boolean LJIIIZ(IGiftBuffInfo buffInfo, IGift originGift, boolean z, InterfaceC1643320skx giftListRepository, C1643770slg giftListService) {
            IGift iGiftH1;
            Intrinsics.checkNotNullParameter(buffInfo, "buffInfo");
            Intrinsics.checkNotNullParameter(originGift, "originGift");
            Intrinsics.checkNotNullParameter(giftListRepository, "giftListRepository");
            Intrinsics.checkNotNullParameter(giftListService, "giftListService");
            if (z) {
                IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(buffInfo.getBuffGiftId(), null);
                if (iGiftLJIIIIZZ != null) {
                    if (C1641980sin.LJIIIIZZ(iGiftLJIIIIZZ.getPrimaryEffectId()) || C21201317rE.LIZIZ() || C21201217rD.LJIIIIZZ().getEnable()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            long buffGiftId = buffInfo.getBuffGiftId();
            GiftManagerKt giftManagerKt = GiftManagerKt.LIZ;
            if (buffGiftId <= 0 || (iGiftH1 = giftListRepository.h1(buffGiftId, null)) == null) {
                return false;
            }
            C21201417rF.LIZ.getClass();
            if (((Boolean) C21201417rF.LJIL.getValue()).booleanValue() || ((InterfaceC1643410sl6) C21201417rF.LJJ.getValue()).getEnable() || C1641980sin.LJIIIIZZ(iGiftH1.getPrimaryEffectId())) {
                return true;
            }
            return false;
        }
    }
}
