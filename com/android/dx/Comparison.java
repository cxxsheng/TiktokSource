package com.android.dx;

import X.C2374451HqS;
import X.C2374471HqU;
import X.InterfaceC2373251HoW;

/* loaded from: classes49.dex */
public enum Comparison {
    LT { // from class: com.android.dx.Comparison.1
        @Override // com.android.dx.Comparison
        public C2374471HqU rop(InterfaceC2373251HoW interfaceC2373251HoW) {
            return C2374451HqS.LIZ(interfaceC2373251HoW, C2374451HqS.LJIJJ, null, C2374451HqS.LJJIIJ, null);
        }
    },
    LE { // from class: com.android.dx.Comparison.2
        @Override // com.android.dx.Comparison
        public C2374471HqU rop(InterfaceC2373251HoW interfaceC2373251HoW) {
            return C2374451HqS.LIZ(interfaceC2373251HoW, C2374451HqS.LJIL, null, C2374451HqS.LJJIIZ, null);
        }
    },
    EQ { // from class: com.android.dx.Comparison.3
        @Override // com.android.dx.Comparison
        public C2374471HqU rop(InterfaceC2373251HoW interfaceC2373251HoW) {
            return C2374451HqS.LIZ(interfaceC2373251HoW, C2374451HqS.LJIJ, C2374451HqS.LJJI, C2374451HqS.LJJII, C2374451HqS.LJJIJ);
        }
    },
    GE { // from class: com.android.dx.Comparison.4
        @Override // com.android.dx.Comparison
        public C2374471HqU rop(InterfaceC2373251HoW interfaceC2373251HoW) {
            return C2374451HqS.LIZ(interfaceC2373251HoW, C2374451HqS.LJIJJLI, null, C2374451HqS.LJJIIJZLJL, null);
        }
    },
    GT { // from class: com.android.dx.Comparison.5
        @Override // com.android.dx.Comparison
        public C2374471HqU rop(InterfaceC2373251HoW interfaceC2373251HoW) {
            return C2374451HqS.LIZ(interfaceC2373251HoW, C2374451HqS.LJJ, null, C2374451HqS.LJJIIZI, null);
        }
    },
    NE { // from class: com.android.dx.Comparison.6
        @Override // com.android.dx.Comparison
        public C2374471HqU rop(InterfaceC2373251HoW interfaceC2373251HoW) {
            return C2374451HqS.LIZ(interfaceC2373251HoW, C2374451HqS.LJIJI, C2374451HqS.LJJIFFI, C2374451HqS.LJJIII, C2374451HqS.LJJIJIIJI);
        }
    };

    Comparison() {
        throw null;
    }

    public abstract C2374471HqU rop(InterfaceC2373251HoW interfaceC2373251HoW);

    Comparison(AnonymousClass1 anonymousClass1) {
    }
}
