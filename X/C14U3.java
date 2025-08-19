package X;

import com.bytedance.android.livesdkapi.depend.model.live.IChatGroupExtendData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* renamed from: X.14U3, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C14U3 {
    String getRoomOwnerId();

    String getRoomSecOwnerId();

    String getSecSender();

    String getShareTypeEcom();

    boolean isPkCard();

    void setRoomData(HashMap<String, Room> map, HashMap<String, List<IChatGroupExtendData>> map2, HashMap<String, Long> map3, Set<Long> set, HashMap<String, C2249371CuC> map4, HashMap<String, Boolean> map5);

    void updateRoomLivePendant();

    void updateState();

    boolean useCache();
}
