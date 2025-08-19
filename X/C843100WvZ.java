package X;

import Y.AObjectS158S0100000_20;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WvZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843100WvZ extends AbstractC843130Wvc {
    public DuxTextView e;
    public DuxTextView f;
    public long g;
    public final AObjectS158S0100000_20 h;
    public final AObjectS158S0100000_20 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C843100WvZ(C843180Wvh config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.g = -1L;
        this.h = new AObjectS158S0100000_20(this, 10);
        this.i = new AObjectS158S0100000_20(this, 11);
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.player.seekbar.presenter.BaseEPSeekbarPresenter
    public final void U(InterfaceC843090WvY interfaceC843090WvY) {
        long jDuration;
        boolean zIsDebug;
        Throwable th;
        C843040WvT c843040WvTT;
        C843040WvT c843040WvTT2;
        C843040WvT c843040WvTT3;
        C843040WvT c843040WvTT4;
        C09B9<C842350WuM> c09b9;
        C09B9<C842350WuM> c09b92;
        C09B9<C843060WvV> c09b93;
        C09B9<C843060WvV> c09b94;
        this.d.getClass();
        if (interfaceC843090WvY != null) {
            jDuration = interfaceC843090WvY.duration();
        } else {
            jDuration = -1;
        }
        this.g = jDuration;
        try {
            this.e = (DuxTextView) getQuery().find(R.id.ff4).view();
            this.f = (DuxTextView) getQuery().find(R.id.ff__res_0x7f0a27ad).view();
            DuxTextView duxTextView = this.e;
            if (duxTextView != null) {
                duxTextView.setText(C0LWW.LIZIZ(0));
            }
            DuxTextView duxTextView2 = this.f;
            if (duxTextView2 != null) {
                duxTextView2.setText(C0LWW.LIZIZ((int) this.g));
            }
            this.d.b.getClass();
            this.d.b.getClass();
            this.d.b.getClass();
            this.d.b.getClass();
            this.d.b.getClass();
            this.d.b.getClass();
            this.d.b.getClass();
            this.d.b.getClass();
            getView().setVisibility(8);
        } finally {
            if (zIsDebug) {
            }
            c843040WvTT = T();
            if (c843040WvTT != null) {
                c09b94.removeObserver(this.h);
            }
            c843040WvTT2 = T();
            if (c843040WvTT2 != null) {
                c09b93.observe(getQContext().lifecycleOwner(), this.h);
            }
            c843040WvTT3 = T();
            if (c843040WvTT3 != null) {
                c09b92.removeObserver(this.i);
            }
            c843040WvTT4 = T();
            if (c843040WvTT4 == null) {
            } else {
                return;
            }
        }
        c843040WvTT = T();
        if (c843040WvTT != null && (c09b94 = c843040WvTT.b) != null) {
            c09b94.removeObserver(this.h);
        }
        c843040WvTT2 = T();
        if (c843040WvTT2 != null && (c09b93 = c843040WvTT2.b) != null) {
            c09b93.observe(getQContext().lifecycleOwner(), this.h);
        }
        c843040WvTT3 = T();
        if (c843040WvTT3 != null && (c09b92 = c843040WvTT3.a) != null) {
            c09b92.removeObserver(this.i);
        }
        c843040WvTT4 = T();
        if (c843040WvTT4 == null && (c09b9 = c843040WvTT4.a) != null) {
            c09b9.observe(getQContext().lifecycleOwner(), this.i);
        }
    }
}
