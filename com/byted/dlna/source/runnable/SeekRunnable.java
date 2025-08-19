package com.byted.dlna.source.runnable;

import com.byted.cast.common.Utils;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.dlna.source.action.Seek;
import com.byted.dlna.source.api.IDLNAPlayerListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public class SeekRunnable implements Runnable {
    public CallbackRunnable _d_p;
    public Device device;
    public IDLNAPlayerListener listener;
    public long progress;

    @Override // java.lang.Runnable
    public void run() {
        IDLNAPlayerListener iDLNAPlayerListener;
        if (!((Boolean) new Seek(this.device, Utils.changeToTime(this.progress), false).execute()).booleanValue() && (iDLNAPlayerListener = this.listener) != null) {
            iDLNAPlayerListener.onError(210070, 210012);
        }
    }

    public SeekRunnable(Device device, long j, IDLNAPlayerListener iDLNAPlayerListener) {
        this.device = device;
        this.progress = j;
        this.listener = iDLNAPlayerListener;
    }
}
