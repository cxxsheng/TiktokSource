package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MA8, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MA8 {
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0MA7] */
    public static C0MA7 LIZ(C568050M9o mediaSelectViewModel) {
        Intrinsics.checkNotNullParameter(mediaSelectViewModel, "mediaSelectViewModel");
        return new C0MAG<InterfaceC568000M9j>(mediaSelectViewModel.LJI, new ALambdaS897S0100000_13(mediaSelectViewModel, (InterfaceC568100M9t<InterfaceC568000M9j, ?>) 27)) { // from class: X.0MA7
            public static final /* synthetic */ int LIZLLL = 0;
            public final InterfaceC568420MAz<InterfaceC568000M9j> LIZ;
            public final C0MAV<InterfaceC568000M9j> LIZIZ;
            public final Function1<InterfaceC546960LQl, InterfaceC567960M9f<InterfaceC568000M9j>> LIZJ;

            @Override // X.C0MAG
            public final InterfaceC568420MAz<InterfaceC568000M9j> LIZ() {
                return this.LIZ;
            }

            @Override // X.C0MAG
            public final C0MAV<InterfaceC568000M9j> LIZJ() {
                return this.LIZIZ;
            }

            @Override // X.C0MAG
            public final InterfaceC567960M9f<InterfaceC568000M9j> LIZIZ(InterfaceC546960LQl categoryType) {
                Intrinsics.checkNotNullParameter(categoryType, "categoryType");
                return this.LIZJ.invoke(categoryType);
            }

            {
                C0MA0 c0ma0 = new C0MA0();
                Intrinsics.checkNotNullParameter(mediaSelectListViewModelProvider, "mediaSelectListViewModelProvider");
                this.LIZ = interfaceC568420MAz;
                this.LIZIZ = c0ma0;
                this.LIZJ = mediaSelectListViewModelProvider;
            }
        };
    }
}
