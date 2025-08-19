package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GRN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GRN {
    public final Function1<Boolean, Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0GRN(Function1<? super Boolean, Unit> backToRecord, Function0<Unit> fetchPanels, Function0<Unit> fetchLoraPortrait) {
        Intrinsics.checkNotNullParameter(backToRecord, "backToRecord");
        Intrinsics.checkNotNullParameter(fetchPanels, "fetchPanels");
        Intrinsics.checkNotNullParameter(fetchLoraPortrait, "fetchLoraPortrait");
        this.LIZ = backToRecord;
        this.LIZIZ = fetchPanels;
        this.LIZJ = fetchLoraPortrait;
    }
}
