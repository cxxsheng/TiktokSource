package com.byted.dlna.source.runnable;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.dlna.source.action.Pause;
import com.byted.dlna.source.api.IDLNAPlayerListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public class PauseRunnable implements Runnable {
    public CallbackRunnable _d_p;
    public Device device;
    public IDLNAPlayerListener listener;
    public ContextManager.CastContext mCastContext;
    public CastLogger mLogger;

    @Override // java.lang.Runnable
    public void run() {
        boolean zBooleanValue = ((Boolean) new Pause(this.device).execute()).booleanValue();
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause result ");
        sb.append(zBooleanValue);
        castLogger.i("PauseRunnable", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            if (this.listener != null) {
                this.mLogger.d("PauseRunnable", "onPause");
            }
        } else {
            IDLNAPlayerListener iDLNAPlayerListener = this.listener;
            if (iDLNAPlayerListener == null) {
                return;
            }
            iDLNAPlayerListener.onError(210020, 210012);
        }
    }

    public PauseRunnable(ContextManager.CastContext castContext, Device device, IDLNAPlayerListener iDLNAPlayerListener) {
        this.device = device;
        this.listener = iDLNAPlayerListener;
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
    }
}
