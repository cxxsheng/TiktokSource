package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C873350Y7u extends ScrollStateObserver {
    public final View j;
    public final InterfaceC873680Y9b k;
    public final InterfaceC872110Y3a l;

    /* renamed from: m, reason: collision with root package name */
    public int f2538m;
    public Aweme n;
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(177));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(178));

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
    public void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public int LJIIJJI() {
        return this.f2538m;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final View LJIILIIL() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public void LJIJ() {
        InterfaceC872110Y3a interfaceC872110Y3a = this.l;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public void LJJIIJZLJL() {
        InterfaceC872110Y3a interfaceC872110Y3a = this.l;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public String LJIIL() {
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

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public Rect getLocation() {
        View view = this.j;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, (int[]) this.o.getValue());
            ((Rect) this.p.getValue()).set(((int[]) this.o.getValue())[0], ((int[]) this.o.getValue())[1], ((int[]) this.o.getValue())[0] + view.getWidth(), ((int[]) this.o.getValue())[1] + view.getHeight());
        }
        return (Rect) this.p.getValue();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public void LJIJJLI(int i) {
        InterfaceC872110Y3a interfaceC872110Y3a = this.l;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJLJLLL(50L);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public void LJJI(int i) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        if (i == 0 && (interfaceC872110Y3a = this.l) != null) {
            interfaceC872110Y3a.LJLJLLL(0L);
        }
    }

    public C873350Y7u(View view, InterfaceC872040Y2t interfaceC872040Y2t, InterfaceC872110Y3a interfaceC872110Y3a, int i) {
        this.j = view;
        this.k = interfaceC872040Y2t;
        this.l = interfaceC872110Y3a;
        this.f2538m = i;
    }
}
