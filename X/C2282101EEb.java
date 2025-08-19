package X;

import com.bytedance.android.livesdk.schema.model.RoomSchemaMode;
import java.util.HashMap;

/* renamed from: X.1EEb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282101EEb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(RoomSchemaMode roomSchemaMode) {
        String userId;
        String userId2;
        String fromGroupId;
        String enterFrom;
        HashMap map = new HashMap();
        String str = "";
        if (roomSchemaMode == null || (userId = roomSchemaMode.getUserId()) == null) {
            userId = "";
        }
        map.put("author_id", userId);
        if (roomSchemaMode == null || (userId2 = roomSchemaMode.getUserId()) == null) {
            userId2 = "";
        }
        map.put("anchor_id", userId2);
        map.put("enter_method", "share_to_diary");
        if (roomSchemaMode == null || (fromGroupId = roomSchemaMode.getFromGroupId()) == null) {
            fromGroupId = "";
        }
        map.put("from_group_id", fromGroupId);
        if (roomSchemaMode != null && (enterFrom = roomSchemaMode.getEnterFrom()) != null) {
            str = enterFrom;
        }
        map.put("enter_from", str);
        C2359291HGy.LIZLLL().sendLogNoPrefix("enter_personal_detail", map, new Object[0]);
    }
}
