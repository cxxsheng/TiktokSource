package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.scene.Scene;

/* renamed from: X.0Cyw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335590Cyw extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;
    public String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public C335590Cyw() {
        super("ec_cache_monitor");
        this.e = "type";
        this.f = "is_fullscreen";
        this.g = "has_price_diff";
        this.h = Scene.SCENE_SERVICE;
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        appendParam(this.h, this.d);
        appendParam(this.e, this.a);
        appendParam(this.f, this.b);
        appendParam(this.g, this.c);
    }
}
