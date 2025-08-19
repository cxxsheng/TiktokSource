package X;

import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import java.util.HashMap;
import org.json.JSONException;

/* renamed from: X.0rvY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1611450rvY implements OnMessageDuplicateListener {
    public final InterfaceC1144304Sw<Long> a;

    public C1611450rvY(InterfaceC1144304Sw<Long> interfaceC1144304Sw) {
        this.a = interfaceC1144304Sw;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener
    public final void onMessageDuplicated(long j, int i, int i2, long j2) throws JSONException {
        long jLongValue = this.a.get().longValue();
        HashMap map = new HashMap();
        map.put("room_id", Long.valueOf(jLongValue));
        map.put("msg_id", Long.valueOf(j));
        map.put("first_src", Integer.valueOf(i));
        map.put("last_src", Integer.valueOf(i2));
        map.put("delay", Long.valueOf(j2));
        C936910aNa.LJIIIZ(0, "ttlive_room_msg_duplicate_all", j2, map);
    }
}
