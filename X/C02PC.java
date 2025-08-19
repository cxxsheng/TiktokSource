package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.revenue.common.JsonObjectAccessor;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.02PC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02PC<T> {
    public final String LIZ;
    public final Type LIZIZ;
    public final T LIZJ;

    public C02PC(String key, Type type) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = key;
        this.LIZIZ = type;
        this.LIZJ = null;
    }

    public final T LIZ(JsonObjectAccessor thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        JsonObject jsonObject = thisRef.LIZ;
        if (jsonObject.has(this.LIZ)) {
            Gson gson = GsonHelper.get();
            Intrinsics.checkNotNullExpressionValue(gson, "get(...)");
            return (T) GsonProtectorUtils.fromJson(gson, jsonObject.get(this.LIZ), this.LIZIZ);
        }
        return this.LIZJ;
    }
}
