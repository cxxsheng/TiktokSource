package X;

import Y.ARunnableS363S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273600j8d {
    public final /* synthetic */ C1273590j8c LIZ;

    public final void finalize() {
        C1273590j8c c1273590j8c = this.LIZ;
        c1273590j8c.LIZ.post(new ARunnableS363S0100000_27(c1273590j8c, 10));
    }

    public C1273600j8d(C1273590j8c this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this.LIZ = this$0;
    }
}
