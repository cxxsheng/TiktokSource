package com.byted.cast.linkcommon.cybergarage.upnp.device;

import com.byted.cast.linkcommon.cybergarage.upnp.ControlPoint;
import com.byted.cast.linkcommon.cybergarage.util.ThreadCore;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public class Disposer extends ThreadCore {
    public CallbackRunnable _d_p;
    public ControlPoint ctrlPoint;

    public ControlPoint getControlPoint() {
        return this.ctrlPoint;
    }

    @Override // com.byted.cast.linkcommon.cybergarage.util.ThreadCore, java.lang.Runnable
    public void run() throws InterruptedException {
        ControlPoint controlPoint = getControlPoint();
        long expiredDeviceMonitoringInterval = controlPoint.getExpiredDeviceMonitoringInterval() * 1000;
        while (isRunnable()) {
            try {
                Thread.sleep(expiredDeviceMonitoringInterval);
            } catch (InterruptedException unused) {
            }
            controlPoint.removeExpiredDevices();
        }
    }

    public void setControlPoint(ControlPoint controlPoint) {
        this.ctrlPoint = controlPoint;
    }

    public Disposer(ControlPoint controlPoint) {
        setControlPoint(controlPoint);
    }
}
