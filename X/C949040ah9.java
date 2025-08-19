package X;

import java.util.ArrayList;

/* renamed from: X.0ah9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C949040ah9 {
    public static <T> Object[] LIZ(ArrayList<T> arrayList) {
        Object[] array = arrayList.toArray();
        for (int i = 0; i < array.length; i++) {
            Object obj = array[i];
            if (obj instanceof ArrayList) {
                array[i] = LIZ((ArrayList) obj);
            }
        }
        return array;
    }
}
