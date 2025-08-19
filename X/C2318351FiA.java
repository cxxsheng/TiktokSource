package X;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FiA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318351FiA {
    public static final void LIZ(int i, byte[] src, int i2, byte[] dst, int i3) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(dst, "dst");
        ArraysKt.copyInto(src, dst, i2, i, i3 + i);
    }
}
