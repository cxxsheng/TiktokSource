package X;

import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R7p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694940R7p extends C0RK1<Boolean> {
    public final FlowControl LIZ;
    public final Function1<Boolean, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C694940R7p(String localPath, FlowControl flowControl, Function1<? super Boolean, Unit> endAction) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(flowControl, "flowControl");
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        this.LIZ = flowControl;
        this.LIZIZ = endAction;
    }
}
