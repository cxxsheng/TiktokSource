package X;

import android.media.AudioManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0fC0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121930fC0 implements AudioManager.OnAudioFocusChangeListener {
    public static final C1121930fC0 a = new C1121930fC0();
    public AsyncContext _async_context;

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(i);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void LIZ(int i) {
        if (i != -3 && i != -2 && i != -1) {
            if (i != 1 && i != 2 && i != 3) {
                return;
            }
            Iterator it = ((ArrayList) C1121920fBz.LIZJ).iterator();
            while (it.hasNext()) {
                InterfaceC1121940fC1 interfaceC1121940fC1 = (InterfaceC1121940fC1) ((Reference) it.next()).get();
                if (interfaceC1121940fC1 != null) {
                    interfaceC1121940fC1.LIZIZ();
                }
            }
            return;
        }
        Iterator it2 = ((ArrayList) C1121920fBz.LIZJ).iterator();
        while (it2.hasNext()) {
            InterfaceC1121940fC1 interfaceC1121940fC12 = (InterfaceC1121940fC1) ((Reference) it2.next()).get();
            if (interfaceC1121940fC12 != null) {
                interfaceC1121940fC12.LIZ();
            }
        }
    }
}
