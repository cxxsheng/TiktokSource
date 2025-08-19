package com.bytedance.android.live.core.cmc;

import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes23.dex */
public class CMCIdentifyGen {
    public static String genRoomIdentify(DataCenter dataCenter) {
        if (dataCenter == null) {
            return "";
        }
        return genRoomIdentify(((Long) dataCenter.get("data_room_id", (String) (-1L))).longValue(), ((Integer) dataCenter.get("data_fragment_hashcode", (String) (-1))).intValue());
    }

    public static String genRoomIdentify(long j, int i) {
        if (j < 0 || i < 0) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(j);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(i);
        return StringBuilderCache.release(sb);
    }
}
