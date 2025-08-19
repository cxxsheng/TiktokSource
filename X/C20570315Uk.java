package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.tt.miniapp.audio.background.BgAudioManagerClient;

/* renamed from: X.15Uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20570315Uk extends BaseMetricsEvent {
    public int a;
    public String b;

    public C20570315Uk() {
        super("ec_comment_ui_preload_event");
        this.b = "";
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam("action_type", String.valueOf(this.a));
        appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, this.b);
    }
}
