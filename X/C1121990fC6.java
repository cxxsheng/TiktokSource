package X;

import android.media.AudioManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* renamed from: X.0fC6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121990fC6 implements AudioManager.OnAudioFocusChangeListener {
    public static final C1121990fC6 a = new C1121990fC6();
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
        if (i != -3 && i != -2) {
            if (i != -1) {
                if (i != 1 && i != 2 && i != 3) {
                    return;
                }
                boolean z = C1121980fC5.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("gainAudioFocus, cause: ");
                sb.append(i);
                ALog.d("PadAudioManagerHelper", StringBuilderCache.release(sb));
                Iterator<WeakReference<InterfaceC1122000fC7>> it = C1121980fC5.LIZLLL.iterator();
                while (it.hasNext()) {
                    InterfaceC1122000fC7 interfaceC1122000fC7 = it.next().get();
                    if (interfaceC1122000fC7 != null) {
                        interfaceC1122000fC7.LIZIZ();
                    }
                }
                C1121980fC5.LIZ = true;
                return;
            }
            boolean z2 = C1121980fC5.LIZ;
            ALog.d("PadAudioManagerHelper", " lossAudioFocus cause: AUDIOFOCUS_LOSS");
            Iterator<WeakReference<InterfaceC1122000fC7>> it2 = C1121980fC5.LIZLLL.iterator();
            while (it2.hasNext()) {
                InterfaceC1122000fC7 interfaceC1122000fC72 = it2.next().get();
                if (interfaceC1122000fC72 != null) {
                    interfaceC1122000fC72.LIZJ();
                }
            }
            C1121980fC5.LIZ = false;
            return;
        }
        boolean z3 = C1121980fC5.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" lossAudioFocus, cause: ");
        sb2.append(i);
        ALog.d("PadAudioManagerHelper", StringBuilderCache.release(sb2));
        Iterator<WeakReference<InterfaceC1122000fC7>> it3 = C1121980fC5.LIZLLL.iterator();
        while (it3.hasNext()) {
            InterfaceC1122000fC7 interfaceC1122000fC73 = it3.next().get();
            if (interfaceC1122000fC73 != null) {
                interfaceC1122000fC73.LIZ();
            }
        }
        C1121980fC5.LIZ = false;
    }
}
