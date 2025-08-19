package X;

import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19ty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21727919ty implements DeviceRegisterManager.OnDeviceConfigUpdateListener {
    public static volatile C21727919ty a;

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public final void onRemoteConfigUpdate(boolean z, boolean z2) {
    }

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public final void onDidLoadLocally(boolean z) {
        if (z) {
            C462740HyX.LIZ("DeviceConfigUpdateListener", "HuaWeiReferrerHelper getReferrerAndUpload after did load locally");
            C462750HyY.LIZ(new Runnable() { // from class: X.19tz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C21729319uC.LIZ.LIZ(C21722719t8.LIZ());
                }
            });
        }
    }

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public final void onDeviceRegistrationInfoChanged(String str, String str2) {
        C462740HyX.LIZ("DeviceConfigUpdateListener", "HuaWeiReferrerHelper getReferrerAndUpload onDeviceRegistrationInfoChanged");
        C462750HyY.LIZ(new Runnable() { // from class: X.19tx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C21729319uC.LIZ.LIZ(C21722719t8.LIZ());
            }
        });
    }
}
