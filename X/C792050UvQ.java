package X;

import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792050UvQ {
    public static void onLifecycleEvent(InterfaceC792060UvR interfaceC792060UvR, FluxComponentLifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        switch (C791990UvK.LIZ[event.ordinal()]) {
            case 1:
                interfaceC792060UvR.LLLILZLLLI();
                return;
            case 2:
                interfaceC792060UvR.A();
                return;
            case 3:
                interfaceC792060UvR.LLLILZ();
                return;
            case 4:
                interfaceC792060UvR.LLILZIL();
                return;
            case 5:
                interfaceC792060UvR.LJLLLL();
                return;
            case 6:
                interfaceC792060UvR.LLZZJLIL();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
