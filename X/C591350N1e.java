package X;

import com.bytedance.android.shopping.mall.homepage.card.flexible.model.ComponentDataItem;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.ComponentJsonDeserializer;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItemJsonDeserializer;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0N1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591350N1e {
    public static Gson LIZ;

    public static Gson LIZJ() {
        if (LIZ == null) {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(ComponentDataItem.class, new ComponentJsonDeserializer());
            gsonBuilder.registerTypeAdapter(LayoutItem.class, new LayoutItemJsonDeserializer());
            LIZ = gsonBuilder.create();
        }
        return LIZ;
    }

    public static String LIZLLL(Object obj) {
        return GsonProtectorUtils.toJson(LIZJ(), obj);
    }

    public static <T> T LIZ(JsonObject jsonObject, Class<T> cls) {
        return (T) GsonProtectorUtils.fromJson(LIZJ(), (JsonElement) jsonObject, (Class) cls);
    }

    public static <T> T LIZIZ(String str, Class<T> cls) {
        return (T) GsonProtectorUtils.fromJson(LIZJ(), str, (Class) cls);
    }

    public static <T> List<T> LJ(String str, Class<T[]> cls) {
        Object[] objArr = (Object[]) GsonProtectorUtils.fromJson(LIZJ(), str, (Class) cls);
        if (objArr == null) {
            return new ArrayList();
        }
        return new ArrayList(Arrays.asList(objArr));
    }
}
