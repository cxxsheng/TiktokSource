package X;

import com.ss.android.ugc.aweme.o.oseekbar.view.SeekBarState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1399010mOu implements InterfaceC1399040mOx {
    public final List<InterfaceC1399040mOx> LIZ = new ArrayList();

    @Override // X.InterfaceC1399040mOx
    public final void LIZ(SeekBarState.State oldState, SeekBarState.State newState, SeekBarState.Action action) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Iterator<InterfaceC1399040mOx> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(oldState, newState, action);
        }
    }
}
