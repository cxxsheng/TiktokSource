package X;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livelite.gson.BooleanTypeAdapter;
import com.bytedance.android.livelite.gson.FeedItemTypeAdapter;
import com.bytedance.android.livelite.gson.RoomTypeAdapter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* renamed from: X.0fo2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145510fo2 {
    public static final Gson LIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        gsonBuilder.registerTypeAdapter(Room.class, new RoomTypeAdapter());
        gsonBuilder.registerTypeAdapter(FeedItem.class, new FeedItemTypeAdapter());
        gsonBuilder.registerTypeAdapter(Boolean.class, new BooleanTypeAdapter());
        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanTypeAdapter());
        gsonBuilder.create();
        LIZ = new Gson();
    }
}
