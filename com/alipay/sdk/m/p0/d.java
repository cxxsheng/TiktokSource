package com.alipay.sdk.m.p0;

import android.database.ContentObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class d extends ContentObserver {
    public AsyncContext _async_context;
    public String a;
    public int b;
    public c c;

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_alipay_sdk_m_p0_d_fork_by_transmit_onChange(z);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public void com_alipay_sdk_m_p0_d_fork_by_transmit_onChange(boolean z) {
        c cVar = this.c;
        if (cVar != null) {
            cVar.a(this.b, this.a);
        }
    }

    public d(c cVar, int i, String str) {
        super(null);
        this.c = cVar;
        this.b = i;
        this.a = str;
    }
}
