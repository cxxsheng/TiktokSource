package X;

import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;

/* renamed from: X.05xW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1563505xW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(InterfaceC1526505rY interfaceC1526505rY, long j, int i) {
        IExternalFunctionInjector iExternalFunctionInjector = (IExternalFunctionInjector) ServiceManager.getService(IExternalFunctionInjector.class);
        if (iExternalFunctionInjector != null) {
            interfaceC1526505rY.LIZ(iExternalFunctionInjector.getLiveRoomController(String.valueOf(j), i, ILiveRoomControllerProvider.ProviderSource.PREVIEW));
        }
    }
}
