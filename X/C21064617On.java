package X;

import com.bytedance.android.live.revenue.common.JsonObjectAccessor;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17On, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21064617On {
    public static final C21064617On LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    public final C21064717Oo LIZ() {
        return (C21064717Oo) LIZJ.getValue(this, LIZIZ[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C21064617On.class, "config", "getConfig()Lcom/bytedance/android/live/profit/livepet/config/LivePetConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl};
        LIZIZ = kPropertyArr;
        LIZ = new C21064617On();
        C0Q60 c0q60 = new C0Q60("live_pet_config", new C21064717Oo(), TypesJVMKt.getJavaType(Reflection.typeOf(C21064717Oo.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }

    public final C17P0 LIZIZ(long j) {
        C17P0 c17p0 = LIZ().LIZIZ().get("default");
        C17P0 c17p02 = LIZ().LIZIZ().get(String.valueOf(j));
        if (c17p02 == null) {
            return c17p0;
        }
        if (c17p0 == null) {
            return c17p02;
        }
        return new C17P0(LIZLLL(c17p0, c17p02));
    }

    public final C21065817Oz LIZJ(long j) {
        C21065817Oz c21065817Oz = LIZ().LIZJ().get("default");
        C21065817Oz c21065817Oz2 = LIZ().LIZJ().get(String.valueOf(j));
        if (c21065817Oz2 == null) {
            return c21065817Oz;
        }
        if (c21065817Oz == null) {
            return c21065817Oz2;
        }
        return new C21065817Oz(LIZLLL(c21065817Oz, c21065817Oz2));
    }

    public static JsonObject LIZLLL(JsonObjectAccessor jsonObjectAccessor, JsonObjectAccessor jsonObjectAccessor2) {
        JsonObject jsonObject = jsonObjectAccessor.LIZ;
        JsonObject jsonObject2 = jsonObjectAccessor2.LIZ;
        JsonObject jsonObjectDeepCopy = jsonObject.deepCopy();
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject2.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Intrinsics.checkNotNull(entry);
            jsonObjectDeepCopy.add((String) entry.getKey(), (JsonElement) entry.getValue());
        }
        Intrinsics.checkNotNull(jsonObjectDeepCopy);
        return jsonObjectDeepCopy;
    }
}
