package X;

import com.bytedance.ies.abmock.debugtool.mock.MockComponentRegister;

/* renamed from: X.1DjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268041DjD {
    public static C2268061DjF LIZ;
    public static C02PD LIZIZ;

    public static Object LIZ(String str) {
        if (LIZ == null) {
            return null;
        }
        try {
            LIZIZ.getClass();
            InterfaceC610202Jl configMock = MockComponentRegister.getConfigMock(100001);
            if (configMock == null) {
                return null;
            }
            return configMock.get(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
