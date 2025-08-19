package com.bytedance.android.live.room.enterprocess;

import X.C18486075t;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import java.util.HashMap;

/* loaded from: classes34.dex */
public interface IInteractionBizInterceptor {
    void doDiggActionWithToken(Context context);

    void processContinueAfterWidgetLoaded();

    void processFetchRoomState(Room room, Bundle bundle, DataCenter dataCenter, HashMap<String, String> map, HashMap<String, String> map2, C18486075t c18486075t, Boolean[] boolArr);

    void processPrepareWidget(Context context, WidgetManager widgetManager, MiddlewareRoomContext middlewareRoomContext);
}
