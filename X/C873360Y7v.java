package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y7v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873360Y7v extends C873350Y7u {
    public final Lazy q;
    public final Lazy r;

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
    }

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final int LJIIJJI() {
        return this.f2538m;
    }

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJ() {
        InterfaceC872040Y2t interfaceC872040Y2t;
        InterfaceC872110Y3a interfaceC872110Y3a = this.l;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
        InterfaceC873680Y9b interfaceC873680Y9b = this.k;
        if ((interfaceC873680Y9b instanceof InterfaceC872040Y2t) && (interfaceC872040Y2t = (InterfaceC872040Y2t) interfaceC873680Y9b) != null) {
            interfaceC872040Y2t.wI();
        }
    }

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJIIJZLJL() {
        InterfaceC872040Y2t interfaceC872040Y2t;
        InterfaceC872110Y3a interfaceC872110Y3a = this.l;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
        InterfaceC873680Y9b interfaceC873680Y9b = this.k;
        if ((interfaceC873680Y9b instanceof InterfaceC872040Y2t) && (interfaceC872040Y2t = (InterfaceC872040Y2t) interfaceC873680Y9b) != null) {
            interfaceC872040Y2t.wI();
        }
    }

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        Aweme aweme = this.n;
        if (aweme != null && aweme.getAuthor() != null) {
            Aweme aweme2 = this.n;
            Intrinsics.checkNotNull(aweme2);
            User author = aweme2.getAuthor();
            Intrinsics.checkNotNull(author);
            return UserNameUtils.LIZIZ(author, "");
        }
        Aweme aweme3 = this.n;
        if (aweme3 != null && aweme3.getTitle() != null) {
            Aweme aweme4 = this.n;
            if (aweme4 == null) {
                return null;
            }
            return aweme4.getTitle();
        }
        return "SearchVideoScrollObserver";
    }

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final Rect getLocation() {
        View view = this.j;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, (int[]) this.q.getValue());
            ((Rect) this.r.getValue()).set(((int[]) this.q.getValue())[0], ((int[]) this.q.getValue())[1], ((int[]) this.q.getValue())[0] + view.getWidth(), ((int[]) this.q.getValue())[1] + view.getHeight());
        }
        return (Rect) this.r.getValue();
    }

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJLI(int i) {
        InterfaceC872110Y3a interfaceC872110Y3a = this.l;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJLJLLL(50L);
        }
    }

    @Override // X.C873350Y7u, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJI(int i) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        if (i == 0 && (interfaceC872110Y3a = this.l) != null) {
            interfaceC872110Y3a.LJLJLLL(0L);
        }
    }

    public C873360Y7v(View view, InterfaceC872040Y2t interfaceC872040Y2t, InterfaceC872110Y3a interfaceC872110Y3a) {
        super(view, interfaceC872040Y2t, interfaceC872110Y3a, 0);
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(185));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(186));
    }
}
