package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02P3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02P3 {
    public static final Aweme LIZ = (Aweme) Aweme.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
    public static final Map<Pair<Class<?>, String>, Field> LIZIZ;

    static {
        User.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        LIZIZ = new LinkedHashMap();
    }

    public static Field LIZ(Class cls, String str) {
        Pair<Class<?>, String> pair = new Pair<>(cls, str);
        Map<Pair<Class<?>, String>, Field> map = LIZIZ;
        if (map.containsKey(pair)) {
            return (Field) ((LinkedHashMap) map).get(pair);
        }
        Iterator it = ArrayIteratorKt.iterator(cls.getDeclaredFields());
        while (it.hasNext()) {
            Field field = (Field) it.next();
            SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
            if (serializedName != null && Intrinsics.areEqual(serializedName.value(), str)) {
                LIZIZ.put(pair, field);
                return field;
            }
        }
        LIZIZ.put(pair, null);
        return null;
    }
}
