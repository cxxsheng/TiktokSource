package com.bytedance.android.livesdk.gift.platform.core.giftlist;

import X.C07VH;
import X.C1486800ogV;
import X.C15979067i;
import X.C1641370sho;
import X.C1643340skz;
import X.C1643430sl8;
import X.C1643540slJ;
import X.C21127317fI;
import X.C21201217rD;
import X.C21201417rF;
import X.C21223317um;
import X.InterfaceC15980067j;
import X.InterfaceC1610706Cg;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643410sl6;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetsUtils;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftListFilterService implements InterfaceC1610706Cg, C07VH {
    public final AssetsService a;
    public final C21127317fI b;
    public final InterfaceC1642330sjM c;
    public final boolean d;
    public boolean e;
    public final Lazy f;
    public int g;
    public final List<Long> h;
    public final InterfaceC1643410sl6 i;
    public IRoom j;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final boolean LIZLLL(IGift iGift) {
        AssetsService assetsService;
        IAssetsModel iAssetsModelWa;
        C1643430sl8.LIZ.getClass();
        if (C1643430sl8.LJI && this.j != null) {
            return true;
        }
        InterfaceC1642330sjM interfaceC1642330sjM = this.c;
        if (interfaceC1642330sjM != null && interfaceC1642330sjM.getRoom() != null) {
            return true;
        }
        AssetsService assetsService2 = this.a;
        Intrinsics.checkNotNullParameter(iGift, "<this>");
        Intrinsics.checkNotNullParameter(assetsService2, "assetsService");
        if (iGift.getType() != 2 && iGift.getType() != 8 && iGift.getType() != 11 && iGift.getType() != 13) {
            return true;
        }
        C21201417rF.LIZ.getClass();
        boolean zLJ = C21201417rF.LJ();
        Iterator<Long> it = iGift.getAssetIds().iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            if (zLJ) {
                assetsService = assetsService2;
            } else {
                assetsService = (AssetsService) C1486800ogV.LIZ(AssetsService.class);
            }
            if (!assetsService.V9(jLongValue)) {
                return true;
            }
            if (zLJ) {
                iAssetsModelWa = assetsService2.Wa(jLongValue);
            } else {
                iAssetsModelWa = ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).Wa(jLongValue);
            }
            if (iAssetsModelWa != null && iAssetsModelWa.getResourceType() == 8) {
                return false;
            }
        }
        return true;
    }

    public final boolean LIZ(IGift iGift) {
        boolean zLJ;
        int resourceType;
        IAssetsModel iAssetsModelWa = this.a.Wa(iGift.getPrimaryEffectId());
        int resourceType2 = 4;
        if (iGift.getType() == 4) {
            if (((Boolean) this.f.getValue()).booleanValue()) {
                zLJ = this.e;
            } else {
                zLJ = C1641370sho.LJ();
            }
            if (zLJ && !this.a.V9(iGift.getPrimaryEffectId()) && iGift.getGiftSource() != 1) {
                int type = iGift.getType();
                if (iAssetsModelWa != null) {
                    resourceType = iAssetsModelWa.getResourceType();
                } else {
                    resourceType = 0;
                }
                if (LJIIJ(type, resourceType, iGift.getId()) || this.d) {
                    return true;
                }
                if (!((ArrayList) this.h).contains(Long.valueOf(iGift.getPrimaryEffectId()))) {
                    ((ArrayList) this.h).add(Long.valueOf(iGift.getPrimaryEffectId()));
                }
                return false;
            }
        }
        if (this.d) {
            iGift.setFreeDisplay(true);
            return true;
        }
        if (iGift.getType() == 2 || iGift.getType() == 8 || iGift.getType() == 11 || iGift.getType() == 13 || iGift.getType() == 15) {
            Iterator<Long> it = iGift.getAssetIds().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                long jLongValue = it.next().longValue();
                IAssetsModel iAssetsModelWa2 = this.a.Wa(jLongValue);
                if (iAssetsModelWa2 != null && iAssetsModelWa2.getDownloadType() == 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("打开礼物面板直接展示懒下载礼物，资源id：");
                    sb.append(jLongValue);
                    C21223317um.LIZ("GiftListFilterHelper", StringBuilderCache.release(sb));
                    if (!this.a.V9(jLongValue)) {
                        iGift.setFreeDisplay(true);
                    }
                } else {
                    List<Long> optionalAssetIds = iGift.getOptionalAssetIds();
                    if (optionalAssetIds == null || !optionalAssetIds.contains(Long.valueOf(jLongValue))) {
                        if (!this.a.V9(jLongValue)) {
                            int type2 = iGift.getType();
                            if (iAssetsModelWa != null) {
                                resourceType2 = iAssetsModelWa.getResourceType();
                            }
                            if (LJIIJ(type2, resourceType2, iGift.getId())) {
                                iGift.setFreeDisplay(true);
                                return true;
                            }
                            Iterator<Long> it2 = iGift.getAssetIds().iterator();
                            while (it2.hasNext()) {
                                long jLongValue2 = it2.next().longValue();
                                String strUi = this.a.Ui(jLongValue2);
                                if (strUi != null) {
                                    this.b.LJIILIIL(jLongValue2, strUi, true);
                                    if (!((ArrayList) this.h).contains(Long.valueOf(jLongValue2))) {
                                        ((ArrayList) this.h).add(Long.valueOf(jLongValue2));
                                    }
                                }
                            }
                            this.g++;
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public GiftListFilterService(AssetsService assetsService, C21127317fI resourceRecordService) {
        boolean zIsAnchor;
        Intrinsics.checkNotNullParameter(assetsService, "assetsService");
        Intrinsics.checkNotNullParameter(resourceRecordService, "resourceRecordService");
        this.a = assetsService;
        this.b = resourceRecordService;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        this.c = interfaceC1642330sjM;
        boolean z = AssetsUtils.LIZIZ;
        if (interfaceC1642330sjM != null) {
            zIsAnchor = interfaceC1642330sjM.isAnchor();
        } else {
            zIsAnchor = false;
        }
        this.d = AssetsUtils.LIZIZ(zIsAnchor);
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(162));
        this.h = new ArrayList();
        new C1643340skz();
        this.i = C21201217rD.LJIIIIZZ();
    }

    public final boolean LJIIIZ(IGift iGift, ReceiverType receiverType) {
        int i;
        if (iGift == null) {
            return true;
        }
        if (receiverType == null || ((i = C1643540slJ.LIZ[receiverType.ordinal()]) != 1 && i != 2)) {
            if (iGift.isDisplayedOnPanel() && LIZLLL(iGift) && LIZ(iGift) && iGift.isForLinkMic()) {
                return true;
            }
            return false;
        }
        if (iGift.isDisplayedOnPanel() && LIZLLL(iGift) && LIZ(iGift)) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJ(int i, int i2, long j) {
        if (!this.i.getEnable()) {
            return false;
        }
        List<Long> notSupportGiftId = this.i.getNotSupportGiftId();
        if ((notSupportGiftId != null && notSupportGiftId.contains(Long.valueOf(j))) || this.i.getNotSupportGiftType().contains(Integer.valueOf(i)) || this.i.getNotSupportAssetType().contains(Integer.valueOf(i2))) {
            return false;
        }
        return true;
    }
}
