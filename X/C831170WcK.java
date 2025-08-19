package X;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831170WcK {
    public static final C831180WcL LIZ = new ThreadLocal<DecimalFormat>() { // from class: X.0WcL
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.text.DecimalFormat, java.text.NumberFormat] */
        @Override // java.lang.ThreadLocal
        public final DecimalFormat initialValue() {
            ?? numberFormat = NumberFormat.getInstance();
            Intrinsics.checkNotNull(numberFormat, "null cannot be cast to non-null type java.text.DecimalFormat");
            return numberFormat;
        }
    };
}
