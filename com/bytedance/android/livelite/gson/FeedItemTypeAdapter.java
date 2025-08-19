package com.bytedance.android.livelite.gson;

import X.C1145510fo2;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* loaded from: classes19.dex */
public class FeedItemTypeAdapter implements JsonDeserializer<FeedItem>, JsonSerializer<FeedItem> {
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(FeedItem feedItem, Type type, JsonSerializationContext jsonSerializationContext) {
        FeedItem feedItem2 = feedItem;
        Gson gson = C1145510fo2.LIZ;
        JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(gson, feedItem2).getAsJsonObject();
        asJsonObject.add("data", GsonProtectorUtils.toJsonTree(gson, feedItem2.getRoom(), Room.class));
        return asJsonObject;
    }

    @Override // com.google.gson.JsonDeserializer
    public final FeedItem deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        try {
            FeedItem feedItem = (FeedItem) C1145510fo2.LIZ.fromJson(jsonElement, FeedItem.class);
            feedItem.init();
            feedItem.getRoom().init();
            return feedItem;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv12.gs.fee288", "des2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw new JsonParseException("error type");
        }
    }
}
