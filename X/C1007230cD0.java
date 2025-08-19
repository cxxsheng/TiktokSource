package X;

import Y.AObjectS161S0100000_23;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cD0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007230cD0 extends BaseAdFeedComponent {
    public boolean A;
    public final AObjectS161S0100000_23 B;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.BOOST;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        this.A = false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        if (!C962660b37.LIZ().LIZJ()) {
            LJJLIIIJJIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<Boolean> c1673830tYA;
        super.LJJJJL();
        this.A = false;
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.w) != null) {
            c1673830tYA.removeObserver(this.B);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        Fragment fragment;
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA;
        super.LJJIJLIJ();
        this.A = false;
        if (C962660b37.LIZ().LIZJ() && (fragment = this.a.getFragment()) != null && (c1673740tY1 = this.b) != null && (c1673830tYA = c1673740tY1.w) != null) {
            c1673830tYA.observe(fragment, this.B, false);
        }
    }

    public final void LJJLIIIJJIZ() {
        Boolean boolValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            boolValueOf = Boolean.valueOf(awemeRawAdLIZIZ.isHardAd());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            C1268490j0O c1268490j0O = C1268490j0O.LIZ;
            int iLIZ = C962660b37.LIZ().LIZ();
            c1268490j0O.getClass();
            C1268490j0O.LIZ(iLIZ);
            return;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            return;
        }
        C1268490j0O c1268490j0O2 = C1268490j0O.LIZ;
        int iLIZLLL = C962660b37.LIZ().LIZLLL();
        c1268490j0O2.getClass();
        C1268490j0O.LIZ(iLIZLLL);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1007230cD0(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = new AObjectS161S0100000_23(this, 0);
    }
}
