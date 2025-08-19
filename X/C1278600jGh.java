package X;

import com.bytedance.shadowhook.ShadowHook;

/* renamed from: X.0jGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1278600jGh {
    public int LIZ = ShadowHook.defaultMode;
    public boolean LIZIZ;
    public boolean LIZJ;

    public final C1278610jGi LIZ() {
        C1278610jGi c1278610jGi = new C1278610jGi();
        c1278610jGi.LIZ = this.LIZ;
        c1278610jGi.LIZIZ = this.LIZIZ;
        c1278610jGi.LIZJ = this.LIZJ;
        return c1278610jGi;
    }

    public final void LIZIZ(ShadowHook.Mode mode) {
        this.LIZ = mode.getValue();
    }
}
