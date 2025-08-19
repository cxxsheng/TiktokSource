package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274860jAf extends C1274870jAg {
    public volatile boolean LIZIZ;

    @Override // X.InterfaceC1273570j8a
    public final synchronized void init() {
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        this.LIZ.invoke();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1274860jAf(Function0<Unit> initBlock) {
        super(initBlock);
        Intrinsics.checkNotNullParameter(initBlock, "initBlock");
    }
}
