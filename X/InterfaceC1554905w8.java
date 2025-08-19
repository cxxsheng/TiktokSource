package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.Deprecated;

/* renamed from: X.05w8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1554905w8 extends InterfaceC1445020nb7 {
    Element<?> Ad0(ElementType elementType);

    ViewLayerDelegate<? extends LayerContext> JX0();

    ViewLayerDelegate<? extends LayerContext> Jt0();

    void K11(Widget widget, boolean z, boolean z2);

    @Deprecated(message = "仅Saas同构使用")
    RecyclableWidgetManager Ke0();

    C067O Tw0();

    void Uf0(int i, Widget widget, boolean z, boolean z2);

    PropertyOwner es();

    ViewLayerDelegate<? extends LayerContext> g20();

    PropertyOwner getLoadState();

    void k10(Widget widget);

    void nB(ElementType elementType);

    void rE(ElementType elementType);

    PropertyOwner rz();

    <T extends LiveRecyclableWidget> void uI0(Class<T> cls, boolean z, boolean z2);

    C067N xC0();
}
