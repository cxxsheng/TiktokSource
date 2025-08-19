package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS696S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.053N, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C053N {
    public final C053M LIZ;
    public final C053P LIZIZ;
    public final List<C053O> LIZJ;
    public final String LIZLLL;
    public final Dialog LJ;
    public boolean LJFF;
    public final View LJI;
    public TextView LJII;

    public final void LIZ() {
        Dialog dialog = this.LJ;
        if (dialog != null) {
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        }
    }

    public C053N(C053M c053m, C053P c053p, List list, Context context, Function2 initTrack) {
        Intrinsics.checkNotNullParameter(initTrack, "initTrack");
        this.LIZ = c053m;
        this.LIZIZ = c053p;
        this.LIZJ = list;
        ViewGroup viewGroup = null;
        this.LIZLLL = null;
        AFLambdaS415S0000000_2.get$arr$(4);
        if (context != null) {
            Dialog dialog = new Dialog(context, R.style.__res_0x7f12080f);
            this.LJ = dialog;
            dialog.setCancelable(true);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawableResource(android.R.color.transparent);
                window.setWindowAnimations(R.style.__res_0x7f120801);
                window.setAttributes(window.getAttributes());
                window.setGravity(80);
            }
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d134f, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            viewInflate.setMinimumWidth(10000);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ur);
            this.LJII = textView;
            if (textView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 4512));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ut);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (TextUtils.isEmpty(null)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText((CharSequence) null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.us);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (list != null) {
                int size = list.size();
                int i = 0;
                while (i < size) {
                    if (i != 0 || !TextUtils.isEmpty(this.LIZLLL)) {
                        View view = new View(context);
                        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060c75));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, 1));
                        viewGroup2.addView(view);
                    }
                    View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1350, viewGroup);
                    viewGroup2.addView(viewInflate2);
                    C053O c053o = (C053O) list.get(i);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.uu);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                    ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3).setText(c053o.LIZIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate2, new ACListenerS16S0200000_2(this, c053o, 1221));
                    i++;
                    viewGroup = null;
                }
            }
            this.LJI = viewInflate;
            dialog.setContentView(viewInflate);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, new ADListenerS696S0100000_2(this, 17));
            initTrack.invoke(dialog, viewInflate);
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIILL(dialog);
        }
    }
}
