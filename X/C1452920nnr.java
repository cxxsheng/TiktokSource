package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_VISIBILITY_SCOPE_SHARE;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nnr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452920nnr {
    public static final void LIZ(MiddlewareRoomContext middlewareRoomContext, C20675715oe builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (middlewareRoomContext == null) {
            ALogger.e("RoomContextExt", "skip gen param, null roomContext");
            return;
        }
        if (!LIVE_ENABLE_VISIBILITY_SCOPE_SHARE.INSTANCE.getValue().booleanValue()) {
            ALogger.d("RoomContextExt", "skip gen param, switch false");
            return;
        }
        if (!middlewareRoomContext.isAnchor().getValue().booleanValue()) {
            ALogger.d("RoomContextExt", "skip gen param, not anchor");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start gen param, roomContext:[");
        sb.append(middlewareRoomContext.hashCode());
        sb.append(']');
        ALogger.d("RoomContextExt", StringBuilderCache.release(sb));
        int i = middlewareRoomContext.getRoom().getValue().visibilityRange;
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("skip gen param,visibility:");
                    sb2.append(i);
                    ALogger.d("RoomContextExt", StringBuilderCache.release(sb2));
                    return;
                }
                builder.LJZI = true;
                List list = (List) ((InterfaceC1162304Zu) middlewareRoomContext.h6.LIZ(middlewareRoomContext, MiddlewareRoomContext.z8[182])).getValue();
                ArrayList<String> arrayList = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((User) it.next()).getIdStr());
                }
                builder.LLD = arrayList;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("set setBlackUidList,size:");
                sb3.append(arrayList.size());
                ALogger.d("RoomContextExt", StringBuilderCache.release(sb3));
                return;
            }
            builder.LJZI = true;
            List<User> value = middlewareRoomContext.fl1().getValue();
            if (value != null) {
                HashMap<String, String> map = new HashMap<>();
                for (User user : value) {
                    map.put(user.getIdStr(), user.getSecUid());
                }
                builder.LL = map;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("set whiteUidList,size:");
                sb4.append(map.size());
                ALogger.d("RoomContextExt", StringBuilderCache.release(sb4));
                return;
            }
            return;
        }
        builder.LJZI = true;
        builder.LJZL = true;
    }
}
