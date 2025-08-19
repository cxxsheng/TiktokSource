package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.0DYS, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DYS extends BaseMetricsEvent {
    public boolean a;
    public long b;
    public long c;

    public C0DYS() {
        super("ec_comment_ui_cache_hit_event");
        this.b = -1L;
        this.c = -1L;
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str;
        if (this.a) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        appendParam("hit_cache", str);
        appendParam("key_has_view_cost", String.valueOf(this.b));
        appendParam("key_get_view_cost", String.valueOf(this.c));
    }
}
