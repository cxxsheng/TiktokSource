package com.amap.api.mapcore2d;

import android.os.Looper;
import android.os.Message;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes41.dex */
public final class gf extends TransmitHandler {
    public gd a;

    public gf(Looper looper, gd gdVar) {
        super(looper);
        this.a = gdVar;
    }

    public gf(gd gdVar) {
        this.a = gdVar;
    }

    public final void com_amap_api_mapcore2d_gf_fork_by_async_handleMessage(Message message) {
        if (message.what == 1) {
            try {
                gd gdVar = this.a;
                if (gdVar != null) {
                    gdVar.a((Inner_3dMap_location) message.obj);
                }
            } catch (Throwable th) {
                gu.a(th, "ClientResultHandler", "RESULT_LOCATION_FINISH");
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_amap_api_mapcore2d_gf_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }
}
