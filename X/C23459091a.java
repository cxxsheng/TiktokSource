package X;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* renamed from: X.091a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23459091a {
    public static final /* synthetic */ int LIZLLL = 0;
    public final MutableSharedFlow<Object> LIZ;
    public final MutableSharedFlow<Object> LIZIZ;
    public boolean LIZJ;

    public C23459091a(MutableSharedFlow<Object> normalEventFlow, MutableSharedFlow<Object> stickyEventFlow) {
        Intrinsics.checkNotNullParameter(normalEventFlow, "normalEventFlow");
        Intrinsics.checkNotNullParameter(stickyEventFlow, "stickyEventFlow");
        this.LIZ = normalEventFlow;
        this.LIZIZ = stickyEventFlow;
        this.LIZJ = true;
    }
}
