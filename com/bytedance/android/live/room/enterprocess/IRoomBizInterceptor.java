package com.bytedance.android.live.room.enterprocess;

import X.AbstractC904960ZVj;
import X.C18486075t;
import android.os.Bundle;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes34.dex */
public interface IRoomBizInterceptor {
    List<IRoomLifecycleObserver> getExtraLifecycleObserverV2(AbstractC904960ZVj abstractC904960ZVj);

    void processFetchRoomState(DataCenter dataCenter, HashMap<String, String> map, C18486075t c18486075t, Boolean[] boolArr);

    void processOnCreate(Bundle bundle, DataCenter dataCenter);

    void processShowInteractionFragment(Bundle bundle, DataCenter dataCenter, Room room);
}
