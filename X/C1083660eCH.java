package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eCH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1083660eCH {
    public final LongPressPanelParams LIZ;
    public final SharePackage LIZIZ;
    public final Aweme LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public C1083660eCH(LongPressPanelParams pParams, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(pParams, "pParams");
        this.LIZ = pParams;
        this.LIZIZ = sharePackage;
        this.LIZJ = pParams.getAweme();
        this.LIZLLL = pParams.b;
        this.LJ = pParams.LIZJ();
    }

    public final C1082860eAz LIZ(FragmentActivity fragmentActivity, IMContact iMContact, String str, String str2) {
        C1082860eAz c1082860eAz = new C1082860eAz();
        c1082860eAz.LIZ = this.LIZJ;
        c1082860eAz.LIZIZ = iMContact;
        c1082860eAz.LIZJ = str;
        c1082860eAz.LIZLLL = str2;
        c1082860eAz.LJ = "";
        LongPressPanelParams longPressPanelParams = this.LIZ;
        c1082860eAz.LJFF = longPressPanelParams.h;
        c1082860eAz.LJI = longPressPanelParams.i;
        c1082860eAz.LJII = longPressPanelParams.y.getExtras().getString("request_id");
        c1082860eAz.LJIIIIZZ = Integer.valueOf(FeedPinchService.INSTANCE.isFromPinchStableView(fragmentActivity, str, this.LIZJ));
        c1082860eAz.LJIIIZ = this.LIZ.y.getExtras().getString("click_btn");
        return c1082860eAz;
    }
}
