package X;

import android.media.AudioManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.15co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20602315co implements AudioManager.OnAudioFocusChangeListener {
    public AsyncContext _async_context;
    public final /* synthetic */ C20602215cn a;

    public C20602315co(C20602215cn c20602215cn) {
        this.a = c20602215cn;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            if (i != -3 && i != -2 && i != -1) {
                if (i == 1 || i == 2 || i == 3) {
                    this.a.LIZ = true;
                }
            }
            this.a.LIZ = false;
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }
}
