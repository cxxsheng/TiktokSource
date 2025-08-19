package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06LP, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06LP extends C06LL {
    public final Widget LJ;

    @Override // X.C06LL, X.C06LK
    public final InterfaceC15965066u<? extends LayerContext> widgetFactory() {
        return new InterfaceC15965066u<LayerContext>() { // from class: X.06LQ
            @Override // X.InterfaceC15965066u
            public final Widget LIZ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return this.LIZ.LJ;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06LP(boolean z, boolean z2, Widget widget) {
        super(z, z2, widget.getClass());
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJ = widget;
    }
}
