package X;

import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rKX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588500rKX extends ViewModel implements InterfaceC1588550rKc {
    public final List<InterfaceC1588550rKc> a = new ArrayList();
    public boolean b;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.b = true;
        ((ArrayList) this.a).clear();
    }

    @Override // X.InterfaceC1588550rKc
    public final void Xd0() {
        if (this.b) {
            return;
        }
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC1588550rKc) it.next()).Xd0();
        }
    }

    @Override // X.InterfaceC1588550rKc
    public final void Y8(AbstractC1588420rKP messageModel) {
        Intrinsics.checkNotNullParameter(messageModel, "messageModel");
        if (this.b) {
            return;
        }
        Iterator<InterfaceC1588550rKc> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().Y8(messageModel);
        }
    }
}
