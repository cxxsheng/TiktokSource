package X;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.UtcOffset;

/* renamed from: X.1F7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305751F7a extends AbstractC2305041F4h<UtcOffset, C2305981F7x> {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C1F4Q<C1F7A> LIZ;

    @Override // X.AbstractC2305041F4h
    public final C1F4Q<C1F7A> LIZIZ() {
        return this.LIZ;
    }

    @Override // X.AbstractC2305041F4h
    public final C1F45 LIZJ() {
        return C2305861F7l.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2305751F7a(C1F4Q<? super C1F7A> actualFormat) {
        Intrinsics.checkNotNullParameter(actualFormat, "actualFormat");
        this.LIZ = actualFormat;
    }

    @Override // X.AbstractC2305041F4h
    public final UtcOffset LIZLLL(C1F45 c1f45) {
        C2305981F7x intermediate = (C2305981F7x) c1f45;
        Intrinsics.checkNotNullParameter(intermediate, "intermediate");
        return intermediate.LIZ();
    }
}
