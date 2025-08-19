package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.06Px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1646206Px {
    public static boolean LIZ(Room room) {
        boolean z;
        LiveToolbarData liveToolbarData;
        List<ToolbarComponentData> landScapeTop;
        if (room != null && (liveToolbarData = room.toolbarData) != null && (landScapeTop = liveToolbarData.getLandScapeTop()) != null) {
            Iterator<T> it = landScapeTop.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ToolbarComponentData) next).getId() == 20) {
                    if (next != null) {
                        z = true;
                    }
                }
            }
            z = false;
        } else {
            z = false;
        }
        if (room != null && room.isMergeVSRoom()) {
            return true;
        }
        return z;
    }
}
