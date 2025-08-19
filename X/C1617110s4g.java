package X;

import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.revenue.room.RevPadOrientation;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617110s4g implements InterfaceC1630080sPb<PadOrientation, RevPadOrientation> {
    @Override // X.InterfaceC1630080sPb
    public final RevPadOrientation LIZ(PadOrientation padOrientation) {
        PadOrientation x = padOrientation;
        Intrinsics.checkNotNullParameter(x, "x");
        int i = C1617120s4h.LIZ[x.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return RevPadOrientation.LANDSCAPE;
            }
            throw new NoWhenBranchMatchedException();
        }
        return RevPadOrientation.PORTRAIT;
    }

    @Override // X.InterfaceC1630080sPb
    public final PadOrientation LIZIZ(RevPadOrientation revPadOrientation) {
        RevPadOrientation y = revPadOrientation;
        Intrinsics.checkNotNullParameter(y, "y");
        int i = C1617120s4h.LIZIZ[y.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return PadOrientation.LANDSCAPE;
            }
            throw new NoWhenBranchMatchedException();
        }
        return PadOrientation.PORTRAIT;
    }
}
