package X;

import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0trZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685860trZ extends AbstractC1685710trK implements InterfaceC1684290tp2 {
    public boolean d;
    public final List<InterfaceC1685910tre> e;
    public InterfaceC1685920trf f;

    @Override // X.InterfaceC1684290tp2
    public final boolean isFullScreen() {
        return this.d;
    }

    @Override // X.AbstractC1685710trK, X.InterfaceC1685690trI
    public final void LJJIIZ() {
        this.f = null;
        ((ArrayList) this.e).clear();
    }

    @Override // X.AbstractC1685710trK, X.InterfaceC1685690trI
    public final void LJJLJLI() {
        super.LJJLJLI();
        LJJIIZ();
        this.d = false;
    }

    @Override // X.InterfaceC1684290tp2
    public final void exitFullScreen() {
        if (!this.d) {
            return;
        }
        this.d = false;
        InterfaceC1685920trf interfaceC1685920trf = this.f;
        if (interfaceC1685920trf != null) {
            interfaceC1685920trf.LJJIJLIJ();
        }
    }

    @Override // X.InterfaceC1684290tp2
    public final void LJJLIIIJ() {
        int i;
        if (this.d) {
            return;
        }
        this.d = true;
        int[] screenSize = ScreenUtils.getScreenSize();
        int i2 = 0;
        if (screenSize != null) {
            i = screenSize[0];
            i2 = screenSize[1];
        } else {
            i = 0;
        }
        C1683440tnf c1683440tnf = new C1683440tnf(Math.min(i, i2), Math.max(i, i2));
        InterfaceC1685920trf interfaceC1685920trf = this.f;
        if (interfaceC1685920trf != null) {
            interfaceC1685920trf.m(c1683440tnf);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1685860trZ(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.e = new ArrayList();
    }

    @Override // X.InterfaceC1684290tp2
    public final void LJJZZIII(InterfaceC1685910tre listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.e).contains(listener)) {
            return;
        }
        ((ArrayList) this.e).add(listener);
    }

    public final void LLJJ(Function1<? super InterfaceC1685910tre, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            action.invoke(it.next());
        }
    }
}
