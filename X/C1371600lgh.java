package X;

import androidx.lifecycle.ViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lgh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371600lgh extends ViewModel {
    public C730400SeB a = new C730400SeB(null, 2047);

    public final void Yk1(Function1<? super C730400SeB, Unit> updateBlock) {
        Intrinsics.checkNotNullParameter(updateBlock, "updateBlock");
        updateBlock.invoke(this.a);
    }
}
