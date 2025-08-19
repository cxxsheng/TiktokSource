package X;

import android.media.AudioManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0xhr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833600xhr implements AudioManager.OnAudioFocusChangeListener {
    public AsyncContext _async_context;
    public final /* synthetic */ C1833610xhs a;

    public C1833600xhr(C1833610xhs c1833610xhs) {
        this.a = c1833610xhs;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(i);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("focusChange: ");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
        if (i != -3 && i != -2 && i != -1) {
            if (i != 1 && i != 2 && i != 3) {
                return;
            }
            this.a.g = true;
            return;
        }
        C1833610xhs c1833610xhs = this.a;
        c1833610xhs.g = false;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onAudioFocusChange focusChange = ");
        sb2.append(i);
        c1833610xhs.LJIILL(StringBuilderCache.release(sb2), false);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i, "focus_change");
        C1866710yZG.LJFF("loss_audio_focus", c1849320y7D.builder());
    }
}
