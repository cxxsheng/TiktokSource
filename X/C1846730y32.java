package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y32, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846730y32 {
    public final float LIZ;
    public float LIZIZ;

    public C1846730y32(C1846740y33 fontMode) {
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        this.LIZ = fontMode.LIZ;
        float f = fontMode.LIZIZ;
        this.LIZIZ = f < 1.13f ? 1.13f : f;
    }

    public C1846730y32(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
