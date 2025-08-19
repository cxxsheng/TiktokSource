package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.location.LocationResult;

/* renamed from: X.163G, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C163G {
    public final Context LIZ;
    public final LocationResult LIZIZ;
    public View LIZJ;
    public SmartImageView LIZLLL;
    public ImageView LJ;
    public DmtTextView LJFF;
    public DmtTextView LJI;
    public DmtTextView LJII;
    public DmtTextView LJIIIIZZ;
    public View LJIIIZ;
    public DmtTextView LJIIJ;
    public DmtTextView LJIIJJI;
    public ViewGroup LJIIL;
    public DmtTextView LJIILIIL;

    public C163G(View view, LocationResult locationResult) {
        this.LIZ = view.getContext();
        this.LIZIZ = locationResult;
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.space);
        this.LIZLLL = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t26);
        this.LJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t29);
        this.LJFF = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t63);
        this.LJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t7f);
        this.LJII = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t8d);
        this.LJIIIIZZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t7a);
        this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xj4);
        this.LJIIJ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t_m_res_0x7f0a8525);
        this.LJIIJJI = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tzq);
        this.LJIIL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e_4_res_0x7f0a263d);
        this.LJIILIIL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dqh);
    }
}
