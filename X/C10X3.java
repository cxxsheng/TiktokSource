package X;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.10X3, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10X3 {
    public final View LIZ;
    public final Context LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public TextView LJI;
    public TextView LJII;
    public TextView LJIIIIZZ;
    public TextView LJIIIZ;
    public final User LJIIJ;
    public SmartAvatarImageView LJIIJJI;
    public final DialogInterface.OnClickListener LJIIL;
    public final DialogInterface.OnClickListener LJIILIIL;
    public final DialogInterface.OnCancelListener LJIILJJIL;

    public C10X3(C10X4 c10x4) {
        Context context = c10x4.LJ;
        this.LIZIZ = context;
        this.LIZJ = c10x4.LIZ;
        this.LIZLLL = c10x4.LIZIZ;
        this.LJFF = c10x4.LIZJ;
        this.LJ = c10x4.LIZLLL;
        this.LJIIJ = c10x4.LJFF;
        this.LJIIL = c10x4.LJI;
        this.LJIILIIL = c10x4.LJII;
        this.LJIILJJIL = c10x4.LJIIIIZZ;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2a52, (ViewGroup) null);
        this.LIZ = viewInflate;
        this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.eny);
        this.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f21);
        this.LJIIJJI = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar);
        this.LJIIIIZZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_left);
        this.LJIIIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_right);
    }
}
