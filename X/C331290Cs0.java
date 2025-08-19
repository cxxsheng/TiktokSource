package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* renamed from: X.0Cs0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331290Cs0 extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public boolean e;

    public C331290Cs0() {
        super("iesec_video_play_fail");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String strValueOf = String.valueOf(0);
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("error_code", strValueOf, c330210CqG);
        appendParam(PushMessageHelper.ERROR_MESSAGE, this.a, c330210CqG);
        appendParam("play_url", this.b, c330210CqG);
        appendParam("play_backup_url", this.c, c330210CqG);
        appendParam("network_status", this.d, c330210CqG);
        appendParam("is_all_url_fail", String.valueOf(this.e), c330210CqG);
    }
}
