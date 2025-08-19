package com.bytedance.android.livesdk.gift.framework.base.tracejsonhelper;

import com.bytedance.android.livesdk.gift.model.IGift;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* loaded from: classes39.dex */
public final class GiftSerializer implements JsonSerializer<IGift> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(IGift iGift, Type type, JsonSerializationContext jsonSerializationContext) {
        boolean zIsDisplayedOnPanel;
        long id;
        IGift iGift2 = iGift;
        JsonObject jsonObject = new JsonObject();
        if (iGift2 != null) {
            zIsDisplayedOnPanel = iGift2.isDisplayedOnPanel();
        } else {
            zIsDisplayedOnPanel = false;
        }
        jsonObject.addProperty("is_displayed_on_panel", String.valueOf(zIsDisplayedOnPanel));
        if (iGift2 != null) {
            id = iGift2.getId();
        } else {
            id = 0;
        }
        jsonObject.addProperty("id", String.valueOf(id));
        return jsonObject;
    }
}
