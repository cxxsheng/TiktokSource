package X;

import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1845980y1p extends C1845890y1g {
    @Override // X.C1845890y1g, X.InterfaceC1846000y1r
    public boolean LIZIZ(C1845920y1j tipContext) {
        Intrinsics.checkNotNullParameter(tipContext, "tipContext");
        return tipContext.LIZLLL instanceof C1845990y1q;
    }

    @Override // X.C1845890y1g
    public InterfaceC1846360y2R LJ(C1845920y1j tipContext) {
        Intrinsics.checkNotNullParameter(tipContext, "tipContext");
        ITipParams iTipParams = tipContext.LIZLLL;
        if (iTipParams instanceof C1845990y1q) {
            return ((C1845990y1q) iTipParams).LJI;
        }
        return super.LJ(tipContext);
    }
}
