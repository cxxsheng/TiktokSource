package X;

import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1622406Gt extends AbstractC1622206Gr<C06LK> {
    public final RecyclableWidgetManager LIZIZ;

    public C1622406Gt(RecyclableWidgetManager widgetManager) {
        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
        this.LIZIZ = widgetManager;
    }

    @Override // X.AbstractC1622206Gr
    public final Element LIZ(InterfaceC16002068f interfaceC16002068f) {
        C06LK attribute = (C06LK) interfaceC16002068f;
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        if (attribute.isServiceWidget()) {
            return new C06LJ(this.LIZIZ, attribute, LIZIZ());
        }
        return new WidgetElement(this.LIZIZ, attribute, LIZIZ());
    }
}
