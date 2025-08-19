package X;

import android.media.AudioManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.1AYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185471AYk implements AudioManager.OnAudioFocusChangeListener {
    public AsyncContext _async_context;
    public final /* synthetic */ C2185461AYj a;

    public C2185471AYk(C2185461AYj c2185461AYj) {
        this.a = c2185461AYj;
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
