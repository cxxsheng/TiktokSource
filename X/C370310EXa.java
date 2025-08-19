package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.0EXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370310EXa {
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0EXb] */
    public static final C370320EXb LIZ(final C0EWV a, final C0EWV b, final boolean z) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return new C0EWV() { // from class: X.0EXb
            @Override // X.C0EWV
            public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                C0EWV c0ewv = a;
                C0EWV c0ewv2 = b;
                boolean z2 = z;
                Intrinsics.checkNotNullParameter(property, "property");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(state, "state");
                return Boolean.valueOf(C370310EXa.LIZIZ(c0ewv.LIZ(property, context, state), c0ewv2.LIZ(property, context, state), z2));
            }
        };
    }

    public static final boolean LIZIZ(Object a, Object b, boolean z) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if ((a instanceof Number) && (b instanceof Number)) {
            if (((Number) a).doubleValue() == ((Number) b).doubleValue()) {
                return true;
            }
            return false;
        }
        if (!z && a.getClass() != b.getClass()) {
            if ((a instanceof String) && (b instanceof Number)) {
                return Intrinsics.areEqual(StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull((String) a), ((Number) b).doubleValue());
            }
            if ((b instanceof String) && (a instanceof Number)) {
                return Intrinsics.areEqual(StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull((String) b), ((Number) a).doubleValue());
            }
            return Intrinsics.areEqual(a.toString(), b.toString());
        }
        return Intrinsics.areEqual(a, b);
    }
}
