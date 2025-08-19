package X;

import android.media.AudioManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0xa8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828810xa8 implements AudioManager.OnAudioFocusChangeListener {
    public static final C1828810xa8 a = new C1828810xa8();
    public AsyncContext _async_context;

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
    }
}
