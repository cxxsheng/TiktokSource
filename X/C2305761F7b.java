package X;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalTime;

/* renamed from: X.1F7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305761F7b extends AbstractC2305041F4h<LocalTime, C2305951F7u> {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C1F4Q<InterfaceC2305051F4i> LIZ;

    @Override // X.AbstractC2305041F4h
    public final C1F4Q<InterfaceC2305051F4i> LIZIZ() {
        return this.LIZ;
    }

    @Override // X.AbstractC2305041F4h
    public final C1F45 LIZJ() {
        return C2305791F7e.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2305761F7b(C1F4Q<? super InterfaceC2305051F4i> actualFormat) {
        Intrinsics.checkNotNullParameter(actualFormat, "actualFormat");
        this.LIZ = actualFormat;
    }

    @Override // X.AbstractC2305041F4h
    public final LocalTime LIZLLL(C1F45 c1f45) {
        C2305951F7u intermediate = (C2305951F7u) c1f45;
        Intrinsics.checkNotNullParameter(intermediate, "intermediate");
        return intermediate.LIZIZ();
    }
}
