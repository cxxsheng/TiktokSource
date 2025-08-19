package X;

import com.ss.android.ugc.aweme.search.voice.constant.VosSignalEnum;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gWU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1173070gWU implements InterfaceC1173250gWm {
    @Override // X.InterfaceC1173250gWm
    public boolean LIZ(VosSignalEnum signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        int i = C1173060gWT.LIZ[signal.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return true;
        }
        return false;
    }
}
