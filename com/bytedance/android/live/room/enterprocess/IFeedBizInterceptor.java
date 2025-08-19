package com.bytedance.android.live.room.enterprocess;

import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFlushInfo;
import java.util.Map;

/* loaded from: classes23.dex */
public interface IFeedBizInterceptor {
    void onActivityStateChanged(boolean z, LifecycleOwner lifecycleOwner, Lifecycle.Event event);

    void processEnterRoomParam(long j, Bundle bundle);

    void processHandleIntent(Bundle bundle, Bundle bundle2);

    void processInstantiateItem(int i, Intent intent, Bundle bundle, Bundle bundle2);

    void processLogShow(int i, Bundle bundle, Map<String, String> map, RoomFlushInfo roomFlushInfo, Room room);

    void processOnDestroy(Room room, int i, boolean z);

    void processPageSelected(int i, int i2, int i3, Room room, Bundle bundle);

    void processSaveBackRoomInfo(Room room, Bundle bundle, Bundle bundle2, RoomFlushInfo roomFlushInfo);

    void processSetup(String str, String str2, Bundle bundle, Bundle bundle2, Lifecycle lifecycle);

    void processStartFirstRoomRunnable(Bundle bundle, Bundle bundle2);

    int processStatusBarHeight(int i, Intent intent, Bundle bundle);
}
