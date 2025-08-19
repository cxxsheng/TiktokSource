package X;

import com.ss.android.ugc.aweme.pythia.PythiaPerfLevel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cTW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017470cTW {
    public static final ArrayList<InterfaceC1017490cTY> LIZ = new ArrayList<>();
    public static final C1017480cTX LIZIZ = new C137I() { // from class: X.0cTX
        @Override // X.C137I
        public final void LIZIZ(C987680bhT profile) {
            Intrinsics.checkNotNullParameter(profile, "profile");
            Iterator<InterfaceC1017490cTY> it = C1017470cTW.LIZ.iterator();
            while (it.hasNext()) {
                it.next().onUpdate(profile.LIZ.LIZ());
            }
        }
    };

    public static float LIZ(PythiaPerfLevel level) {
        InterfaceC1013140cMX interfaceC1013140cMX;
        InterfaceC1013140cMX interfaceC1013140cMX2;
        InterfaceC1013140cMX interfaceC1013140cMX3;
        Intrinsics.checkNotNullParameter(level, "level");
        int i = C1017450cTU.LIZ[level.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
                    if (interfaceC1279060jHRLIZ != null && (interfaceC1013140cMX3 = ((C987680bhT) interfaceC1279060jHRLIZ).LIZ) != null) {
                        return interfaceC1013140cMX3.LIZ();
                    }
                    return -1.0f;
                }
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC1279060jHR interfaceC1279060jHRLIZ2 = AnonymousClass1373.LIZ();
            if (interfaceC1279060jHRLIZ2 != null && (interfaceC1013140cMX2 = ((C987680bhT) interfaceC1279060jHRLIZ2).LIZ) != null) {
                return interfaceC1013140cMX2.LIZIZ();
            }
            return -1.0f;
        }
        InterfaceC1279060jHR interfaceC1279060jHRLIZ3 = AnonymousClass1373.LIZ();
        if (interfaceC1279060jHRLIZ3 != null && (interfaceC1013140cMX = ((C987680bhT) interfaceC1279060jHRLIZ3).LIZ) != null) {
            return interfaceC1013140cMX.LIZJ();
        }
        return -1.0f;
    }
}
