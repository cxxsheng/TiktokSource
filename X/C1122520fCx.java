package X;

import android.media.AudioManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0fCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1122520fCx implements AudioManager.OnAudioFocusChangeListener {
    public static final C1122520fCx a = new C1122520fCx();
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
            Iterator it = ((ArrayList) C1122510fCw.LIZLLL).iterator();
            while (it.hasNext()) {
                InterfaceC1122530fCy interfaceC1122530fCy = (InterfaceC1122530fCy) ((Reference) it.next()).get();
                if (interfaceC1122530fCy != null) {
                    interfaceC1122530fCy.LIZIZ();
                }
            }
            C1122510fCw.LIZ = true;
            return;
        }
        Iterator it2 = ((ArrayList) C1122510fCw.LIZLLL).iterator();
        while (it2.hasNext()) {
            InterfaceC1122530fCy interfaceC1122530fCy2 = (InterfaceC1122530fCy) ((Reference) it2.next()).get();
            if (interfaceC1122530fCy2 != null) {
                interfaceC1122530fCy2.LIZ();
            }
        }
        C1122510fCw.LIZ = false;
    }
}
