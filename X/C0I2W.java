package X;

import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.launcher.ILauncherService;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I2W, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I2W implements DeviceRegisterManager.OnDeviceConfigUpdateListener {
    public static volatile boolean b;
    public static volatile boolean c;
    public static final C0I2W a = new C0I2W();
    public static final CopyOnWriteArraySet<Function0<Unit>> d = new CopyOnWriteArraySet<>();

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public final void onDeviceRegistrationInfoChanged(String str, String str2) {
    }

    public static void LIZ() {
        CopyOnWriteArraySet<Function0<Unit>> copyOnWriteArraySet = d;
        synchronized (copyOnWriteArraySet) {
            LIZJ();
            if (b) {
                Iterator<Function0<Unit>> it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    it.next().invoke();
                }
                d.clear();
            }
        }
    }

    public static void LIZJ() {
        ServiceManager serviceManager;
        ILauncherService iLauncherService;
        IComplianceBusinessService iComplianceBusinessService;
        String deviceId = DeviceRegisterManager.getDeviceId();
        boolean z = false;
        if (deviceId != null && deviceId.length() != 0 && (serviceManager = ServiceManager.get()) != null && (iLauncherService = (ILauncherService) serviceManager.getService(ILauncherService.class)) != null && !iLauncherService.LIZ() && (iComplianceBusinessService = (IComplianceBusinessService) serviceManager.getService(IComplianceBusinessService.class)) != null && !iComplianceBusinessService.isGuestMode()) {
            z = true;
        }
        b = z;
    }

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public final void onDidLoadLocally(boolean z) {
        if (z) {
            LIZ();
        }
    }

    public final void LIZIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LIZJ();
        if (b) {
            block.invoke();
            return;
        }
        if (!c) {
            DeviceRegisterManager.addOnDeviceConfigUpdateListener(this);
            c = true;
        }
        CopyOnWriteArraySet<Function0<Unit>> copyOnWriteArraySet = d;
        synchronized (copyOnWriteArraySet) {
            LIZJ();
            if (b) {
                block.invoke();
            } else {
                copyOnWriteArraySet.add(block);
            }
        }
    }

    @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
    public final void onRemoteConfigUpdate(boolean z, boolean z2) {
        if (z) {
            LIZ();
        }
    }
}
