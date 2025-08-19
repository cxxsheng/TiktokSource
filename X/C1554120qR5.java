package X;

import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qR5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554120qR5 {
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public final C1554120qR5 LIZ(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null) {
            return this;
        }
        IAdLandPageService.Companion.getClass();
        LIZIZ(awemeRawAd, C1550160qKh.LIZ().getAdLynxLandPageUtils().LIZJ(awemeRawAd));
        return this;
    }

    public final void LIZIZ(AwemeRawAd awemeRawAd, String pageData) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        if (awemeRawAd == null) {
            return;
        }
        this.LIZ = pageData;
        this.LIZIZ = awemeRawAd.getWebTitle();
        this.LIZJ = awemeRawAd.getUseOrdinaryWeb();
        this.LIZLLL = awemeRawAd.isHideWebButton();
    }
}
