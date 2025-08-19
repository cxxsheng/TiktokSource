package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.100M, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C100M implements C100K {
    public final int a;

    @Override // X.C100K
    public final String id() {
        return "rec_user_title";
    }

    public C100M(int i) {
        this.a = i;
    }

    @Override // X.C100K
    public final boolean areItemTheSame(C100K c100k) {
        return C100H.LIZ(this, c100k);
    }

    @Override // X.C100K
    public final boolean areContentsTheSame(C100K other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.areEqual(other, this);
    }
}
