package X;

import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B84, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B84 {
    public static final int LIZ(AbstractC2204171B8i abstractC2204171B8i) {
        boolean z;
        Intrinsics.checkNotNullParameter(abstractC2204171B8i, "<this>");
        int i = abstractC2204171B8i.getPageContext().getArguments().LIZ.LIZ.LIZ.LIZ;
        C2CardContext cardContext = abstractC2204171B8i.getCardContext();
        if (!cardContext.b.LJJIL() && !(cardContext.b instanceof C0MES)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            return DuxWindowAdaptManager.LJI(null).LIZJ - (ExtKt.LJ(i) * 2);
        }
        if (abstractC2204171B8i.getPageContext().getArguments().LIZ.LIZ.LIZIZ) {
            Lazy lazy = DCPadHelper.LIZ;
            return DCPadHelper.LIZIZ(ExtKt.LJ(i), abstractC2204171B8i.getPageContext().getContext());
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        int iFloor = (int) Math.floor((DuxWindowAdaptManager.LJI(null).LIZJ - (ExtKt.LJ(i) * 3)) / 2.0f);
        C2007507mw c2007507mw = (C2007507mw) abstractC2204171B8i.getPageContext().LJII(C2007507mw.class);
        if (c2007507mw != null) {
            Integer numValueOf = Integer.valueOf(c2007507mw.LIZ);
            if (numValueOf.intValue() > 0) {
                return numValueOf.intValue() / 2;
            }
            return iFloor;
        }
        return iFloor;
    }
}
