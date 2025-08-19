package X;

import com.bytedance.ies.popviewmanager.PopViewState;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XcF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856600XcF {
    public volatile PopViewState LIZ;
    public volatile String LIZIZ;
    public volatile String LIZJ;
    public volatile Function4<? super String, ? super PopViewState, ? super PopViewState, ? super Boolean, Unit> LIZLLL;
    public volatile boolean LJ;
    public final CopyOnWriteArraySet<Function4<String, PopViewState, PopViewState, Boolean, Unit>> LJFF;

    public final void LIZIZ() {
        LJI(PopViewState.ON_DISMISSED);
    }

    public final void LIZJ() {
        LJI(PopViewState.ON_FAILED);
    }

    public final void LIZLLL() {
        LJI(PopViewState.ON_IGNORED);
    }

    public final void LJ() {
        LJI(PopViewState.ON_SHOWED);
    }

    public final synchronized void LIZ(Function4<? super String, ? super PopViewState, ? super PopViewState, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJFF.add(callback);
    }

    public final synchronized void LJFF(Function4<? super String, ? super PopViewState, ? super PopViewState, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJFF.remove(callback);
    }

    public C856600XcF(PopViewState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LJFF = new CopyOnWriteArraySet<>();
    }

    public final synchronized void LJI(PopViewState popViewState) {
        PopViewState popViewState2 = this.LIZ;
        if (popViewState2 != popViewState) {
            this.LIZ = popViewState;
            if (popViewState != PopViewState.ON_PENDING) {
                Iterator<Function4<String, PopViewState, PopViewState, Boolean, Unit>> it = this.LJFF.iterator();
                while (it.hasNext()) {
                    it.next().invoke(this.LIZIZ, popViewState2, popViewState, Boolean.valueOf(this.LJ));
                }
                Function4<? super String, ? super PopViewState, ? super PopViewState, ? super Boolean, Unit> function4 = this.LIZLLL;
                if (function4 != null) {
                    function4.invoke(this.LIZIZ, popViewState2, popViewState, Boolean.valueOf(this.LJ));
                }
            }
        }
    }
}
