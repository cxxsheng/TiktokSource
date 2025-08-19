package com.bytedance.android.gamecp.business.gamedetail.page;

import X.AbstractC19658911p2;
import X.C19619511ig;
import X.C19634211l3;
import X.C19660911pM;
import X.C19661311pQ;
import X.C19664911q0;
import X.C19672811rH;
import X.C19674411rX;
import X.InterfaceC19618211iT;
import X.InterfaceC19675511ri;
import X.InterfaceC673990QPa;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.sve_core.PureViewImplDelegate;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.ALambdaS645S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PageBuilder<P extends InterfaceC673990QPa> {
    public C19674411rX<C19661311pQ> LIZ;
    public C19661311pQ LIZIZ;
    public Function2<? super C19661311pQ, ?, C19661311pQ> LIZJ;
    public C19672811rH<C19619511ig> LIZLLL;
    public C19619511ig LJ;
    public AbstractC19658911p2 LJFF;
    public C19660911pM LJI;
    public C19664911q0 LJII;
    public final List<WidgetEffect> LJIIIIZZ = new ArrayList();
    public Function1<? super InterfaceC19675511ri, ? extends InterfaceC19618211iT> LJIIIZ;

    public final PureWidget<P> LIZLLL() {
        AbstractC19658911p2 abstractC19658911p2;
        C19674411rX<C19661311pQ> c19674411rX = this.LIZ;
        C19661311pQ c19661311pQ = this.LIZIZ;
        if (c19674411rX == null) {
            return null;
        }
        C19660911pM c19660911pM = this.LJI;
        if (c19660911pM != null && (abstractC19658911p2 = this.LJFF) != null) {
            abstractC19658911p2.LJIIJ = c19660911pM;
        }
        C19660911pM c19660911pM2 = this.LJI;
        if (c19660911pM2 != null) {
            c19660911pM2.LJFF = this.LJII;
        }
        AbstractC19658911p2 abstractC19658911p22 = this.LJFF;
        if (abstractC19658911p22 == null) {
            return null;
        }
        return (PureWidget<P>) abstractC19658911p22.LIZIZ(this.LJII, null, null, new ALambdaS262S0300000_39((PageBuilder) this, c19661311pQ, (C19661311pQ) c19674411rX, (C19674411rX<C19661311pQ>) 10));
    }

    public final void LIZ(C19660911pM factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.LJI = factory;
    }

    public final void LJI(C19664911q0 style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.LJII = style;
    }

    public static void LIZIZ(PageBuilder pageBuilder) {
        C19634211l3 constant = C19634211l3.LIZIZ;
        Intrinsics.checkNotNullParameter(constant, "constant");
        pageBuilder.LIZLLL = constant;
        pageBuilder.LJ = null;
    }

    public final void LIZJ(WidgetEffect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        ((ArrayList) this.LJIIIIZZ).add(effect);
    }

    public final void LJFF(Fragment fragment) {
        PureWidget<P> pureWidgetLIZIZ;
        AbstractC19658911p2 abstractC19658911p2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C19674411rX<C19661311pQ> c19674411rX = this.LIZ;
        C19661311pQ c19661311pQ = this.LIZIZ;
        if (c19674411rX == null) {
            return;
        }
        C19660911pM c19660911pM = this.LJI;
        if (c19660911pM != null && (abstractC19658911p2 = this.LJFF) != null) {
            abstractC19658911p2.LJIIJ = c19660911pM;
        }
        C19660911pM c19660911pM2 = this.LJI;
        if (c19660911pM2 != null) {
            c19660911pM2.LJFF = this.LJII;
        }
        AbstractC19658911p2 abstractC19658911p22 = this.LJFF;
        if (abstractC19658911p22 != null && (pureWidgetLIZIZ = abstractC19658911p22.LIZIZ(this.LJII, null, null, null)) != 0) {
            pureWidgetLIZIZ.b.LIZIZ(null, fragment, Integer.valueOf(R.id.izz));
            C19672811rH<C19619511ig> c19672811rH = this.LIZLLL;
            if (c19672811rH != null) {
                C19619511ig c19619511ig = this.LJ;
                if (c19619511ig != null) {
                    PureViewImplDelegate pureViewImplDelegate = pureWidgetLIZIZ.b;
                    ((ArrayList) pureViewImplDelegate.h).add(c19672811rH);
                    pureViewImplDelegate.LIZJ().bl1(c19672811rH, c19619511ig);
                }
                if (c19661311pQ != null) {
                    Function2<? super C19661311pQ, ?, C19661311pQ> function2 = this.LIZJ;
                    if (function2 != null) {
                        Intrinsics.checkNotNull(function2);
                        pureWidgetLIZIZ.Ig(c19674411rX, function2, c19661311pQ);
                    } else {
                        pureWidgetLIZIZ.bindState(c19674411rX, c19661311pQ);
                    }
                }
                Iterator it = ((ArrayList) this.LJIIIIZZ).iterator();
                while (it.hasNext()) {
                    pureWidgetLIZIZ.a1((WidgetEffect) it.next(), AFLambdaS397S0000000_39.get$arr$(187));
                }
                pureWidgetLIZIZ.Jg(c19674411rX, c19672811rH, this.LJIIIZ, new ALambdaS645S0200000_39(pureWidgetLIZIZ, this, 2));
            }
        }
    }

    public static void LJ(PageBuilder pageBuilder, AbstractC19658911p2 page) {
        Intrinsics.checkNotNullParameter(page, "page");
        pageBuilder.LJFF = page;
        pageBuilder.LJIIIZ = pageBuilder.LJIIIZ;
    }
}
