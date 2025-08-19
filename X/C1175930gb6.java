package X;

import com.ss.android.ugc.aweme.discover.absettings.SearchFilterUseViewModelAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gb6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175930gb6 {
    public static boolean LIZ;
    public static int LIZIZ;
    public static InterfaceC1176170gbU LIZJ;

    public static boolean LIZ() {
        if (LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(int i) {
        InterfaceC1176170gbU interfaceC1176170gbU;
        if (!SearchFilterUseViewModelAB.LIZ()) {
            int i2 = LIZIZ;
            LIZIZ = i;
            if (i2 != i && (interfaceC1176170gbU = LIZJ) != null) {
                interfaceC1176170gbU.LIZ(i);
                return;
            }
            return;
        }
        LIZIZ = i;
    }

    public static void LIZJ(int i, C782370Ufo filterNewStyleViewModel) {
        Intrinsics.checkNotNullParameter(filterNewStyleViewModel, "filterNewStyleViewModel");
        int i2 = LIZIZ;
        LIZIZ(i);
        if (i2 != i) {
            filterNewStyleViewModel.a.setValue(Boolean.valueOf(LIZ()));
        }
    }
}
