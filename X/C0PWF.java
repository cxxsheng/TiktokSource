package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0PWF, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0PWF {
    DataCenter getDataCenter();

    Fragment getFragment();

    MiddlewareRoomWidget getKtvControlWidget();

    InterfaceC1564405xf getLayerManager();

    MiddlewareBaseLayerContext getLiveLayerContext();

    InterfaceC639450Ovs getLiveStream();

    MiddlewareRoomContext getMiddlewareDataContext();

    RecyclableWidgetManager getWidgetManager();

    void setKtvControlWidget(MiddlewareRoomWidget middlewareRoomWidget);

    void setMIsKtvLoaded(boolean z);

    void updatePublicScreenWidth(String str);
}
