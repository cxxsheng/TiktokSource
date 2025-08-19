package X;

import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.flowfeed.utils.u;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Y5z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C872880Y5z implements C0Y6K, u, WeakHandler.IHandler {
    public final C0Y66 a;
    public Aweme b;
    public final a0 c;
    public String d;
    public String e;
    public boolean f;
    public final WeakHandler g;
    public final C0Y63 h = new Runnable() { // from class: X.0Y63
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            Aweme aweme = this.a.b;
            if ((aweme == null || aweme.getAuthor() == null || !TextUtils.equals(this.a.b.getAuthor().getUid(), AccountProxyService.userService().getCurUserId())) && this.a.a.isActive()) {
                this.a.a.N();
            }
        }
    };
    public final C0Y64 i = new ScrollStateObserver() { // from class: X.0Y64
        @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
        public final void LJ() {
            this.j.LJ();
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
        public final void LJIJ() {
            this.j.LJII();
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
        public final Rect getLocation() {
            return this.j.a.getLocation();
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
        public final String LJIIL() {
            Aweme aweme = this.j.b;
            if (aweme != null && aweme.getAuthor() != null) {
                return this.j.b.getAuthor().getNickname();
            }
            return "";
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
        public final void LJIJJLI(int i) {
            this.j.LJIIJ(i);
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
        public final void LJJI(int i) {
            this.j.LJIIJJI(i);
        }
    };
    public boolean j = false;

    @Override // X.C0Y6K
    public final void LIZIZ() {
        this.j = true;
    }

    public /* synthetic */ void LJIIJJI(int i) {
    }

    public void handleMsg(Message message) {
    }

    @Override // X.C0Y6K
    public void onResume() {
        this.f = false;
    }

    @Override // X.C0Y6K
    public final boolean LIZJ() {
        return this.j;
    }

    public void LJII() {
        QmiHandler.removeCallbacks2(this.g, this.h);
    }

    public void LJ() {
        p pVarLJFF;
        if (this.b != null && (pVarLJFF = LJFF()) != null) {
            pVarLJFF.LJIIIIZZ(this.d);
        }
    }

    @Override // X.C0Y6K
    public void onAttach() {
        this.c.LJIJI(this.i);
        LJFF();
    }

    public final boolean LJI() {
        p pVarLJFF;
        if (this.b == null || (pVarLJFF = LJFF()) == null || !pVarLJFF.LIZJ.LIZ(ViewCompat.MEASURED_STATE_TOO_SMALL)) {
            return false;
        }
        return true;
    }

    public final void LJIIL() {
        if (this.b != null) {
            q.a.LIZ.LJ(p.LIZ(this.a.Y().getIdentifier(), this.b.getAid()));
        }
    }

    @Override // X.C0Y6K
    public void onPause() {
        p pVarLJFF;
        this.f = true;
        if (!LJI() && this.b != null && (pVarLJFF = LJFF()) != null) {
            pVarLJFF.LJIIJ(this.d);
        }
    }

    @Override // X.C0Y6K
    public void onDetach() {
        p pVarLJFF;
        this.c.LJIJJ(this.i);
        if (this.b != null && (pVarLJFF = LJFF()) != null) {
            pVarLJFF.LJIIJ(this.d);
        }
        this.c.LJIJJ(this.i);
        QmiHandler.removeCallbacksAndMessages2(this.g, null);
    }

    public final p LJFF() {
        C0Y1C c0y1c;
        p pVarLIZJ;
        if (this.b == null || (pVarLIZJ = q.a.LIZ.LIZJ(p.LIZ(this.a.Y().getIdentifier(), this.b.getAid()))) == null) {
            if (this.b == null) {
                return null;
            }
            if (this.a.getMode().LIZ(1)) {
                c0y1c = new C0Y1C(1);
            } else {
                c0y1c = new C0Y1C(16);
            }
            String strLIZ = p.LIZ(this.a.Y().getIdentifier(), this.b.getAid());
            p pVar = new p(this.b, c0y1c, strLIZ);
            q.a.LIZ.LIZLLL(pVar, strLIZ);
            return pVar;
        }
        return pVarLIZJ;
    }

    public final void LJIILIIL(long j) {
        if (this.a.getMode().LIZ(1)) {
            this.g.postDelayed(this.h, j);
        }
    }

    public void LJIIJ(int i) {
        p pVarLJFF;
        Aweme aweme = this.b;
        if (aweme != null && aweme.getAuthor() != null && this.b.getAuthor().isLive()) {
            User author = this.b.getAuthor();
            C930890aDs.LJI(this.a.getContext(), author.getRequestId(), author.getUid(), author.roomId, "homepage_follow");
        }
        if (this.b != null && (pVarLJFF = LJFF()) != null) {
            pVarLJFF.LJIIIIZZ(this.d);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Y63] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Y64] */
    public C872880Y5z(C0Y66 c0y66, a0 a0Var) {
        this.a = c0y66;
        this.c = a0Var;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "BaseForwardPresenter_<init>_mHandler");
        this.g = weakHandler;
    }

    @Override // X.C0Y6K
    public void LIZ(Aweme aweme, String str, String str2) {
        this.b = aweme;
        this.d = str;
        this.e = str2;
        LJFF();
    }
}
