package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.poi.anchor.v2.category.CategoryEventHelperV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.169E, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C169E implements AnonymousClass1689<C16A6> {
    public final ViewGroup a;
    public final CategoryEventHelperV2 b;
    public final C169R c;

    @Override // X.AnonymousClass1689
    public final void reset() {
        this.c.LIZ();
    }

    @Override // X.AnonymousClass1689
    public final void LIZIZ(AnonymousClass1688 anonymousClass1688) {
        C16A6 state = (C16A6) anonymousClass1688;
        Intrinsics.checkNotNullParameter(state, "state");
        this.c.LIZIZ(state.LIZIZ);
    }

    public C169E(ViewGroup origin, C169B anchor, C207709169o vm, CategoryEventHelperV2 et) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(et, "et");
        this.a = origin;
        this.b = et;
        origin.getContext();
        this.c = new C169R(this, anchor, vm, et);
    }
}
