package X;

import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0laa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367810laa {
    public final Function1<ViewGroup, InterfaceC1367630laI> LIZ;
    public final Function1<Long, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1367810laa(Function1<? super ViewGroup, ? extends InterfaceC1367630laI> createPanelView, Function1<? super Long, Unit> mobShowPerf, Function0<Unit> onHideAnimateEnd) {
        Intrinsics.checkNotNullParameter(createPanelView, "createPanelView");
        Intrinsics.checkNotNullParameter(mobShowPerf, "mobShowPerf");
        Intrinsics.checkNotNullParameter(onHideAnimateEnd, "onHideAnimateEnd");
        this.LIZ = createPanelView;
        this.LIZIZ = mobShowPerf;
        this.LIZJ = onHideAnimateEnd;
    }
}
