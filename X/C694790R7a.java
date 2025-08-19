package X;

import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694790R7a {
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0S2a] */
    public static final C718970S2a LIZ(final InterfaceC718980S2b interfaceC718980S2b, final InterfaceC713140RrR getter) {
        Intrinsics.checkNotNullParameter(interfaceC718980S2b, "<this>");
        Intrinsics.checkNotNullParameter(getter, "getter");
        return new C0R74() { // from class: X.0S2a
            @Override // X.C0R74
            public final InterfaceC713140RrR LIZIZ() {
                return getter;
            }

            @Override // X.C0R74
            public final float LIZ(FilterBean filterBean) {
                Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                return C0S6L.LIZIZ(filterBean, getter);
            }

            @Override // X.C0R74
            public final float LIZJ(FilterBean filterBean) {
                Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                return C0S6L.LJI(filterBean, interfaceC718980S2b.LIZIZ(filterBean, getter), getter);
            }

            @Override // X.C0R74
            public final void LIZLLL(FilterBean filterBean, float f) {
                Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                interfaceC718980S2b.LIZ(filterBean, C0S6L.LJ(filterBean, f, getter));
            }
        };
    }
}
