package X;

import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaAsyncPresenter;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19SM, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19SM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MensaAsyncPresenter a;
    public final /* synthetic */ Aweme b;
    public final /* synthetic */ String c;

    public C19SM(MensaAsyncPresenter mensaAsyncPresenter, Aweme aweme, String str) {
        this.a = mensaAsyncPresenter;
        this.b = aweme;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MensaParams mensaParams = this.a.u;
        MensaParams mensaParams2 = null;
        if (mensaParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
            mensaParams = null;
        }
        MensaParams mensaParamsLIZ = mensaParams.LIZ(this.b, this.a.LJJIZ(), this.a.LJJJLIIL());
        MensaAsyncPresenter mensaAsyncPresenter = this.a;
        MensaParams mensaParams3 = mensaAsyncPresenter.u;
        if (mensaParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
            mensaParams3 = null;
        }
        mensaParamsLIZ.LJIJ = mensaParams3.LJIJ;
        MensaParams mensaParams4 = mensaAsyncPresenter.u;
        if (mensaParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
            mensaParams4 = null;
        }
        mensaParamsLIZ.LJIJI = mensaParams4.LJIJI;
        this.a.LJJLIIIJ(this.b, mensaParamsLIZ.LIZIZ, true);
        if (Intrinsics.areEqual(this.c, "configuration_changed")) {
            mensaParamsLIZ.LJJLI = true;
        }
        MensaContext mensaContext = this.a.v;
        if (mensaContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
            mensaContext = null;
        }
        mensaContext.setMParams(mensaParamsLIZ);
        MensaParams mensaParams5 = this.a.u;
        if (mensaParams5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
            mensaParams5 = null;
        }
        ScrollMentionTextView scrollMentionTextView = mensaParams5.LIZIZ.LIZ;
        if (scrollMentionTextView != null) {
            Integer numValueOf = Integer.valueOf(scrollMentionTextView.getHeight());
            MensaAsyncPresenter mensaAsyncPresenter2 = this.a;
            int iIntValue = numValueOf.intValue();
            MensaParams mensaParams6 = mensaAsyncPresenter2.u;
            if (mensaParams6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                mensaParams6 = null;
            }
            if (!mensaParams6.LJIILL && iIntValue > 0) {
                MensaAsyncPresenter mensaAsyncPresenter3 = this.a;
                int iIntValue2 = numValueOf.intValue();
                MensaParams mensaParams7 = mensaAsyncPresenter3.u;
                if (mensaParams7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
                } else {
                    mensaParams2 = mensaParams7;
                }
                ScrollMentionTextView scrollMentionTextView2 = mensaParams2.LIZIZ.LIZ;
                if (scrollMentionTextView2 != null) {
                    scrollMentionTextView2.setHeight(iIntValue2);
                }
                mensaParamsLIZ.LJJLIIIJILLIZJL = true;
            }
        }
        this.a.u = mensaParamsLIZ;
    }
}
