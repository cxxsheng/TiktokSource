package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

/* renamed from: X.02Of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C622602Of {
    public static String LIZIZ(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName != null) {
            return serializedName.value();
        }
        return field.getName();
    }

    public static JsonObject LIZ(Object obj, JsonSerializationContext jsonSerializationContext) {
        boolean z;
        JsonObject jsonObject = new JsonObject();
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
            arrayList.addAll(Arrays.asList(superclass.getDeclaredFields()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Field field = (Field) it.next();
            if (field.getAnnotation(Expose.class) != null) {
                z = true;
            } else {
                z = false;
            }
            boolean zIsTransient = Modifier.isTransient(field.getModifiers());
            if (!z && !zIsTransient) {
                arrayList2.add(field);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            arrayList2.sort(new Comparator<Field>() { // from class: X.02Og
                @Override // java.util.Comparator
                public final int compare(Field field2, Field field3) {
                    return C622602Of.LIZIZ(field2).compareTo(C622602Of.LIZIZ(field3));
                }
            });
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Field field2 = (Field) it2.next();
            try {
                jsonObject.add(LIZIZ(field2), jsonSerializationContext.serialize(field2.get(obj)));
            } catch (IllegalAccessException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jsonObject;
    }
}
