package X;

import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;

/* renamed from: X.06UO, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06UO {
    public static boolean LIZ(LiveWidget liveWidget) {
        Widget.WidgetCallback widgetCallback;
        WidgetManager widgetManager;
        if (liveWidget.dataCenter == null || !liveWidget.isViewValid || (widgetCallback = liveWidget.widgetCallback) == null || (widgetManager = widgetCallback.getWidgetManager()) == null || !widgetManager.isAdded()) {
            return false;
        }
        return true;
    }
}
