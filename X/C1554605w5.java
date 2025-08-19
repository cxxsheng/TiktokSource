package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;

/* renamed from: X.05w5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1554605w5 {
    public static void LIZ(C1481430oXq c1481430oXq) {
        String string;
        String str;
        String string2;
        String string3;
        HashMap map = new HashMap();
        if (c1481430oXq == null || (string = Integer.valueOf(c1481430oXq.b).toString()) == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        map.put("type", string);
        if (c1481430oXq == null || (str = c1481430oXq.a) == null) {
            str = "";
        }
        map.put(MiPushMessage.KEY_CONTENT, str);
        String str2 = "0";
        if (c1481430oXq == null || (string2 = Integer.valueOf(c1481430oXq.o).toString()) == null) {
            string2 = "0";
        }
        map.put("notice_time", string2);
        if (c1481430oXq != null && (string3 = Integer.valueOf(c1481430oXq.c).toString()) != null) {
            str2 = string3;
        }
        map.put("version", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_notice_info_show", map, Room.class, new C274780Aj3());
    }
}
