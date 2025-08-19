package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ug.sdk.luckycat.container.jsb.ILuckyCatBridgeService;
import java.util.List;

/* renamed from: X.0g4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156000g4x extends AbstractC1152860fzt<ILuckyCatBridgeService> implements ILuckyCatBridgeService {
    public static final C1156000g4x b = new C1156000g4x();

    @Override // X.AbstractC1152860fzt
    public final String LJ() {
        return "com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.LuckyCatBridgeServiceImpl";
    }

    @Override // com.bytedance.ug.sdk.luckycat.container.jsb.ILuckyCatBridgeService
    public final Class<? extends XBridgeMethod> getFetchXBridge() {
        ILuckyCatBridgeService iLuckyCatBridgeServiceLIZ = LIZ();
        if (iLuckyCatBridgeServiceLIZ != null) {
            return iLuckyCatBridgeServiceLIZ.getFetchXBridge();
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.container.jsb.ILuckyCatBridgeService
    public final List<XBridgeMethod> getHighPriorityXBridges() {
        ILuckyCatBridgeService iLuckyCatBridgeServiceLIZ = LIZ();
        if (iLuckyCatBridgeServiceLIZ != null) {
            return iLuckyCatBridgeServiceLIZ.getHighPriorityXBridges();
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.luckycat.container.jsb.ILuckyCatBridgeService
    public final List<Class<? extends XBridgeMethod>> getXBridge() {
        ILuckyCatBridgeService iLuckyCatBridgeServiceLIZ = LIZ();
        if (iLuckyCatBridgeServiceLIZ != null) {
            return iLuckyCatBridgeServiceLIZ.getXBridge();
        }
        return null;
    }
}
