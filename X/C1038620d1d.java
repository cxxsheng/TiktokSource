package X;

import X.InterfaceC374110Ees;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1038620d1d<S extends InterfaceC374110Ees> extends StateViewModel<S> {
    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final boolean Zk1() {
        return !C1038630d1e.LIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1038620d1d(S s) {
        super(s);
        Intrinsics.checkNotNullParameter(s, "s");
    }
}
