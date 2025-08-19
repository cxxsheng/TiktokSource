package X;

import android.graphics.Rect;
import android.view.View;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204291B8u implements C1B93 {
    public final C1B93 a;
    public String b;
    public final Rect c;
    public boolean d;

    @Override // X.C1B93
    public final View LJIJJLI() {
        return this.a.LJIJJLI();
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

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
        this.a.LLLIZZ(1);
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        return this.a.LLLLLZ();
    }

    public final boolean LIZIZ() {
        if (!Intrinsics.areEqual(this.b, this.a.LJJIJIIJI())) {
            this.b = this.a.LJJIJIIJI();
            this.d = false;
        }
        return this.d;
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        if (!Intrinsics.areEqual(this.b, this.a.LJJIJIIJI())) {
            this.b = this.a.LJJIJIIJI();
            this.d = false;
        }
        return this.b;
    }

    public final Rect LIZ() {
        int[] iArr = C848670XAw.LIZ;
        C848670XAw.LIZIZ(LJIJJLI(), this.c, false);
        Rect rect = this.c;
        C848670XAw.LIZ(rect, LJZI(), LJZ(), LJLLLL(), LJZL());
        return rect;
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.d = false;
        this.a.LJJZZI(contextState);
    }

    public C2204291B8u(C1B93 delegate, C02RI cardStateKeeper) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(cardStateKeeper, "cardStateKeeper");
        this.a = delegate;
        this.b = "";
        this.c = new Rect();
    }

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        this.d = true;
        this.a.LLZZLLIL(contextState, actionCallback);
    }
}
