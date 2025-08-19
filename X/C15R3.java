package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.tt.miniapp.audio.background.BgAudioManagerClient;

/* renamed from: X.15R3, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15R3 extends BaseMetricsEvent {
    public Exception a;

    public C15R3() {
        super("comment_exception_monitor_event");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String message;
        Exception exc = this.a;
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = null;
        }
        appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, message);
    }
}
