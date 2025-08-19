package com.bytedance.android.livesdk.interactivity.api;

import X.C1442240nWd;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.RoomIntroService")
/* loaded from: classes16.dex */
public interface IRoomIntroService extends IService {
    String getRoomIntroDialogTag();

    void openRoomIntroDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode, Long l, C1442240nWd c1442240nWd, Function1<? super C1442240nWd, Unit> function1, Function1<? super Boolean, Unit> function12);
}
