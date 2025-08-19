package X;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;

/* renamed from: X.15rq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20695515rq {
    public final View LIZ;
    public final Activity LIZIZ;
    public ImageView LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public TextView LJFF;
    public AnimatedImageView LJI;
    public ViewGroup LJII;
    public C20695015rl LJIIIIZZ;
    public DmtTextView LJIIIZ;
    public TextView LJIIJ;

    public final boolean LIZ() {
        C20695015rl c20695015rl = this.LJIIIIZZ;
        if (c20695015rl != null) {
            int i = c20695015rl.LIZ;
            if (i == 5 || i == 31 || i == 35) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C20695515rq(Activity activity, C20695015rl c20695015rl) {
        int i;
        this.LIZIZ = activity;
        this.LJIIIIZZ = c20695015rl;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(activity);
        if (LIZ()) {
            C20695015rl c20695015rl2 = this.LJIIIIZZ;
            if (c20695015rl2 != null && c20695015rl2.LIZ == 35) {
                i = R.layout.__res_0x7f0d334f;
            } else {
                i = R.layout.__res_0x7f0d334e;
            }
        } else {
            i = R.layout.__res_0x7f0d3355;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) null);
        this.LIZ = viewInflate;
        this.LIZJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ll8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2_i_res_0x7f0abdf6);
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._16k_res_0x7f0ab6df);
        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1qa_res_0x7f0ab453);
        this.LJI = (AnimatedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.k92);
        this.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2_d_res_0x7f0abdf1);
        this.LIZLLL.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.TextReverse3));
        this.LJII = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o85);
        this.LJIIIZ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2l7_res_0x7f0ab9f6);
        this.LJIIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2ib_res_0x7f0ab95b);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.logo)).setImageResource(DefaultShareMultiAppResServiceImp.LIZ().getQrcodeDrawableRes());
    }
}
