package X;

import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* renamed from: X.0Zyq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921570Zyq {
    public static Room LIZ(long j) {
        C941030aUE<Room> c941030aUEBody = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).getRoomStats(false, j, 3).execute().body();
        R r = c941030aUEBody.extra;
        if (r != 0) {
            c941030aUEBody.data.nowTime = r.now / 1000;
        }
        return c941030aUEBody.data;
    }
}
