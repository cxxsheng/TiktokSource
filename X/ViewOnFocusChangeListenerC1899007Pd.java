package X;

import android.view.View;
import com.bytedance.android.livesdk.chatroom.replay.input.ReplayEmojiInputDialogFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.07Pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class ViewOnFocusChangeListenerC1899007Pd implements View.OnFocusChangeListener {
    public final /* synthetic */ ReplayEmojiInputDialogFragment a;

    public ViewOnFocusChangeListenerC1899007Pd(ReplayEmojiInputDialogFragment replayEmojiInputDialogFragment) {
        this.a = replayEmojiInputDialogFragment;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.07Pe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.a.isAdded() && this.a.a.getContext() != null) {
                    if (this.a.a.getActivity() != null) {
                        this.a.a.getActivity().getWindow().setSoftInputMode(48);
                    }
                    C1303204wd.LIZIZ(this.a.a.getContext(), this.a.a.mMessageEditView);
                }
            }
        }, 100L);
        this.a.mMessageEditView.setOnFocusChangeListener(null);
    }
}
