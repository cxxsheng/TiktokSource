package com.byted.dlna.source.runnable;

import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.dlna.source.action.GetVolume;
import com.byted.dlna.source.impl.IGetVolumeListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public class GetVolumeRunnable implements Runnable {
    public CallbackRunnable _d_p;
    public Device device;
    public IGetVolumeListener listener;

    @Override // java.lang.Runnable
    public void run() {
        int iIntValue = ((Integer) new GetVolume(this.device).execute()).intValue();
        IGetVolumeListener iGetVolumeListener = this.listener;
        if (iGetVolumeListener != null) {
            iGetVolumeListener.onGetVolume(iIntValue);
        }
    }

    public GetVolumeRunnable(Device device, IGetVolumeListener iGetVolumeListener) {
        this.device = device;
        this.listener = iGetVolumeListener;
    }
}
