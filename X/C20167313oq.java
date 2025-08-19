package X;

import android.media.AudioManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.13oq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20167313oq implements AudioManager.OnAudioFocusChangeListener {
    public static final C20167313oq a = new C20167313oq();
    public AsyncContext _async_context;

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
    }
}
