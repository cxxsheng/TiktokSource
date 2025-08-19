package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.newfollow.ui.FollowFeedTagGroup;

/* renamed from: X.163E, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C163E implements InterfaceC207525162m {
    public final LocationResult LIZ;
    public View LIZIZ;
    public SmartImageView LIZJ;
    public ImageView LIZLLL;
    public DmtTextView LJ;
    public DmtTextView LJFF;
    public DmtTextView LJI;
    public RemoteImageView LJII;
    public DmtTextView LJIIIIZZ;
    public View LJIIIZ;
    public DmtTextView LJIIJ;
    public DmtTextView LJIIJJI;
    public ViewGroup LJIIL;
    public DmtTextView LJIILIIL;
    public FollowFeedTagGroup LJIILJJIL;
    public DmtTextView LJIILL;
    public final Context LJIILLIIL;

    @Override // X.InterfaceC207525162m
    public final void LIZIZ(AnonymousClass1633 anonymousClass1633) {
        SimplePoiInfoStruct simplePoiInfoStructLIZLLL = anonymousClass1633.LIZLLL();
        if (simplePoiInfoStructLIZLLL != null) {
            if (!CollectionUtils.isEmpty(anonymousClass1633.LIZ())) {
                simplePoiInfoStructLIZLLL.setCover(anonymousClass1633.LIZ().get(0));
            }
            simplePoiInfoStructLIZLLL.setPoiSpuStatusDesc(anonymousClass1633.LJII());
            if (anonymousClass1633.LJI() == 2) {
                simplePoiInfoStructLIZLLL.setPoiSpuOverDate(1);
            }
            if (!CollectionUtils.isEmpty(anonymousClass1633.LIZJ())) {
                simplePoiInfoStructLIZLLL.setPoiServiceFlags(anonymousClass1633.LIZJ());
            }
            simplePoiInfoStructLIZLLL.setPoiName(anonymousClass1633.LJ());
        } else {
            simplePoiInfoStructLIZLLL = null;
        }
        LIZ(simplePoiInfoStructLIZLLL);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0105  */
    @Override // X.InterfaceC207525162m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct r16) {
        /*
            Method dump skipped, instructions count: 1103
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C163E.LIZ(com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct):void");
    }

    public C163E(View view, LocationResult locationResult) {
        this.LJIILLIIL = view.getContext();
        this.LIZ = locationResult;
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.space);
        this.LIZJ = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t26);
        this.LIZLLL = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t29);
        this.LJ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t63);
        this.LJFF = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t7f);
        this.LJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t8d);
        this.LJII = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nce);
        this.LJIIIIZZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t7a);
        this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xj4);
        this.LJIIJ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t_m_res_0x7f0a8525);
        this.LJIIJJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tzq);
        this.LJIIL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e_4_res_0x7f0a263d);
        this.LJIILIIL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dqh);
        this.LJIILJJIL = (FollowFeedTagGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t67);
        this.LJIILL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t___res_0x7f0a84ee);
    }
}
