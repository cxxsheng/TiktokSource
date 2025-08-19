package X;

import com.bytedance.android.live.core.setting.v2.helper.MapDeserializerDoubleAsIntFix;
import com.bytedance.android.live.core.setting.v2.helper.SettingBooleanTypeAdapter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DaE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345750DaE {
    public static final Gson LIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(new TypeToken<HashMap<String, Object>>() { // from class: X.0BHw
        }.getType(), new MapDeserializerDoubleAsIntFix());
        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new SettingBooleanTypeAdapter());
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "GsonBuilder()\n          …())\n            .create()");
        LIZ = gsonCreate;
    }

    public static Object LIZ(Object value, Type type) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!Intrinsics.areEqual(type, String.class) && !Intrinsics.areEqual(type, (Object) null)) {
            return GsonProtectorUtils.fromJson(LIZ, value.toString(), type);
        }
        Gson gson = LIZ;
        return GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, value.toString()), type);
    }
}
