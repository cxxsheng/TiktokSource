package X;

import com.ss.android.ugc.aweme.im.IMInternalProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0var, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752380var {
    public final InterfaceC1733310v66 LIZ;
    public int LIZIZ;
    public int LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1752380var() {
        InterfaceC1733310v66 interfaceC1733310v66LJZL = IMInternalProxy.get().getShareService().LJZL(0);
        Intrinsics.checkNotNull(interfaceC1733310v66LJZL);
        this(interfaceC1733310v66LJZL);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1752380var(InterfaceC1733310v66 controller) {
        this(controller, 1);
        Intrinsics.checkNotNullParameter(controller, "controller");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1752380var(InterfaceC1733310v66 controller, int i) {
        this(controller, i, 0);
        Intrinsics.checkNotNullParameter(controller, "controller");
    }

    public C1752380var(InterfaceC1733310v66 controller, int i, int i2) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        InterfaceC1733310v66 interfaceC1733310v66LJZL = IMInternalProxy.get().getShareService().LJZL(0);
        Intrinsics.checkNotNull(interfaceC1733310v66LJZL);
        this.LIZ = interfaceC1733310v66LJZL;
        this.LIZ = controller;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
