package X;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.15Wc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20574715Wc {
    public final Context LIZ;
    public TextView LIZIZ;
    public TextView LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public TextView LJFF;
    public View LJI;
    public View LJII;
    public View LJIIIIZZ;
    public FrameLayout LJIIIZ;
    public LinearLayout LJIIJ;
    public RelativeLayout LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public final DialogInterface.OnClickListener LJIIZILJ;
    public final DialogInterface.OnClickListener LJIJ;
    public final boolean LJIJI;
    public final boolean LJIJJ;
    public AlertDialog LJIJJLI;

    public static void LIZ(AlertDialog alertDialog) {
        try {
            alertDialog.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.w.leg.dmt3", "diswtrcat1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C20574715Wc(C20574815Wd c20574815Wd) {
        Context context = c20574815Wd.LJFF;
        this.LIZ = context;
        this.LJIIL = c20574815Wd.LIZ;
        this.LJIILJJIL = c20574815Wd.LIZJ;
        this.LJIILIIL = c20574815Wd.LIZIZ;
        this.LJIIZILJ = c20574815Wd.LIZLLL;
        this.LJIJ = c20574815Wd.LJ;
        this.LJIJJ = c20574815Wd.LJIIIZ;
        this.LJIJI = c20574815Wd.LJIIIIZZ;
        this.LJIILL = c20574815Wd.LJII;
        this.LJIILLIIL = c20574815Wd.LJI;
        View viewInflate = PluginResourcesKt.inflate(PluginResourcesKt.pluginContext(context, true), R.layout.__res_0x7f0d1f47, null, false);
        this.LJI = viewInflate;
        this.LIZIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title);
        this.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJI, R.id.tv_content);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJI, R.id.x_n_res_0x7f0a9e3f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJI, R.id.ic_img);
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJI, R.id.tv_left);
        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJI, R.id.tv_right);
        this.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJI, R.id.tv_line);
        this.LJIIJJI = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJI, R.id.rootview);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJI, R.id.rl_custom_view);
        this.LJIIIZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJI, R.id.r63);
        this.LJIIJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJI, R.id.lz2);
        this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJI, R.id.evc);
        this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJI, R.id.cjk);
    }
}
