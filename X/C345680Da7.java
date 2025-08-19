package X;

import com.bytedance.locallife.live.util.LiveLocalLifeGsonUtil;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Da7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345680Da7 {
    public static Gson LIZ() {
        if (LiveLocalLifeGsonUtil.LIZ == null) {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(new TypeToken<List<? extends Object>>() { // from class: X.01m0
            }.getType(), new LiveLocalLifeGsonUtil.FixNumberTypeAdapter());
            gsonBuilder.registerTypeAdapter(new TypeToken<Map<?, ? extends Object>>() { // from class: X.0DaB
            }.getType(), new LiveLocalLifeGsonUtil.FixNumberTypeAdapter());
            gsonBuilder.registerTypeAdapter(new TypeToken<HashMap<?, Object>>() { // from class: X.0AmA
            }.getType(), new LiveLocalLifeGsonUtil.FixNumberTypeAdapter());
            LiveLocalLifeGsonUtil.LIZ = gsonBuilder.create();
        }
        Gson gson = LiveLocalLifeGsonUtil.LIZ;
        Intrinsics.checkNotNull(gson);
        return gson;
    }
}
