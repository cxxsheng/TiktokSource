package X;

import android.view.View;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204501B9p implements C1B93 {
    public final InterfaceC2204511B9q a;

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        return false;
    }

    @Override // X.C1B93
    public final boolean LJJIII() {
        return this.a.LJJIII();
    }

    @Override // X.C1B93
    public final float LJLLLL() {
        return this.a.LJLLLL();
    }

    @Override // X.C1B93
    public final float LJZ() {
        return this.a.LJZ();
    }

    @Override // X.C1B93
    public final float LJZI() {
        return this.a.LJZI();
    }

    @Override // X.C1B93
    public final float LJZL() {
        return this.a.LJZL();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // X.C1B93
    public final View LJIJJLI() {
        View viewLJIJJLI = this.a.LJIJJLI();
        Intrinsics.checkNotNullExpressionValue(viewLJIJJLI, "getFocusableView(...)");
        return viewLJIJJLI;
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        String strLJJIJIIJI = this.a.LJJIJIIJI();
        Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI, "getFocusItemKey(...)");
        return strLJJIJIIJI;
    }

    public C2204501B9p(InterfaceC2204511B9q javaAdaptee) {
        Intrinsics.checkNotNullParameter(javaAdaptee, "javaAdaptee");
        this.a = javaAdaptee;
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.a.LIZ();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C2204501B9p) && Intrinsics.areEqual(this.a, ((C2204501B9p) obj).a)) {
            return true;
        }
        return false;
    }

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        this.a.LIZIZ();
    }
}
