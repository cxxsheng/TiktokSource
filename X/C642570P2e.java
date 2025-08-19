package X;

import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS191S1100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642570P2e {
    public static final Disposable LIZ(C0P4R c0p4r, EventCategory eventCategory, C0P26 c0p26, Function1 onEvent) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        InterfaceC642540P2b interfaceC642540P2b = c0p4r.LIZJ().LJIIIIZZ;
        if (interfaceC642540P2b == null || (strLIZ = interfaceC642540P2b.LIZ(eventCategory, c0p26, onEvent)) == null) {
            strLIZ = "";
        }
        return Disposables.INSTANCE.fromAction(new ALambdaS191S1100000_15(c0p4r, strLIZ, 19));
    }
}
