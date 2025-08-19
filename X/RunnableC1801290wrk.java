package X;

import Y.ACListenerS557S0100000_35;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0wrk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class RunnableC1801290wrk implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ BdpModalConfig b;
    public final /* synthetic */ BdpShowModalCallback c;
    public final /* synthetic */ View d;
    public final /* synthetic */ C1800910wr8 e;

    @Override // java.lang.Runnable
    public final void run() {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.a);
        duxAlertDialogBuilder.title(this.b.title);
        duxAlertDialogBuilder.message(this.b.content);
        duxAlertDialogBuilder.LJJIJL = this.b.contentMaxLine.intValue();
        duxAlertDialogBuilder.positiveButton(this.b.confirmText, new ACListenerS557S0100000_35(this, 4), ButtonStyleController.TextColorType.TextReverse);
        duxAlertDialogBuilder.LJIIJ(this.b.cancelText, new ACListenerS557S0100000_35(this, 3), ButtonStyleController.TextColorType.TextReverse2);
        if (this.d != null) {
            duxAlertDialogBuilder.body(new StyleController() { // from class: X.0wrI
                @Override // com.bytedance.dux.dialog.alert.StyleController
                public final void attachToDialog(DuxAlertDialog duxAlertDialog) {
                }

                @Override // com.bytedance.dux.dialog.alert.StyleController
                public final void attachToParent(Context context, FrameLayout frameLayout) {
                    frameLayout.addView(this.LIZ.d, new FrameLayout.LayoutParams(-1, -2));
                }
            });
        }
        final DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        if (this.d != null) {
            final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(duxAlertDialogBuild.getWindow());
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0wrH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredHeight();
                    C1800910wr8 c1800910wr8 = this.c.e;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.kyz);
                    c1800910wr8.getClass();
                    int iLIZIZ = measuredHeight - C1800910wr8.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    C1800910wr8 c1800910wr82 = this.c.e;
                    TextView titleView = duxAlertDialogBuild.getTitleView();
                    c1800910wr82.getClass();
                    int iLIZIZ2 = iLIZIZ - C1800910wr8.LIZIZ(titleView);
                    C1800910wr8 c1800910wr83 = this.c.e;
                    TextView messageView = duxAlertDialogBuild.getMessageView();
                    c1800910wr83.getClass();
                    int iLIZIZ3 = iLIZIZ2 - C1800910wr8.LIZIZ(messageView);
                    C1800910wr8 c1800910wr84 = this.c.e;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.a0c);
                    c1800910wr84.getClass();
                    int iLIZ = iLIZIZ3 - C1800910wr8.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    C1800910wr8 c1800910wr85 = this.c.e;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.bpb);
                    c1800910wr85.getClass();
                    int iLIZIZ4 = iLIZ - C1800910wr8.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                    ViewGroup.LayoutParams layoutParams = this.c.d.getLayoutParams();
                    layoutParams.height = (int) Math.min(iLIZIZ4, UIUtils.dip2Px(this.c.a, 284.0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c.d, layoutParams);
                }
            });
        }
        final BdpShowModalCallback bdpShowModalCallback = this.c;
        duxAlertDialogBuild.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0wrl
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                bdpShowModalCallback.onShow();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
    }

    public RunnableC1801290wrk(C1800910wr8 c1800910wr8, Activity activity, BdpModalConfig bdpModalConfig, BdpShowModalCallback bdpShowModalCallback, View view) {
        this.e = c1800910wr8;
        this.a = activity;
        this.b = bdpModalConfig;
        this.c = bdpShowModalCallback;
        this.d = view;
    }
}
