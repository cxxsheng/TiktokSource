package X;

import com.bytedance.locallife.poi.newdetail.widget.seekbar.SeekBarState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HTu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2362631HTu implements C1HU1 {
    public final List<C1HU1> LIZ = new ArrayList();

    @Override // X.C1HU1
    public final void LIZ(SeekBarState.State oldState, SeekBarState.State newState, SeekBarState.Action action) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Iterator<C1HU1> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(oldState, newState, action);
        }
    }
}
