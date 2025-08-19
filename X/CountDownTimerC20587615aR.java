package X;

import android.os.CountDownTimer;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback.basicpanel.CreatorFeedbackPanelViewHolder;
import com.ss.android.ugc.aweme.im.service.model.FansDiggInfoResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.15aR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class CountDownTimerC20587615aR extends CountDownTimer {
    public final /* synthetic */ CreatorFeedbackPanelViewHolder LIZ;
    public final /* synthetic */ FansDiggInfoResponse LIZIZ;
    public AsyncContext _async_context;

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            this.LIZ.LJ().setText("60''");
            this.LIZ.LJIILJJIL(7, this.LIZIZ);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        long j2 = (60000 - j) / 1000;
        if (j2 >= 0) {
            DuxTextView duxTextViewLJ = this.LIZ.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j2);
            sb.append("''");
            duxTextViewLJ.setText(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC20587615aR(CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder, FansDiggInfoResponse fansDiggInfoResponse) {
        super(60000L, 1000L);
        this.LIZ = creatorFeedbackPanelViewHolder;
        this.LIZIZ = fansDiggInfoResponse;
    }
}
