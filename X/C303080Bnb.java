package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bnb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303080Bnb {
    public static final Map<Integer, String> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        linkedHashMap.put(1, "like");
        linkedHashMap.put(2, "favorite");
        linkedHashMap.put(3, "create");
        linkedHashMap.put(4, "watched");
    }

    public static void LIZIZ(Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            logMap.put("user_type", "anchor");
        } else {
            logMap.put("user_type", "guest");
        }
    }

    public static void LIZJ(Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            logMap.put("user_type", "anchor");
        } else if (C0C7H.LJIIJ().LJIIL()) {
            logMap.put("user_type", "guest");
        } else {
            logMap.put("user_type", "audience");
        }
    }

    public static void LIZ(int i, int i2, long j, String anchorId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        anchorId.toString();
        linkedHashMap.put("anchor_id", anchorId);
        linkedHashMap.put("room_id", String.valueOf(j));
        LIZIZ(linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) LIZ;
        Object obj = linkedHashMap2.get(Integer.valueOf(i));
        if (obj == null) {
            obj = "";
        }
        linkedHashMap.put("tab_show", obj);
        linkedHashMap.put("item_num", String.valueOf(i2));
        MiddlewareLiveLogger.inst().sendLog("livesdk_video_comment_list_show", linkedHashMap, new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_video_comment_list_show: tab_show =");
        sb.append((String) linkedHashMap2.get(Integer.valueOf(i)));
        sb.append(", itemNum=");
        sb.append(i2);
        ALogger.i("LiveVideoCommentPlayLog", StringBuilderCache.release(sb));
    }
}
