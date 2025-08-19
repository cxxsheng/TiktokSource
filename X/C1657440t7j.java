package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t7j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657440t7j implements InterfaceC1657450t7k {
    public static final /* synthetic */ int LIZIZ = 0;
    public final HashMap<Class<? extends InterfaceC1657270t7S>, InterfaceC1657270t7S> LIZ = new HashMap<>();

    @Override // X.InterfaceC1657450t7k
    public final <T extends InterfaceC1657270t7S> T get(Class<T> clazz) {
        Class<?> cls;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        T t2 = (T) this.LIZ.get(clazz);
        if (t2 != null) {
            cls = t2.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls, clazz) || t2 == null) {
            return null;
        }
        return t2;
    }

    public final <T extends InterfaceC1657270t7S> void LIZ(Class<T> clazz, T context) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.put(clazz, context);
    }
}
