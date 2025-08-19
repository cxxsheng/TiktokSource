package X;

import com.ss.android.sdk.webview.di.IMainServiceProvider;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.launcher.config.impl.MainServiceProviderImpl;

/* renamed from: X.0VmQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811950VmQ {
    public static C811950VmQ LIZIZ;
    public InterfaceC1544830qC6 LIZ;

    public static InterfaceC1544830qC6 LIZ() {
        IMainServiceProvider iMainServiceProviderLIZIZ;
        C811950VmQ c811950VmQ = LIZIZ;
        if (c811950VmQ == null || c811950VmQ.LIZ == null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMainServiceProvider.class, false);
            if (serviceFromMap != null) {
                iMainServiceProviderLIZIZ = (IMainServiceProvider) serviceFromMap;
            } else {
                iMainServiceProviderLIZIZ = MainServiceProviderImpl.LIZIZ();
            }
            LIZIZ(iMainServiceProviderLIZIZ.LIZ());
        }
        C811950VmQ c811950VmQ2 = LIZIZ;
        if (c811950VmQ2 != null) {
            return c811950VmQ2.LIZ;
        }
        throw new IllegalStateException("Please call holdService to initialize");
    }

    public C811950VmQ(InterfaceC1544830qC6 interfaceC1544830qC6) {
        this.LIZ = interfaceC1544830qC6;
    }

    public static synchronized void LIZIZ(InterfaceC1544830qC6 interfaceC1544830qC6) {
        if (interfaceC1544830qC6 != null) {
            C811950VmQ c811950VmQ = LIZIZ;
            if (c811950VmQ == null) {
                LIZIZ = new C811950VmQ(interfaceC1544830qC6);
            } else {
                c811950VmQ.LIZ = interfaceC1544830qC6;
            }
        } else {
            throw new IllegalArgumentException("Please use IMainServiceForJsb instance to initialize");
        }
    }
}
