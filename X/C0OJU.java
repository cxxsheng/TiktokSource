package X;

import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import java.util.Map;

/* renamed from: X.0OJU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OJU extends ECEventV3 {
    public final void LJIIJ(Map map) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                LIZLLL((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    public C0OJU(String str) {
        super(str);
        String strLJIIJJI = C622130OLo.LJIIJJI("room_id");
        String strLJIIJJI2 = C622130OLo.LJIIJJI("room_unique_key");
        LIZLLL("enter_method", C622130OLo.LJI());
        LIZLLL("anchor_id", C622130OLo.LJIIJJI("anchor_id"));
        LIZLLL("room_id", strLJIIJJI);
        LIZLLL("action_type", C622130OLo.LJIIJJI("action_type"));
        LIZLLL("request_id", C622130OLo.LJIIJJI("request_id"));
        LIZLLL("enter_from_merge", C622130OLo.LJIIJJI("enter_from_merge"));
        LIZLLL("follow_status", C622130OLo.LJIIJJI("follow_status"));
        LIZLLL("screen_type", C622130OLo.LJIILJJIL(strLJIIJJI, strLJIIJJI2));
        LIZLLL("group_id", C622130OLo.LJIIJJI("group_id"));
        LIZLLL("ecom_group_type", C622130OLo.LJIIJJI("group_type"));
        LIZLLL("enter_from", "live");
        LIZLLL("EVENT_ORIGIN_FEATURE", "TEMAI");
    }
}
