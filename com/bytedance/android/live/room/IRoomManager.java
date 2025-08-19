package com.bytedance.android.live.room;

import X.C1430760nE7;
import X.C941030aUE;
import android.os.Handler;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public interface IRoomManager extends IService {
    void createRoom(Handler handler, String str, String str2, LiveMode liveMode, int i, long j, boolean z, int i2, int i3, int i4);

    void createRoom(Handler handler, HashMap<String, String> map, int i);

    Observable<C1430760nE7<Room, Extra>> enterRoom(long j, String str, String str2, String str3, String str4);

    Disposable enterRoomInfo(long j, Function1<Object, Unit> function1);

    Disposable enterRoomInfo(Handler handler, long j);

    Observable<C941030aUE<Room>> fetchRoom(HashMap<String, String> map);

    Observable<C941030aUE<Object>> finishRoomAbnormal();

    void finishRoomAbnormal(Handler handler);

    Observable<C941030aUE<Map<String, Room>>> getMultipleRoomInfo(long[] jArr);

    void getRoomStats(Handler handler, boolean z, long j, int i, int i2);

    void getRoomStats(Handler handler, boolean z, long j, int i, int i2, int i3);

    void getRoomStats(Handler handler, boolean z, long j, String str, int i);

    Observable<C941030aUE<Room>> infoByScene(long j, String str);

    void leaveRoom(Handler handler, long j, DataCenter dataCenter, boolean z);

    void sendPlayingPing(Handler handler, long j, long j2, boolean z, int i, DataCenter dataCenter);
}
