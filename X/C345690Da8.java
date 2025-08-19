package X;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeGsonUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Da8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345690Da8 {
    public static Gson LIZ() {
        if (LiveLocalLifeGsonUtil.LIZ == null) {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(new TypeToken<List<? extends Object>>() { // from class: X.01o5
            }.getType(), new LiveLocalLifeGsonUtil.FixNumberTypeAdapter());
            gsonBuilder.registerTypeAdapter(new TypeToken<Map<?, ? extends Object>>() { // from class: X.0DaC
            }.getType(), new LiveLocalLifeGsonUtil.FixNumberTypeAdapter());
            gsonBuilder.registerTypeAdapter(new TypeToken<HashMap<?, Object>>() { // from class: X.0AmB
            }.getType(), new LiveLocalLifeGsonUtil.FixNumberTypeAdapter());
            LiveLocalLifeGsonUtil.LIZ = gsonBuilder.create();
        }
        Gson gson = LiveLocalLifeGsonUtil.LIZ;
        Intrinsics.checkNotNull(gson);
        return gson;
    }
}
