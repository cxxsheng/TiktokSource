package X;

import Y.AObserverS261S0100000_31;
import android.net.Uri;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.container.profile.delegate.AdProfilePageDelegate;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.experiment.AdLandPagePreRenderAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qqJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569760qqJ extends BaseAdFeedComponent {
    public C676850Qa0 A;
    public C191Y B;
    public String C;
    public double D;
    public final Handler E;
    public final AObserverS261S0100000_31 F;
    public final RunnableC1569780qqL G;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_LAND_PAGE_PRERENDER;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        this.C = AdProfilePageDelegate.LIZ().LJLLLLLL(this.a.getAweme(), "slide", "homepage_hot");
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<Double> c1673830tYA;
        super.LJJJJL();
        C191Y c191y = this.B;
        if (c191y != null && (c1673830tYA = c191y.b) != null) {
            c1673830tYA.removeObserver(this.F);
        }
        this.D = 0.0d;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        MutableLiveData<Triple<Boolean, Double, String>> mutableLiveData;
        String aid;
        super.LJJJJLI();
        C676850Qa0 c676850Qa0 = this.A;
        if (c676850Qa0 != null && (mutableLiveData = c676850Qa0.a) != null) {
            Boolean bool = Boolean.FALSE;
            Double dValueOf = Double.valueOf(-1.0d);
            Aweme aweme = this.a.getAweme();
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            mutableLiveData.setValue(new Triple<>(bool, dValueOf, aid));
        }
        this.C = null;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C676850Qa0 c676850Qa0;
        C1673830tYA<Double> c1673830tYA;
        MutableLiveData<Triple<Boolean, Double, String>> mutableLiveData;
        String aid;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(fragment.getActivity(), null, true);
            if (viewModelProviderLIZIZ != null) {
                c676850Qa0 = (C676850Qa0) viewModelProviderLIZIZ.get(C676850Qa0.class);
            } else {
                c676850Qa0 = null;
            }
            this.A = c676850Qa0;
            if (c676850Qa0 != null && (mutableLiveData = c676850Qa0.a) != null) {
                Boolean bool = Boolean.FALSE;
                Double dValueOf = Double.valueOf(-1.0d);
                Aweme aweme = this.a.getAweme();
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                mutableLiveData.setValue(new Triple<>(bool, dValueOf, aid));
            }
            C191Y c191yLIZ = C1569790qqM.LIZ(fragment);
            this.B = c191yLIZ;
            if (c191yLIZ != null && (c1673830tYA = c191yLIZ.b) != null) {
                c1673830tYA.observe(fragment, this.F, false);
            }
        }
    }

    public final void LJJLIIIJJIZ() {
        String type;
        String host;
        boolean z;
        boolean z2;
        C676850Qa0 c676850Qa0;
        MutableLiveData<Triple<Boolean, Double, String>> mutableLiveData;
        String aid;
        AwemeRawAd awemeRawAdLIZIZ;
        User author;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        String microAppUrl;
        AwemeRawAd awemeRawAdLIZIZ4;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            type = awemeRawAdLIZIZ4.getType();
        } else {
            type = null;
        }
        boolean z3 = false;
        if (Intrinsics.areEqual(type, "web")) {
            Aweme aweme2 = this.a.getAweme();
            if ((aweme2 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (microAppUrl = awemeRawAdLIZIZ3.getMicroAppUrl()) == null || microAppUrl.length() == 0) && this.D >= ((C1569770qqK) AdLandPagePreRenderAB.LIZIZ.getValue()).LIZIZ() && StringExtKt.isNotNullOrEmpty(this.C)) {
                Uri uri = Uri.parse(this.C);
                if ((Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), "https")) && (host = uri.getHost()) != null && !StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "chengzijianzhan", false, 2, (Object) null)) {
                    return;
                }
                Aweme aweme3 = this.a.getAweme();
                if (aweme3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && awemeRawAdLIZIZ2.isHardAd()) {
                    z = true;
                } else {
                    z = false;
                }
                Aweme aweme4 = this.a.getAweme();
                if (aweme4 != null && (author = aweme4.getAuthor()) != null && author.isAdFake()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Aweme aweme5 = this.a.getAweme();
                if (aweme5 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme5)) != null && awemeRawAdLIZIZ.pricingType == 2) {
                    z3 = true;
                }
                boolean z4 = true ^ z3;
                if (z && z2 && z4 && (c676850Qa0 = this.A) != null && (mutableLiveData = c676850Qa0.a) != null) {
                    Boolean bool = Boolean.TRUE;
                    Double dValueOf = Double.valueOf(this.D);
                    Aweme aweme6 = this.a.getAweme();
                    if (aweme6 == null || (aid = aweme6.getAid()) == null) {
                        aid = "";
                    }
                    mutableLiveData.setValue(new Triple<>(bool, dValueOf, aid));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0qqL] */
    public C1569760qqJ(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.E = provider.LJIIIIZZ(0, null);
        this.F = new AObserverS261S0100000_31(this, 21);
        this.G = new Runnable() { // from class: X.0qqL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJLIIIJJIZ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        super.LJJJJI(str);
        Lazy lazy = AdLandPagePreRenderAB.LIZIZ;
        if (((C1569770qqK) lazy.getValue()).LIZ()) {
            if (((C1569770qqK) lazy.getValue()).LIZJ() > 0) {
                this.E.postDelayed(this.G, ((C1569770qqK) lazy.getValue()).LIZJ());
            } else {
                LJJLIIIJJIZ();
            }
        }
    }
}
