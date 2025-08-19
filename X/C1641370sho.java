package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.resources.IMainAssetModel;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641370sho {
    public static final C17G4 LIZLLL() {
        return ((C17O1) C658270Pl8.LIZ(C17O1.class)).Sn0();
    }

    public static final boolean LJ() {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            return interfaceC1642330sjM.isAnchor();
        }
        return false;
    }

    public static final C0AKR LIZIZ(String lokiJson) {
        Intrinsics.checkNotNullParameter(lokiJson, "lokiJson");
        C0AKR c0akr = (C0AKR) GsonProtectorUtils.fromJson(GsonHelper.get(), lokiJson, C0AKR.class);
        if (c0akr == null) {
            return (C0AKR) C21248617yr.LIZLLL(C0AKR.class);
        }
        return c0akr;
    }

    public static final String LIZJ(EffectMessage msg) {
        IAssetsModel iAssetsModel;
        String lokiExtra;
        Intrinsics.checkNotNullParameter(msg, "msg");
        IAssetsModel assets = ((IGiftService) ServiceManager.LJIIJ(IGiftService.class)).getAssets("effects", msg.b);
        if (assets == null || (iAssetsModel = (IAssetsModel) assets.castToOrNull(IMainAssetModel.class)) == null || (lokiExtra = iAssetsModel.getLokiExtra()) == null) {
            return "";
        }
        return lokiExtra;
    }

    public static final int LIZ(EffectMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Map map = (Map) C1640800sgt.LJJIIJZLJL.getValue(null, C1640800sgt.LIZ[28]);
        IAssetsModel iAssetsModelWa = ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).Wa(msg.b);
        if (map.get(String.valueOf(msg.l)) == null && iAssetsModelWa != null && iAssetsModelWa.getResourceType() == 8 && LJFF(msg)) {
            return 3;
        }
        if (map.get(String.valueOf(msg.l)) != null && LJFF(msg) && iAssetsModelWa != null && iAssetsModelWa.getResourceType() == 8) {
            return 1;
        }
        return 0;
    }

    public static final boolean LJFF(EffectMessage msg) {
        IRoom room;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C15979067i c15979067i = InterfaceC15980067j.LJJLIL;
        c15979067i.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            room.getStreamType();
        }
        C0AKR loki = LIZIZ(LIZJ(msg));
        Intrinsics.checkNotNullParameter(loki, "loki");
        if (!Intrinsics.areEqual(loki.getGiftType(), "sticker") && !LIZIZ(LIZJ(msg)).getShouldMultiFrame()) {
            return false;
        }
        c15979067i.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM2 != null && interfaceC1642330sjM2.Nu0()) {
            return true;
        }
        InterfaceC1644660sn7 interfaceC1644660sn7DO0 = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0();
        int iLIZ = C20866216eH.LIZ();
        interfaceC1644660sn7DO0.LJIIJ();
        if (!interfaceC1644660sn7DO0.LIZIZ(iLIZ, 8)) {
            interfaceC1644660sn7DO0.LJ();
            if (!interfaceC1644660sn7DO0.LIZIZ(iLIZ, 16)) {
                interfaceC1644660sn7DO0.LJIIIIZZ();
                if (!interfaceC1644660sn7DO0.LIZIZ(iLIZ, 32)) {
                    return false;
                }
            }
        }
        return true;
    }
}
