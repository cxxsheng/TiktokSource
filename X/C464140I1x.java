package X;

import com.ss.android.deviceregister.DeviceRegisterManager;

/* renamed from: X.0I1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464140I1x {
    public static final C464110I1u LIZ = new DeviceRegisterManager.OnDeviceConfigUpdateListener() { // from class: X.0I1u
        @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
        public final void onDidLoadLocally(boolean z) {
            C452140HhR.LIZ();
        }

        @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
        public final void onDeviceRegistrationInfoChanged(String str, String str2) {
            C452140HhR.LIZ();
        }

        @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
        public final void onRemoteConfigUpdate(boolean z, boolean z2) {
            C452140HhR.LIZ();
        }
    };
}
