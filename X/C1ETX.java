package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ETX, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ETX extends AbstractC2286021ETd {
    public final C1ETO e;

    @Override // X.AbstractC2286021ETd, X.AbstractC2285991ETa
    public final Object clone() {
        return new C1ETX(this.e, this.d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1ETX(C1ETO recommendKeyWord, int i) {
        super(i);
        Intrinsics.checkNotNullParameter(recommendKeyWord, "recommendKeyWord");
        this.e = recommendKeyWord;
    }
}
