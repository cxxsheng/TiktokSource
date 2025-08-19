package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.ies.sdk.widgets.Widget;

/* renamed from: X.06LK, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C06LK extends InterfaceC16002068f {
    Class<? extends Widget> LIZIZ();

    Object[] getArgs();

    boolean isHighPriorityAsyncLoad();

    boolean isServiceWidget();

    boolean loadAsync();

    boolean needBuildContainer();

    ViewGroup widgetContainer(Context context);

    InterfaceC15965066u<? extends LayerContext> widgetFactory();
}
