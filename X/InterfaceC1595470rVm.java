package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.highlight.container.WidgetHighlightProcessor;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0rVm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1595470rVm {
    View LIZ(int i);

    void LJII(PinContainerHighlightProcessor pinContainerHighlightProcessor);

    void LJJ(WidgetHighlightProcessor widgetHighlightProcessor);

    Context getContext();

    DataCenter getDataCenter();

    RoomContext getDataContext();
}
