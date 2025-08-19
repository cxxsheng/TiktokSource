package X;

import com.ss.android.deviceregister.DeviceRegisterManager;

/* renamed from: X.19tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21726619tl implements DeviceRegisterManager.OnDeviceConfigUpdateListener {
    public static volatile C21726619tl a;

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public final void onRemoteConfigUpdate(boolean z, boolean z2) {
    }

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public final void onDidLoadLocally(boolean z) {
        if (z) {
            C462740HyX.LIZ("DeviceRegisterListener", "SchemeClipboardChecker doReCheck after did load locally");
            C21724219tN.LJI().LJFF(C21724219tN.LIZ, C21724219tN.LIZIZ, true);
        }
    }

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public final void onDeviceRegistrationInfoChanged(String str, String str2) {
        C462740HyX.LIZ("DeviceRegisterListener", "SchemeClipboardChecker doReCheck onDeviceRegistrationInfoChanged");
        C21724219tN.LJI().LJFF(C21724219tN.LIZ, C21724219tN.LIZIZ, true);
    }
}
