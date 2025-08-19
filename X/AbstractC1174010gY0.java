package X;

import com.ss.android.ugc.aweme.search.vos.constant.VosSignalEnum;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gY0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1174010gY0 implements InterfaceC1174050gY4 {
    @Override // X.InterfaceC1174050gY4
    public boolean LIZ(VosSignalEnum signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        int i = C1173930gXs.LIZ[signal.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return true;
        }
        return false;
    }
}
