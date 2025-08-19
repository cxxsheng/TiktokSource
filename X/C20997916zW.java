package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16zW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20997916zW {
    public static final boolean LIZIZ(InterfaceC20998016zX interfaceC20998016zX) {
        Map<Integer, InterfaceC20998116zY> liveCoreConfigs;
        Intrinsics.checkNotNullParameter(interfaceC20998016zX, "<this>");
        if (!interfaceC20998016zX.getEnable() || (liveCoreConfigs = interfaceC20998016zX.getLiveCoreConfigs()) == null || !(!liveCoreConfigs.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(InterfaceC20998016zX interfaceC20998016zX) {
        Map<Integer, InterfaceC20998116zY> configs;
        Intrinsics.checkNotNullParameter(interfaceC20998016zX, "<this>");
        if (!interfaceC20998016zX.getEnable() || (configs = interfaceC20998016zX.getConfigs()) == null || !(!configs.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(InterfaceC20998116zY interfaceC20998116zY) {
        Intrinsics.checkNotNullParameter(interfaceC20998116zY, "<this>");
        if (interfaceC20998116zY.getW() > 0 && interfaceC20998116zY.getH() > 0 && interfaceC20998116zY.getBitrateKbps() > 0) {
            return true;
        }
        return false;
    }

    public static final boolean LIZ(InterfaceC20998016zX interfaceC20998016zX) {
        Intrinsics.checkNotNullParameter(interfaceC20998016zX, "<this>");
        if (interfaceC20998016zX.getEnable() && interfaceC20998016zX.getLiveCoreCapEnable() && interfaceC20998016zX.getLiveCoreCapMinRatio() > 0.0f && interfaceC20998016zX.getLiveCoreCapMaxRatio() > 0.0f) {
            return true;
        }
        return false;
    }
}
