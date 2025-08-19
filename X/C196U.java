package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.lynxprefetch.AdLynxServiceImpl;
import com.ss.android.ugc.aweme.commercialize.ab.MixCardToLokiExp;
import com.ss.android.ugc.aweme.commercialize.service.IAdLynxService;
import com.ss.android.ugc.aweme.feed.model.AdStyleTemplateData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.196U, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C196U {
    public final C146D LIZ;
    public CharSequence LIZIZ;
    public int LIZJ;
    public final int LIZLLL;
    public int LJ;
    public long LJFF;
    public boolean LJI;
    public C215285196y LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public AdStyleTemplateData LJIIL;
    public View.OnClickListener LJIILIIL;

    public final Aweme LIZ() {
        return this.LIZ.getAweme();
    }

    public final Context LIZIZ() {
        return this.LIZ.getContext();
    }

    public final boolean LIZJ() {
        boolean zBooleanValue;
        C1673720tXz c1673720tXz;
        C1673830tYA<Boolean> c1673830tYA;
        Boolean value;
        if (C13HR.LIZ(this.LIZ.getAweme())) {
            return false;
        }
        AwemeRawAd awemeRawAdLIZIZ = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.LIZ.getFragment(), null, true);
        if (viewModelProviderLIZ != null && (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) != null && (c1673830tYA = c1673720tXz.a) != null && (value = c1673830tYA.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!AwemeRawAdExtensions.LIZLLL(LIZ())) {
            if (!MixCardToLokiExp.LIZ().LIZJ()) {
                return false;
            }
            IAdLynxService iAdLynxServiceLJIIJJI = AdLynxServiceImpl.LJIIJJI();
            Aweme aweme = this.LIZ.getAweme();
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            }
            if (!iAdLynxServiceLJIIJJI.LJFF(awemeRawAdLIZIZ)) {
                return false;
            }
        }
        if (zBooleanValue) {
            return false;
        }
        return true;
    }

    public C196U(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
        this.LIZIZ = "";
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(provider.getContext(), R.color.__res_0x7f0611a5);
        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(provider.getContext(), R.color.__res_0x7f0601cd);
        this.LJII = new C215285196y(0.0f, 0.0f, 0.0f, 0.0f, NitaOptAB.OPEN_ALL);
    }
}
