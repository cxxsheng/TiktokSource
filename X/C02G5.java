package X;

import java.util.Map;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.02G5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02G5 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(C5745025s c5745025s) {
        for (Map.Entry entry : C02G7.LIZIZ(c5745025s.LIZIZ).entrySet()) {
            c5745025s.LIZ.put(entry.getKey(), SetsKt__SetsKt.mutableSetOf(C02G6.LIZ((String) entry.getValue())));
        }
    }
}
