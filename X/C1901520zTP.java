package X;

import java.lang.reflect.Field;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zTP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901520zTP {
    public final List<Field> LIZ;
    public final ConcurrentHashMap<Class<?>, List<Field>> LIZIZ;

    public C1901520zTP(List allField) {
        Intrinsics.checkNotNullParameter(allField, "allField");
        this.LIZ = allField;
        this.LIZIZ = new ConcurrentHashMap<>();
    }
}
