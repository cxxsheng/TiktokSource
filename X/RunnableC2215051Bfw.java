package X;

import com.ss.bytertc.audio.device.router.AudioRouteDeviceManager;

/* renamed from: X.1Bfw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final /* synthetic */ class RunnableC2215051Bfw implements Runnable {
    public final /* synthetic */ AudioRouteDeviceManager a;

    public /* synthetic */ RunnableC2215051Bfw(AudioRouteDeviceManager audioRouteDeviceManager) {
        this.a = audioRouteDeviceManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.bluetoothScoConnectionCheck();
    }
}
