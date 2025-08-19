package com.byted.cast.linkcommon.cybergarage.upnp.device;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.util.ThreadCore;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public class Advertiser extends ThreadCore {
    public static final String TAG = "Advertiser";
    public CallbackRunnable _d_p;
    public Device device;
    public ContextManager.CastContext mCastContext;
    public CastLogger mLogger;

    public Device getDevice() {
        return this.device;
    }

    @Override // com.byted.cast.linkcommon.cybergarage.util.ThreadCore, java.lang.Runnable
    public void run() throws InterruptedException {
        Device device = getDevice();
        long dlnaSinkNotifyInterval = DLNAOptionUtils.getDlnaSinkNotifyInterval();
        if (dlnaSinkNotifyInterval == 0) {
            if (DLNAOptionUtils.isOpenDlnaLowPerformanceMode()) {
                dlnaSinkNotifyInterval = 30000;
            } else {
                dlnaSinkNotifyInterval = PageSessionHandleDelay.DEFAULT;
            }
        }
        while (isRunnable()) {
            try {
                Thread.sleep(dlnaSinkNotifyInterval);
            } catch (InterruptedException unused) {
            }
            if (device.isDeviceStart()) {
                device.announce();
            } else {
                this.mLogger.d(TAG, " device is not start,do not announce");
            }
        }
    }

    public void setDevice(Device device) {
        this.device = device;
    }

    public Advertiser(Device device, ContextManager.CastContext castContext) {
        setDevice(device);
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
    }
}
