package X;

import Y.ACListenerS546S0100000_19;
import Y.ACListenerS56S0100000_19;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0VS1, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VS1 {
    public final ImageView LIZ;
    public final View LIZIZ;
    public final EditText LIZJ;
    public final TextView LIZLLL;
    public final View LJ;
    public C0VS6 LJFF;
    public C0VS7 LJI;
    public String LJII;
    public String LJIIIIZZ;
    public final AlertDialog LJIIIZ;

    public C0VS1(Activity activity) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        View viewInflate = activity.getLayoutInflater().inflate(R.layout.__res_0x7f0d03dd, (ViewGroup) null);
        this.LIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c26);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.da6);
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZJ = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c27);
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.error);
        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u4b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS56S0100000_19(this, 42));
        builder.setView(viewInflate);
        builder.setCancelable(false);
        builder.setPositiveButton(R.string.__res_0x7f114fcd, (DialogInterface.OnClickListener) null);
        builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS546S0100000_19(this, 33));
        AlertDialog alertDialogCreate = builder.create();
        this.LJIIIZ = alertDialogCreate;
        alertDialogCreate.setOnShowListener(new C0VS2(this));
    }
}
