package com.byted.dlna.source.runnable;

import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.dlna.source.action.SetVolume;
import com.byted.dlna.source.api.IDLNAPlayerListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public class SetVolumeRunnable implements Runnable {
    public CallbackRunnable _d_p;
    public Device device;
    public IDLNAPlayerListener listener;
    public int volume;

    @Override // java.lang.Runnable
    public void run() {
        IDLNAPlayerListener iDLNAPlayerListener;
        if (!((Boolean) new SetVolume(this.device, this.volume).execute()).booleanValue() && (iDLNAPlayerListener = this.listener) != null) {
            iDLNAPlayerListener.onError(210050, 210012);
        }
    }

    public SetVolumeRunnable(Device device, int i, IDLNAPlayerListener iDLNAPlayerListener) {
        this.device = device;
        this.volume = i;
        this.listener = iDLNAPlayerListener;
    }
}
