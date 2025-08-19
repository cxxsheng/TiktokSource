package X;

import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetsUtils;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0skt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643280skt {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        if (!((Boolean) C1646420spx.LJIIJ.getValue(null, C1646420spx.LIZ[9])).booleanValue()) {
            return;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            interfaceC1642330sjM.ys();
            interfaceC1642330sjM.isGameRoom();
            interfaceC1642330sjM.Nu0();
        }
        ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getCurrentScene();
    }

    @JvmStatic
    public static final void LJ(Collection<? extends IGift> collection) {
        IGift iGift;
        if (collection == null) {
            return;
        }
        Iterator<? extends IGift> it = collection.iterator();
        while (it.hasNext()) {
            IGift next = it.next();
            if ((next instanceof IGift) && (iGift = next) != null && !iGift.isDisplayedOnPanel()) {
                it.remove();
            }
        }
    }

    public static void LIZIZ(Collection collection) {
        IGift iGift;
        if (collection == null) {
            return;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || interfaceC1642330sjM.getRoom() == null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if ((next instanceof IGift) && (iGift = (IGift) next) != null) {
                    GiftManagerKt giftManagerKt = GiftManagerKt.LIZ;
                    long id = iGift.getId();
                    giftManagerKt.getClass();
                    if (GiftManagerKt.LJJIFFI(id)) {
                        it.remove();
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final int LIZLLL(Collection<? extends IGift> collection, boolean z, Function1<? super IGift, Unit> function1) {
        IGift iGift;
        if (collection == null) {
            return 0;
        }
        int iLJFF = LJFF(collection, z, function1);
        Iterator<? extends IGift> it = collection.iterator();
        while (it.hasNext()) {
            IGift next = it.next();
            if ((next instanceof IGift) && (iGift = next) != null && !iGift.isForLinkMic()) {
                it.remove();
            }
        }
        return iLJFF;
    }

    @JvmStatic
    public static final int LJFF(Collection<? extends IGift> collection, boolean z, Function1<? super IGift, Unit> function1) {
        IGift iGift;
        int resourceType;
        List<Long> notSupportGiftId;
        List<Long> notSupportGiftId2;
        InterfaceC20992016yZ interfaceC20992016yZ;
        if (collection == null) {
            return 0;
        }
        int iLJIILL = C1646440spz.LJIILL();
        InterfaceC1643410sl6 interfaceC1643410sl6LJIIIIZZ = C21201217rD.LJIIIIZZ();
        if (iLJIILL <= 0 && (interfaceC20992016yZ = (InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)) != null) {
            interfaceC20992016yZ.isDeepCleanDowngrade();
        }
        LIZ();
        Iterator<? extends IGift> it = collection.iterator();
        boolean zLIZIZ = AssetsUtils.LIZIZ(z);
        AssetsService assetsService = (AssetsService) C1486800ogV.LIZ(AssetsService.class);
        C21127317fI c21127317fI = (C21127317fI) C1486800ogV.LIZ(C21127317fI.class);
        int i = 0;
        while (it.hasNext()) {
            IGift next = it.next();
            if ((next instanceof IGift) && (iGift = next) != null) {
                if (iGift.getId() == 998) {
                    it.remove();
                } else if (zLIZIZ) {
                    iGift.setFreeDisplay(true);
                } else {
                    int resourceType2 = -1;
                    if (iGift.getType() == 2 || iGift.getType() == 8 || iGift.getType() == 11 || iGift.getType() == 13 || iGift.getType() == 15) {
                        List<Long> assetIds = iGift.getAssetIds();
                        Iterator<Long> it2 = assetIds.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            long jLongValue = it2.next().longValue();
                            IAssetsModel iAssetsModelWa = assetsService.Wa(jLongValue);
                            if (iAssetsModelWa != null && iAssetsModelWa.getDownloadType() == 3) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("打开礼物面板直接展示懒下载礼物，资源id：");
                                sb.append(jLongValue);
                                C21223317um.LIZ("GiftListFilterHelper", StringBuilderCache.release(sb));
                                break;
                            }
                            List<Long> optionalAssetIds = iGift.getOptionalAssetIds();
                            if (optionalAssetIds == null || !optionalAssetIds.contains(Long.valueOf(jLongValue))) {
                                if (!assetsService.V9(jLongValue)) {
                                    if (interfaceC1643410sl6LJIIIIZZ.getEnable()) {
                                        IAssetsModel iAssetsModelWa2 = assetsService.Wa(iGift.getPrimaryEffectId());
                                        if (iAssetsModelWa2 != null) {
                                            resourceType = iAssetsModelWa2.getResourceType();
                                        } else {
                                            resourceType = -1;
                                        }
                                        if (interfaceC1643410sl6LJIIIIZZ.getNotSupportGiftType().contains(Integer.valueOf(iGift.getType())) || interfaceC1643410sl6LJIIIIZZ.getNotSupportAssetType().contains(Integer.valueOf(resourceType)) || ((notSupportGiftId = interfaceC1643410sl6LJIIIIZZ.getNotSupportGiftId()) != null && notSupportGiftId.contains(Long.valueOf(iGift.getId())))) {
                                            Iterator<Long> it3 = assetIds.iterator();
                                            while (it3.hasNext()) {
                                                long jLongValue2 = it3.next().longValue();
                                                String strUi = assetsService.Ui(jLongValue2);
                                                if (strUi != null) {
                                                    c21127317fI.LJIILIIL(jLongValue2, strUi, true);
                                                }
                                            }
                                        } else {
                                            iGift.setFreeDisplay(true);
                                        }
                                    }
                                    if (function1 != null) {
                                        function1.invoke(iGift);
                                    }
                                    it.remove();
                                    i++;
                                }
                            }
                        }
                    }
                    if (iGift.getType() == 4 && z && iGift.getGiftSource() != 1 && !assetsService.V9(iGift.getPrimaryEffectId())) {
                        if (interfaceC1643410sl6LJIIIIZZ.getEnable()) {
                            IAssetsModel iAssetsModelWa3 = assetsService.Wa(iGift.getPrimaryEffectId());
                            if (iAssetsModelWa3 != null) {
                                resourceType2 = iAssetsModelWa3.getResourceType();
                            }
                            if (interfaceC1643410sl6LJIIIIZZ.getNotSupportGiftType().contains(Integer.valueOf(iGift.getType())) || interfaceC1643410sl6LJIIIIZZ.getNotSupportAssetType().contains(Integer.valueOf(resourceType2)) || ((notSupportGiftId2 = interfaceC1643410sl6LJIIIIZZ.getNotSupportGiftId()) != null && notSupportGiftId2.contains(Long.valueOf(iGift.getId())))) {
                                if (function1 != null) {
                                    function1.invoke(iGift);
                                }
                                i++;
                                it.remove();
                            } else {
                                iGift.setFreeDisplay(true);
                            }
                        } else {
                            if (function1 != null) {
                                function1.invoke(iGift);
                            }
                            i++;
                            it.remove();
                        }
                    }
                }
            }
        }
        return i;
    }

    public static void LIZJ(Collection collection, boolean z, boolean z2, boolean z3) {
        if (!z2 && !z3) {
            LIZLLL(collection, z, null);
            LJ(collection);
            LIZIZ(collection);
        } else if (((Boolean) C1646440spz.LJJIIZ.getValue(null, C1646440spz.LIZ[29])).booleanValue()) {
            LJ(collection);
            LJFF(collection, z, null);
            LIZIZ(collection);
        } else {
            LJFF(collection, z, null);
            LJ(collection);
            LIZIZ(collection);
        }
    }
}
