package com.byted.dlna.source.runnable;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.dlna.source.action.Stop;
import com.byted.dlna.source.api.IDLNAPlayerListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public class StopRunnable implements Runnable {
    public CallbackRunnable _d_p;
    public int currentMediaType;
    public Device device;
    public IDLNAPlayerListener listener;
    public ContextManager.CastContext mCastContext;
    public CastLogger mLogger;
    public CastMonitor mMonitor;

    @Override // java.lang.Runnable
    public void run() {
        boolean zBooleanValue = ((Boolean) new Stop(this.device).execute()).booleanValue();
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop result ");
        sb.append(zBooleanValue);
        castLogger.i("StopRunnable", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            if (this.listener != null) {
                this.mLogger.d("StopRunnable", "onStop");
            }
        } else {
            IDLNAPlayerListener iDLNAPlayerListener = this.listener;
            if (iDLNAPlayerListener == null) {
                return;
            }
            iDLNAPlayerListener.onError(210030, 210012);
        }
    }

    public StopRunnable(ContextManager.CastContext castContext, Device device, int i, IDLNAPlayerListener iDLNAPlayerListener) {
        this.device = device;
        this.currentMediaType = i;
        this.listener = iDLNAPlayerListener;
        this.mCastContext = castContext;
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mLogger = ContextManager.getLogger(this.mCastContext);
    }
}
