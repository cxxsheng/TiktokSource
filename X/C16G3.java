package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16G3, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16G3 {
    public int LIZ;
    public final C16G7 LIZIZ;

    public final int LIZ() {
        return (this.LIZ + this.LIZIZ.LJ.size()) - 1;
    }

    public C16G3(int i, C16G7 commentData) {
        Intrinsics.checkNotNullParameter(commentData, "commentData");
        this.LIZ = i;
        this.LIZIZ = commentData;
    }
}
