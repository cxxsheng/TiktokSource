package X;

import com.google.gson.JsonObject;

/* renamed from: X.17zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21255617zz {
    public static final JsonObject LIZ;

    public static final JsonObject LIZ() {
        return LIZ;
    }

    static {
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("rank", (Number) 0);
        jsonObject2.addProperty("gap_description", (Number) 0);
        jsonObject2.addProperty("fixed_footer_description", (Number) 0);
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty("id", (Number) 0);
        jsonObject3.addProperty("sec_uid", (Number) 0);
        jsonObject3.addProperty("nickname", (Number) 0);
        JsonObject jsonObject4 = new JsonObject();
        JsonObject jsonObject5 = new JsonObject();
        jsonObject5.addProperty("_length", (Number) 1);
        jsonObject4.add("url_list", jsonObject5);
        jsonObject3.add("avatar_thumb", jsonObject4);
        JsonObject jsonObject6 = new JsonObject();
        jsonObject6.addProperty("follow_status", (Number) 0);
        jsonObject3.add("follow_info", jsonObject6);
        JsonObject jsonObject7 = new JsonObject();
        JsonObject jsonObject8 = new JsonObject();
        jsonObject8.addProperty("_length", (Number) (-1));
        jsonObject7.add("room_ids", jsonObject8);
        jsonObject3.add("own_room", jsonObject7);
        jsonObject2.add("user", jsonObject3);
        jsonObject.addProperty("delta_time", (Number) 0);
        jsonObject.addProperty("subtitle", (Number) 0);
        jsonObject.addProperty("region_name", (Number) 0);
        jsonObject.addProperty("rules_url_v2", (Number) 0);
        jsonObject.addProperty("charts_description", (Number) 0);
        jsonObject.add("anchor_info", jsonObject2);
        JsonObject jsonObject9 = new JsonObject();
        jsonObject9.addProperty("_length", (Number) (-1));
        jsonObject9.add("_filter_keys", jsonObject2);
        jsonObject.add("ranks", jsonObject9);
        LIZ = jsonObject;
    }
}
