package com.bytedance.android.livesdk.gift.framework.base.tracejsonhelper;

import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.List;

/* loaded from: classes27.dex */
public final class GiftPageSerializer implements JsonSerializer<IGiftPage> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(IGiftPage iGiftPage, Type type, JsonSerializationContext jsonSerializationContext) {
        int pageType;
        String pageName;
        List<IGift> gifts;
        IGiftPage iGiftPage2 = iGiftPage;
        JsonObject jsonObject = new JsonObject();
        boolean display = false;
        if (iGiftPage2 != null) {
            pageType = iGiftPage2.getPageType();
        } else {
            pageType = 0;
        }
        jsonObject.addProperty("page_type", String.valueOf(pageType));
        Object obj = "";
        if (iGiftPage2 == null || (pageName = iGiftPage2.getPageName()) == null) {
            pageName = "";
        }
        jsonObject.addProperty("page_name", pageName);
        if (iGiftPage2 != null) {
            display = iGiftPage2.getDisplay();
        }
        jsonObject.addProperty("display", String.valueOf(display));
        if (iGiftPage2 != null && (gifts = iGiftPage2.getGifts()) != null) {
            obj = gifts;
        }
        jsonObject.addProperty("gifts", String.valueOf(obj));
        return jsonObject;
    }
}
