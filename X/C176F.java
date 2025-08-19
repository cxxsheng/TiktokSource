package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.176F, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C176F {
    public static final float LIZ(AnonymousClass1793 anonymousClass1793) {
        Intrinsics.checkNotNullParameter(anonymousClass1793, "<this>");
        if (Float.compare(0.0f, anonymousClass1793.getRatio()) >= 0) {
            return 0.72f;
        }
        return anonymousClass1793.getRatio();
    }
}
