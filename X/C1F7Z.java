package X;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDate;

/* renamed from: X.1F7Z, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F7Z extends AbstractC2305041F4h<LocalDate, C2305961F7v> {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C1F4Q<C1F78> LIZ;

    @Override // X.AbstractC2305041F4h
    public final C1F4Q<C1F78> LIZIZ() {
        return this.LIZ;
    }

    @Override // X.AbstractC2305041F4h
    public final C1F45 LIZJ() {
        return C2305771F7c.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1F7Z(C1F4Q<? super C1F78> actualFormat) {
        Intrinsics.checkNotNullParameter(actualFormat, "actualFormat");
        this.LIZ = actualFormat;
    }

    @Override // X.AbstractC2305041F4h
    public final LocalDate LIZLLL(C1F45 c1f45) {
        C2305961F7v intermediate = (C2305961F7v) c1f45;
        Intrinsics.checkNotNullParameter(intermediate, "intermediate");
        return intermediate.LIZJ();
    }
}
