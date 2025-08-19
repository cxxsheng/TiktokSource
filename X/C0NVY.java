package X;

import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NVY, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NVY extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public Long LJIIIIZZ;
    public String LJIIIZ;
    public JSONObject LJIIJ;
    public String LJIIJJI;

    @Override // X.C0O4A
    public final void LJ() {
        String str = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("from", str, c0dpf);
        LIZJ("to", this.LJFF, c0dpf);
        LIZJ("business_name", this.LJI, c0dpf);
        LIZJ("event_name", this.LJII, c0dpf);
        LIZJ("timestamp", String.valueOf(this.LJIIIIZZ), c0dpf);
        LIZJ("pitaya_message", String.valueOf(this.LJIIJ), c0dpf);
        LIZJ(Scene.SCENE_SERVICE, this.LJIIJJI, c0dpf);
        LIZJ("scene_id", this.LJIIIZ, c0dpf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NVY(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
