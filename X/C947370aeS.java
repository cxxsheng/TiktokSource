package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aeS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947370aeS {
    public final C947180ae9 LIZ;
    public final InterfaceC947430aeY LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final Function1<? super String, Unit> LIZLLL;

    public C947370aeS(C947180ae9 c947180ae9, InterfaceC947430aeY endLiveInfo, Function0<Boolean> showDynamicCard, Function1<? super String, Unit> handleXTabClick) {
        Intrinsics.checkNotNullParameter(endLiveInfo, "endLiveInfo");
        Intrinsics.checkNotNullParameter(showDynamicCard, "showDynamicCard");
        Intrinsics.checkNotNullParameter(handleXTabClick, "handleXTabClick");
        this.LIZ = c947180ae9;
        this.LIZIZ = endLiveInfo;
        this.LIZJ = showDynamicCard;
        this.LIZLLL = handleXTabClick;
    }
}
