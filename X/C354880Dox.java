package X;

import android.view.View;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C354880Dox implements InterfaceC355780DqP {
    public final C0E62 LIZ;
    public final Function1<C0E66, Unit> LIZIZ;

    @Override // X.InterfaceC355780DqP
    public final C0E62 LIZLLL() {
        return this.LIZ;
    }

    public final View LJI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // X.InterfaceC355780DqP
    public final Map<String, Object> LIZ() {
        Map<String, Object> mapLJJII = this.LIZ.LJJII();
        if (mapLJJII != null) {
            return C337620D5h.LIZIZ(mapLJJII);
        }
        return null;
    }

    @Override // X.InterfaceC355780DqP
    public final Map<String, Object> LIZJ() {
        return C337620D5h.LIZIZ(this.LIZ.LJIIIIZZ());
    }

    public final String LJFF() {
        C0E6Y c0e6yLJIJI = this.LIZ.LJIJI();
        if (c0e6yLJIJI != null) {
            return c0e6yLJIJI.LJIJJ();
        }
        return null;
    }

    public final Map<String, Object> LJ() {
        Map<String, Object> mapLJIIJ;
        C0E6Y c0e6yLJIJI = this.LIZ.LJIJI();
        if (c0e6yLJIJI != null && (mapLJIIJ = c0e6yLJIJI.LJIIJ()) != null) {
            return C337620D5h.LIZIZ(mapLJIIJ);
        }
        return null;
    }

    @Override // X.InterfaceC355780DqP
    public final void LIZIZ(C354910Dp0 eventResponse) {
        Intrinsics.checkNotNullParameter(eventResponse, "eventResponse");
        if (eventResponse.LIZ) {
            this.LIZIZ.invoke(C0E67.LIZJ(eventResponse.LIZJ, eventResponse.LJ, null, 4));
        } else {
            this.LIZIZ.invoke(C0E67.LIZ(eventResponse.LIZJ, eventResponse.LIZLLL, eventResponse.LIZIZ, null, eventResponse.LJ, 40));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C354880Dox(C0E62 eventData, Function1<? super C0E66, Unit> chainNextCallback) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        this.LIZ = eventData;
        this.LIZIZ = chainNextCallback;
    }
}
