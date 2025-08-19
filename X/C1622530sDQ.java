package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sDQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622530sDQ extends C1622500sDN {
    public final Throwable LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1622530sDQ(Throwable throwable) {
        super("任务链执行异常");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.LIZIZ = throwable;
    }
}
