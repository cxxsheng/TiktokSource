package X;

import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BEH, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BEH {
    public static final void LIZIZ(Map map, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry entry : map.entrySet()) {
            eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public static final void LIZ(String key, String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(str)) {
            eventMapBuilder.appendParam(key, str);
        }
    }
}
