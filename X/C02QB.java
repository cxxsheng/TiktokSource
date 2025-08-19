package X;

import android.os.SystemClock;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02QB, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C02QB {
    public volatile transient HashMap<String, JsonElement> LIZ;
    public volatile transient Set<String> LIZIZ;

    public final Set<String> LIZ() {
        SerializedName serializedName;
        String strValue;
        SystemClock.elapsedRealtimeNanos();
        ArrayList arrayList = new ArrayList();
        Class<?> superclass = getClass();
        while (!Intrinsics.areEqual(superclass, C02QB.class)) {
            Field[] declaredFields = superclass.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, declaredFields);
            superclass = superclass.getSuperclass();
            Intrinsics.checkNotNullExpressionValue(superclass, "getSuperclass(...)");
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Field field = (Field) it.next();
            if (!Modifier.isTransient(field.getModifiers()) && (serializedName = (SerializedName) field.getAnnotation(SerializedName.class)) != null && (strValue = serializedName.value()) != null) {
                arrayList2.add(strValue);
            }
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList2);
    }
}
