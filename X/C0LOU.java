package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LOU, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0LOU extends C0LOB {
    public boolean b;
    public C0LOT c;

    public abstract ViewGroup LJIJJLI();

    public abstract C0LOT LJIL();

    public abstract C0LOW LJJ();

    public final void LJIJJ() {
        if (LJIILL().R90().isAwemeLiveMode(LJIILL().Iw().LJIJJ())) {
            return;
        }
        C0LOW c0lowLJJ = LJJ();
        Intrinsics.checkNotNullParameter(c0lowLJJ, "<this>");
        if (!(c0lowLJJ instanceof C0LOY)) {
        } else {
            throw null;
        }
    }

    public final void LJJI() {
        if (this.b) {
            return;
        }
        C0LOW c0lowLJJ = LJJ();
        if (c0lowLJJ instanceof C546330LOa) {
            LJJIFFI(((C546330LOa) c0lowLJJ).LIZ);
        } else if (!(c0lowLJJ instanceof C0LOY)) {
            LJJIFFI(LJIL());
        } else {
            c0lowLJJ.getClass();
            throw null;
        }
        this.b = true;
    }

    @Override // X.C0LOB
    public final void LJIILLIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (this.b) {
            LJIJJ();
        }
    }

    public final void LJJIFFI(C0LOT c0lot) {
        C546670LPi.LIZ("LoadBarComponent", String.valueOf(c0lot.getClass()));
        if (c0lot.b == null) {
            if (c0lot.a == null) {
                InterfaceC549570LaC interfaceC549570LaCLJIILL = LJIILL();
                Intrinsics.checkNotNull(interfaceC549570LaCLJIILL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl");
                ((UltraDetailFeedContextImpl) interfaceC549570LaCLJIILL).LJIJJ(c0lot);
            }
            ViewGroup viewGroupLJIJJLI = LJIJJLI();
            if (viewGroupLJIJJLI != null) {
                View view = NitaOptInflate.LIZIZ(c0lot.LJIJJ(), LJIILL().getActivity()).LIZ;
                Intrinsics.checkNotNull(view);
                viewGroupLJIJJLI.addView(view);
                c0lot.LJIJJLI(view);
            }
        }
        View view2 = c0lot.b;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        c0lot.LJIL();
        this.c = c0lot;
        ViewGroup viewGroupLJIJJLI2 = LJIJJLI();
        if (viewGroupLJIJJLI2 != null) {
            viewGroupLJIJJLI2.setVisibility(0);
        }
    }
}
