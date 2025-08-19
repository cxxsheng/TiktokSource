package X;

import com.bytedance.widget.template.AppWidgetKey;
import com.bytedance.widget.template.BaseAppWidgetAction;

/* renamed from: X.0I3K, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0I3K extends BaseAppWidgetAction {
    public final C0I3J LIZIZ = new C0I3J(this);

    public abstract AppWidgetKey LJFF();

    @Override // com.bytedance.widget.template.BaseAppWidgetAction
    public C0I3V LIZ() {
        return this.LIZIZ;
    }

    public final void LJI(String str) {
        new C1110320etH(LJFF().getValue(), str, System.currentTimeMillis());
        int i = C553101yw.LIZ;
    }
}
