package X;

import android.media.AudioManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0WMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826190WMk implements AudioManager.OnAudioFocusChangeListener {
    public AsyncContext _async_context;

    public C826190WMk() {
        throw null;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
    }
}
