package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QD9, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QD9 implements C0QDC {
    public final List<C0QDS> LIZ;
    public final C0QDG LIZIZ;

    @Override // X.C0QDC
    public final C0QD1 LIZ(C0QD1 c0qd1) {
        return new C0QDK(this, c0qd1);
    }

    public C0QD9(List geckoLayoutConfigReviewList, C670820QCv provider) {
        Intrinsics.checkNotNullParameter(geckoLayoutConfigReviewList, "geckoLayoutConfigReviewList");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = geckoLayoutConfigReviewList;
        this.LIZIZ = provider;
    }
}
