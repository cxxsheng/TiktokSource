package X;

import android.media.AudioManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.074E, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C074E implements AudioManager.OnAudioFocusChangeListener {
    public static final C074E a = new C074E();
    public AsyncContext _async_context;

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            Iterator it = new HashSet(C074D.LIZJ).iterator();
            while (it.hasNext()) {
                ((AudioManager.OnAudioFocusChangeListener) it.next()).onAudioFocusChange(i);
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }
}
