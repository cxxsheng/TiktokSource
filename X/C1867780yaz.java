package X;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yaz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1867780yaz {
    public static final C1867780yaz LIZ = new C1867780yaz();
    public static final ArrayList<Object> LIZIZ = new ArrayList<>();

    static {
        new HashMap();
    }

    public static void LIZ(Object... value) {
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (C1867780yaz.class) {
            int length = value.length;
            int i = 0;
            while (i < length) {
                Object obj = value[i];
                i++;
                LIZIZ.add(obj);
            }
        }
    }

    public static void LIZIZ(Object... value) {
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (C1867780yaz.class) {
            int length = value.length;
            int i = 0;
            while (i < length) {
                Object obj = value[i];
                i++;
                LIZIZ.remove(obj);
            }
        }
    }
}
