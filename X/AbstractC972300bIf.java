package X;

import com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshEngine;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bIf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC972300bIf {
    public final InterfaceC973680bKt LIZ;
    public final C973600bKl LIZIZ;
    public final C972280bId LIZJ;

    public abstract Object LIZ(GrouponRefreshEngine grouponRefreshEngine, C972460bIv c972460bIv, Continuation<? super C370490EXs> continuation);

    public AbstractC972300bIf(InterfaceC973680bKt interfaceC973680bKt, C973600bKl event, C972280bId c972280bId) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = interfaceC973680bKt;
        this.LIZIZ = event;
        this.LIZJ = c972280bId;
    }
}
