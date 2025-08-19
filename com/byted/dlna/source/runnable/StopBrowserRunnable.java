package com.byted.dlna.source.runnable;

import com.byted.cast.linkcommon.cybergarage.upnp.ControlPoint;
import com.byted.dlna.source.impl.DeviceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public class StopBrowserRunnable implements Runnable {
    public CallbackRunnable _d_p;
    public ControlPoint controlPoint;
    public DeviceManager deviceManager;

    @Override // java.lang.Runnable
    public void run() {
        ControlPoint controlPoint = this.controlPoint;
        if (controlPoint != null) {
            if (!controlPoint.isStart()) {
                return;
            }
            try {
                this.controlPoint.stop();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        DeviceManager deviceManager = this.deviceManager;
        if (deviceManager != null) {
            deviceManager.clearBrowseResult();
        }
    }

    public StopBrowserRunnable(ControlPoint controlPoint, DeviceManager deviceManager) {
        this.controlPoint = controlPoint;
        this.deviceManager = deviceManager;
    }
}
