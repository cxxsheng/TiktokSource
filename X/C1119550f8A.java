package X;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.gson.BooleanTypeAdapterForSaaS;
import com.bytedance.android.live.gson.FeedItemTypeAdapter;
import com.bytedance.android.live.gson.RoomTypeAdapter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;

/* renamed from: X.0f8A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1119550f8A {
    public static final Gson LIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        gsonBuilder.registerTypeAdapter(Room.class, new RoomTypeAdapter());
        gsonBuilder.registerTypeAdapter(FeedItem.class, new FeedItemTypeAdapter());
        gsonBuilder.registerTypeAdapter(Boolean.class, new BooleanTypeAdapterForSaaS());
        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanTypeAdapterForSaaS());
        LIZ = gsonBuilder.create();
        new Gson();
        new JsonParser();
    }
}
