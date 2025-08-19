package X;

import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.scene.Scene;

/* renamed from: X.0D9O, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D9O extends BaseMetricsEvent {
    public String a;
    public String b;
    public String c;

    public C0D9O() {
        super("order_schema");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String str = this.a;
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("new_schema", str, c330210CqG);
        appendParam("old_schema", this.b, c330210CqG);
        appendParam(Scene.SCENE_SERVICE, this.c, c330210CqG);
    }
}
