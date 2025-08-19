package X;

import com.bytedance.android.live.liveinteract.voicechat.interactacting.InteractActingStatus;

/* renamed from: X.0BTx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293060BTx {
    public static C293080BTz LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(InterfaceC293070BTy.class);
        if (c1627510sLSLJFF instanceof C293080BTz) {
            return (C293080BTz) c1627510sLSLJFF;
        }
        return null;
    }

    public static boolean LIZIZ() {
        InteractActingStatus value;
        InterfaceC1162204Zt<InteractActingStatus> interfaceC1162204ZtZk1;
        C293080BTz c293080BTzLIZ = LIZ();
        if (c293080BTzLIZ != null && (interfaceC1162204ZtZk1 = c293080BTzLIZ.Zk1()) != null) {
            value = interfaceC1162204ZtZk1.getValue();
        } else {
            value = null;
        }
        if (value == InteractActingStatus.START) {
            return true;
        }
        return false;
    }
}
