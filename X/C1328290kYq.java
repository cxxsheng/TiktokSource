package X;

import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kYq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328290kYq {
    public final int LIZ;
    public Object LIZIZ;

    public final boolean LIZ() {
        return SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 2}).contains(Integer.valueOf(this.LIZ));
    }

    public final boolean LIZIZ() {
        return SetsKt__SetsKt.setOf((Object[]) new Integer[]{3, 4}).contains(Integer.valueOf(this.LIZ));
    }

    public C1328290kYq(int i, String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = i;
    }
}
