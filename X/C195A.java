package X;

import Y.AObjectS181S0100000_44;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.event.AdCardClose;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.195A, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C195A extends AnonymousClass1957 {
    public final AObjectS181S0100000_44 A;
    public boolean w;
    public boolean x;
    public final AObjectS181S0100000_44 y;
    public final AObjectS181S0100000_44 z;

    @Override // X.AnonymousClass1956
    public final String LIZJ() {
        return "top_page";
    }

    @Override // X.AnonymousClass1957, X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AnonymousClass1956
    public final void LJFF() {
        Fragment fragment;
        super.LJFF();
        C195J c195j = this.e;
        if (c195j != null && (fragment = this.d) != null) {
            c195j.p.observe(fragment, this.y, false);
            this.e.q.observe(this.d, this.z, false);
            this.e.r.observe(this.d, this.A, false);
        }
    }

    @Override // X.AnonymousClass1956, X.C195Y
    public final void release() {
        super.release();
        C195J c195j = this.e;
        if (c195j != null) {
            c195j.p.removeObserver(this.y);
            this.e.q.removeObserver(this.z);
            this.e.r.removeObserver(this.A);
        }
    }

    @Override // X.AnonymousClass1956
    public final void LJIIJ() {
        String strLIZJ;
        long jLJIILIIL;
        LJ("top page show");
        if (!this.x) {
            return;
        }
        this.x = false;
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        if (adCardDependManager.LIZ() != null) {
            strLIZJ = adCardDependManager.LIZ().LIZJ(this.b);
            jLJIILIIL = adCardDependManager.LIZ().LJIILIIL(this.b);
        } else {
            strLIZJ = "";
            jLJIILIIL = 0;
        }
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "othershow";
        anonymousClass1922.LIZJ = "coupon";
        anonymousClass1922.LIZJ(this.b);
        anonymousClass1922.LIZIZ(strLIZJ);
        anonymousClass1922.LJIIIIZZ = jLJIILIIL;
        LJIIL(anonymousClass1922.LIZLLL());
        AnonymousClass1957.LJIILL(0, "show_result", "coupon", this.b, 0, null);
    }

    @Subscribe
    public void onEvent(AdCardClose adCardClose) {
        LJ("top page committed");
        this.w = false;
        C195J c195j = this.e;
        if (c195j != null) {
            c195j.o.postValue(Boolean.FALSE);
        }
    }

    @Override // X.AnonymousClass1956, X.C195Y
    public final void LIZ(Boolean bool) {
        String strLIZJ;
        long jLJIILIIL;
        LJ("top page close");
        this.x = false;
        this.g = false;
        this.c.loadUrl("javascript:window.creative_dismissModal()");
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        if (adCardDependManager.LIZ() != null) {
            strLIZJ = adCardDependManager.LIZ().LIZJ(this.b);
            jLJIILIIL = adCardDependManager.LIZ().LJIILIIL(this.b);
        } else {
            strLIZJ = "";
            jLJIILIIL = 0;
        }
        if (this.w) {
            AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
            anonymousClass1922.LIZIZ = "close";
            anonymousClass1922.LIZJ = "coupon";
            anonymousClass1922.LIZJ(this.b);
            anonymousClass1922.LIZIZ(strLIZJ);
            anonymousClass1922.LJIIIIZZ = jLJIILIIL;
            LJIIL(anonymousClass1922.LIZLLL());
        }
    }

    @Override // X.AnonymousClass1956
    public final void LJIIJJI(String showFailReason) {
        String strLIZJ;
        long jLJIILIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("top page show fail: ");
        sb.append(showFailReason);
        LJ(StringBuilderCache.release(sb));
        AnonymousClass1957.LJIILL(1, "show_result", "coupon", this.b, !this.x ? 1 : 0, showFailReason);
        if (!this.x) {
            return;
        }
        this.x = false;
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        if (adCardDependManager.LIZ() != null) {
            strLIZJ = adCardDependManager.LIZ().LIZJ(this.b);
            jLJIILIIL = adCardDependManager.LIZ().LJIILIIL(this.b);
        } else {
            strLIZJ = "";
            jLJIILIIL = 0;
        }
        AnonymousClass1922 anonymousClass1922 = new AnonymousClass1922();
        anonymousClass1922.LIZIZ = "othershow_fail";
        anonymousClass1922.LIZJ = "coupon";
        Intrinsics.checkNotNullParameter(showFailReason, "showFailReason");
        anonymousClass1922.LIZLLL = showFailReason;
        anonymousClass1922.LIZJ(this.b);
        anonymousClass1922.LIZIZ(strLIZJ);
        anonymousClass1922.LJIIIIZZ = jLJIILIIL;
        LJIIL(anonymousClass1922.LIZLLL());
    }

    public C195A(Context context, Aweme aweme, C195K c195k) {
        super(context, aweme, c195k);
        this.w = true;
        this.y = new AObjectS181S0100000_44(this, 169);
        this.z = new AObjectS181S0100000_44(this, 172);
        this.A = new AObjectS181S0100000_44(this, 175);
        this.v = R.drawable.__res_0x7f083237;
    }
}
