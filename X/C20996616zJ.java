package X;

import com.bytedance.ies.sdk.widgets.WidgetManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16zJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20996616zJ {
    public final WidgetManager LIZ;
    public C175J LIZIZ;

    public final void LIZIZ() {
        C175J c175j = this.LIZIZ;
        if (c175j != null) {
            c175j.Kg();
        }
    }

    public final void LIZJ() {
        this.LIZ.unload(this.LIZIZ);
        this.LIZIZ = null;
    }

    public C20996616zJ(WidgetManager widgetManager) {
        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
        this.LIZ = widgetManager;
    }

    public final void LIZ(int i) {
        C175J c175j = new C175J(i);
        this.LIZ.load(c175j);
        this.LIZIZ = c175j;
    }
}
