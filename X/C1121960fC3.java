package X;

import android.media.AudioManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* renamed from: X.0fC3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121960fC3 implements AudioManager.OnAudioFocusChangeListener {
    public static final C1121960fC3 a = new C1121960fC3();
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
                boolean z = C1121950fC2.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("gainAudioFocus, cause: ");
                sb.append(i);
                ALog.d("OPiPAudioManagerUtil", StringBuilderCache.release(sb));
                Iterator<WeakReference<InterfaceC1121970fC4>> it = C1121950fC2.LIZLLL.iterator();
                while (it.hasNext()) {
                    InterfaceC1121970fC4 interfaceC1121970fC4 = it.next().get();
                    if (interfaceC1121970fC4 != null) {
                        interfaceC1121970fC4.LIZIZ();
                    }
                }
                C1121950fC2.LIZ = true;
                return;
            }
            boolean z2 = C1121950fC2.LIZ;
            ALog.d("OPiPAudioManagerUtil", " lossAudioFocus cause: AUDIOFOCUS_LOSS");
            Iterator<WeakReference<InterfaceC1121970fC4>> it2 = C1121950fC2.LIZLLL.iterator();
            while (it2.hasNext()) {
                InterfaceC1121970fC4 interfaceC1121970fC42 = it2.next().get();
                if (interfaceC1121970fC42 != null) {
                    interfaceC1121970fC42.LIZJ();
                }
            }
            C1121950fC2.LIZ = false;
            return;
        }
        boolean z3 = C1121950fC2.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" lossAudioFocus, cause: ");
        sb2.append(i);
        ALog.d("OPiPAudioManagerUtil", StringBuilderCache.release(sb2));
        Iterator<WeakReference<InterfaceC1121970fC4>> it3 = C1121950fC2.LIZLLL.iterator();
        while (it3.hasNext()) {
            InterfaceC1121970fC4 interfaceC1121970fC43 = it3.next().get();
            if (interfaceC1121970fC43 != null) {
                interfaceC1121970fC43.LIZ();
            }
        }
        C1121950fC2.LIZ = false;
    }
}
