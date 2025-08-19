package X;

import android.media.AudioManager;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.thanks.ThanksDiggAudioView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0wl4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797150wl4 implements AudioManager.OnAudioFocusChangeListener {
    public AsyncContext _async_context;
    public final /* synthetic */ ThanksDiggAudioView a;

    public C1797150wl4(ThanksDiggAudioView thanksDiggAudioView) {
        this.a = thanksDiggAudioView;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            if (i != -3 && i != -2 && i != -1) {
                if (i == 1 || i == 2 || i == 3) {
                    this.a.g = true;
                }
            }
            this.a.g = false;
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }
}
