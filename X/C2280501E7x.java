package X;

import android.util.LruCache;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.LiveRoomProvider;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1E7x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2280501E7x extends LruCache<String, Object> {
    public C2280501E7x(int i) {
        super(i);
    }

    public final void LIZ(Object controller, String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
            LiveRoomProvider.INSTANCE.getKEY_MAP().put(roomId, uniqueKey);
            roomId = uniqueKey;
        }
        put(roomId, controller);
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, String str, Object obj, Object obj2) {
        Object key;
        Object next;
        String str2 = str;
        super.entryRemoved(z, str2, obj, obj2);
        LiveRoomProvider liveRoomProvider = LiveRoomProvider.INSTANCE;
        Map<String, String> key_map = liveRoomProvider.getKEY_MAP();
        Iterator<T> it = liveRoomProvider.getKEY_MAP().entrySet().iterator();
        while (true) {
            key = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Map.Entry) next).getValue(), str2)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            key = entry.getKey();
        }
        TypeIntrinsics.asMutableMap(key_map).remove(key);
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("out of cache capacity, roomId = ");
            sb.append(str2);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (!ControllerCenter.LIZ()) {
                C1E81 c1e81 = new C1E81();
                c1e81.LJIIJ("remove controller from cache");
                if (str2 == null) {
                    str2 = "null";
                }
                c1e81.LIZLLL("c_invoke_room_id", str2);
                c1e81.LIZLLL("env", "DEFAULT");
            }
        }
        if (obj != null) {
            LiveRoomProvider.INSTANCE.clearController(obj);
        }
    }
}
