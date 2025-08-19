package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G5B, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G5B {
    public static final C1G5A LIZIZ(C1G5A setParentSpan, C1G5C c1g5c) {
        Intrinsics.checkNotNullParameter(setParentSpan, "$this$setParentSpan");
        if (c1g5c == null) {
            setParentSpan.LIZJ();
            return setParentSpan;
        }
        C1A44 c1a44 = C1A45.LIZIZ;
        C1G62 c1g62Current = c1a44.current();
        if (c1g62Current == null) {
            c1g62Current = c1a44.root();
        }
        setParentSpan.LIZLLL(c1g5c.LJ(c1g62Current));
        return setParentSpan;
    }

    public static final void LIZ(C1G5C setAttrs, Map<String, String> attrs) {
        Intrinsics.checkNotNullParameter(setAttrs, "$this$setAttrs");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        for (Map.Entry<String, String> entry : attrs.entrySet()) {
            setAttrs.setAttribute(entry.getKey(), entry.getValue());
        }
    }
}
