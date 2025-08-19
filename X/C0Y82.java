package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

/* renamed from: X.0Y82, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0Y82 extends ScrollStateObserver {
    public final InterfaceC873680Y9b j;
    public final InterfaceC872110Y3a k;
    public int l = 0;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2541m = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(175));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(176));

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        return "SearchMultiVideoSubScrollObserver";
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final int LJIIJJI() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJ() {
        InterfaceC872110Y3a interfaceC872110Y3a = this.k;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final View LJIILJJIL() {
        InterfaceC873680Y9b interfaceC873680Y9b = this.j;
        if (interfaceC873680Y9b != null) {
            return interfaceC873680Y9b.LJJLIIIJLLLLLLLZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final View LJIILIIL() {
        Object obj;
        View viewLJJLIIIJLLLLLLLZ;
        View view;
        InterfaceC873680Y9b interfaceC873680Y9b = this.j;
        if (interfaceC873680Y9b instanceof SearchPlayer) {
            obj = (SearchPlayer) interfaceC873680Y9b;
        } else {
            obj = null;
        }
        if ((obj instanceof View) && (view = (View) obj) != null) {
            return view;
        }
        if (interfaceC873680Y9b == null || (viewLJJLIIIJLLLLLLLZ = interfaceC873680Y9b.LJJLIIIJLLLLLLLZ()) == null) {
            return null;
        }
        return C0YN2.LIZ(viewLJJLIIIJLLLLLLLZ);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final Rect getLocation() {
        View viewLJJLIIIJLLLLLLLZ;
        InterfaceC873680Y9b interfaceC873680Y9b = this.j;
        if (interfaceC873680Y9b != null && (viewLJJLIIIJLLLLLLLZ = interfaceC873680Y9b.LJJLIIIJLLLLLLLZ()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJJLIIIJLLLLLLLZ, (int[]) this.f2541m.getValue());
            ((Rect) this.n.getValue()).set(((int[]) this.f2541m.getValue())[0], ((int[]) this.f2541m.getValue())[1], ((int[]) this.f2541m.getValue())[0] + viewLJJLIIIJLLLLLLLZ.getWidth(), ((int[]) this.f2541m.getValue())[1] + viewLJJLIIIJLLLLLLLZ.getHeight());
        }
        return (Rect) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJLI(int i) {
        InterfaceC872110Y3a interfaceC872110Y3a = this.k;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJLJLLL(50L);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJI(int i) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        if (i == 0 && (interfaceC872110Y3a = this.k) != null) {
            interfaceC872110Y3a.LJLJLLL(0L);
        }
    }

    public C0Y82(InterfaceC873680Y9b interfaceC873680Y9b, InterfaceC872110Y3a interfaceC872110Y3a) {
        this.j = interfaceC873680Y9b;
        this.k = interfaceC872110Y3a;
    }
}
