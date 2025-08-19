package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.interactgame.biz.control.dialog.CertificateGuideDialog;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BLB, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BLB extends AbstractC13457058i implements View.OnClickListener {
    public final boolean c;
    public final View d;
    public final TextView e;
    public final TextView f;
    public final View g;
    public int h;
    public final /* synthetic */ CertificateGuideDialog i;

    @Override // X.AbstractC13457058i
    public final View LIZIZ() {
        return this.d;
    }

    @Override // X.AbstractC13457058i
    public final int LIZ() {
        if (this.c) {
            return R.drawable.__res_0x7f084104;
        }
        return R.drawable.__res_0x7f084103;
    }

    @Override // X.AbstractC13457058i
    public final int LIZJ() {
        float fDip2Px;
        if (this.c) {
            fDip2Px = UIUtils.dip2Px(this.i.LIZ, 306.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(this.i.LIZ, 450.0f);
        }
        return (int) fDip2Px;
    }

    @Override // X.AbstractC13457058i
    public final int LIZLLL() {
        float fDip2Px;
        if (this.c) {
            fDip2Px = UIUtils.dip2Px(this.i.LIZ, 583.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(this.i.LIZ, 314.0f);
        }
        return (int) fDip2Px;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJ(this, view);
        } else {
            OperateMonitor.onClick(view, C0BLB.class.getName());
            LJ(this, view);
        }
    }

    public static void LJ(C0BLB c0blb, View v) {
        boolean z;
        StringBuilder sb;
        c0blb.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id.l1g) {
            int i = c0blb.h;
            if (i == 0) {
                z = true;
                c0blb.h = i + 1;
                c0blb.e.setText(R.string.__res_0x7f114ee2);
                TextView textView = c0blb.f;
                if (c0blb.c) {
                    sb = new StringBuilder();
                    CertificateGuideDialog certificateGuideDialog = c0blb.i;
                    sb.append(certificateGuideDialog.LIZ.getString(R.string.__res_0x7f114ee0));
                    sb.append(certificateGuideDialog.LIZ.getString(R.string.__res_0x7f114ee1));
                } else {
                    sb = new StringBuilder();
                    CertificateGuideDialog certificateGuideDialog2 = c0blb.i;
                    sb.append(certificateGuideDialog2.LIZ.getString(R.string.__res_0x7f114ee0));
                    sb.append("\n");
                    sb.append(certificateGuideDialog2.LIZ.getString(R.string.__res_0x7f114ee1));
                }
                textView.setText(sb);
            } else {
                z = false;
            }
            c0blb.a.invoke(Boolean.valueOf(z));
        } else if (id == R.id.l1h) {
            c0blb.b.invoke(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c0blb.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.con7.di.CertificateGuideDialog$MarketingView", "com_bytedance_bdp_app_interactgame_biz_control_dialog_CertificateGuideDialog$MarketingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BLB(CertificateGuideDialog certificateGuideDialog, boolean z, String imageUrl, Function1<Object, Unit> onCancel, Function1<Object, Unit> onConfirm) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        super(onCancel, onConfirm);
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        this.i = certificateGuideDialog;
        this.c = z;
        if (z) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(certificateGuideDialog.LIZ), R.layout.__res_0x7f0d1d68, null, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "{\n                Layout…          )\n            }");
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(certificateGuideDialog.LIZ), R.layout.__res_0x7f0d1d69, null, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "{\n                Layout…          )\n            }");
        }
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l1g);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l1h);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l1o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "rootView.findViewById(R.…tificate_marketing_title)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l1j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "rootView.findViewById(R.…ficate_marketing_content)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l1n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "rootView.findViewById(R.…te_marketing_info_layout)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l1m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "rootView.findViewById(R.…tificate_marketing_image)");
        BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
        Context applicationContext = certificateGuideDialog.LIZ.getApplicationContext();
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(imageUrl);
        bdpLoadImageOptions.targetView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        bdpLoadImageOptions.isCenterCrop = true;
        bdpLoadImageOptions.bitmapAngle = UIUtils.dip2Px(certificateGuideDialog.LIZ, 8.0f);
        bdpLoadImageOptions.bitmapLoadCallBack = new BdpBitmapLoadCallback() { // from class: X.0wjp
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("InteractControl-CertificateGuideDialog", "load image success");
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception exc) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("InteractControl-CertificateGuideDialog", "load image fail, e=", exc);
                }
            }
        };
        bdpImageService.loadImage(applicationContext, bdpLoadImageOptions);
    }
}
