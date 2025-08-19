package com.byted.cast.linkcommon.cybergarage.upnp.control;

import com.byted.cast.linkcommon.cybergarage.upnp.ControlPoint;
import com.byted.cast.linkcommon.cybergarage.util.ThreadCore;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public class RenewSubscriber extends ThreadCore {
    public CallbackRunnable _d_p;
    public ControlPoint ctrlPoint;

    public ControlPoint getControlPoint() {
        return this.ctrlPoint;
    }

    @Override // com.byted.cast.linkcommon.cybergarage.util.ThreadCore, java.lang.Runnable
    public void run() throws InterruptedException {
        ControlPoint controlPoint = getControlPoint();
        while (isRunnable()) {
            try {
                Thread.sleep(120000L);
            } catch (InterruptedException unused) {
            }
            controlPoint.renewSubscriberService();
        }
    }

    public void setControlPoint(ControlPoint controlPoint) {
        this.ctrlPoint = controlPoint;
    }

    public RenewSubscriber(ControlPoint controlPoint) {
        setControlPoint(controlPoint);
    }
}
