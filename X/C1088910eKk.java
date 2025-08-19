package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.qrcode.QrAdapterChannelModel;
import com.ss.android.ugc.aweme.share.qrcode.QrCodePreviewPresenter;
import com.ss.android.ugc.aweme.share.qrcode.ShareQrDialog;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088910eKk {
    public static final /* synthetic */ int LIZ = 0;

    public static ShareQrcodeConfig LIZIZ(AbstractC1069060doj abstractC1069060doj) {
        Intrinsics.checkNotNullParameter(abstractC1069060doj, "<this>");
        Object obj = abstractC1069060doj.LJ.get("qr_code_config");
        if (obj instanceof ShareQrcodeConfig) {
            return (ShareQrcodeConfig) obj;
        }
        return null;
    }

    public static C1090390eN8 LIZJ(AbstractC1069060doj abstractC1069060doj) {
        Intrinsics.checkNotNullParameter(abstractC1069060doj, "<this>");
        Object obj = abstractC1069060doj.LJ.get("qr_code_listener");
        if (obj instanceof C1090390eN8) {
            return (C1090390eN8) obj;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0eKn] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0dok, X.0eKl] */
    public static ShareQrDialog LIZ(Activity activity, ShareQrcodeConfig config, C1090390eN8 c1090390eN8, AbstractC1069060doj commonModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        commonModel.LJ.put("qr_code_config", config);
        commonModel.LJ.put("qr_code_listener", c1090390eN8);
        ShareQrDialog shareQrDialog = new ShareQrDialog(activity, commonModel);
        ?? r7 = new C1069070dok() { // from class: X.0eKl
            @Override // X.C1069070dok
            public final C1069070dok LIZIZ(int i, AbstractC1069140dor channel) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                return this;
            }

            @Override // X.C1069070dok
            public final C1069070dok LIZJ(C1069070dok item, int i) {
                Intrinsics.checkNotNullParameter(item, "item");
                return this;
            }

            {
                new QPresenter() { // from class: X.0eKm
                    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                    public final void onBind(QModel qModel) {
                        ShareQrcodeConfig shareQrcodeConfigLIZIZ;
                        QrShowInfo qrShowInfo;
                        if (!(qModel instanceof C1069070dok)) {
                            return;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x5w);
                        AbstractC1069060doj abstractC1069060doj = ((C1069070dok) qModel).l;
                        if (abstractC1069060doj != null && (shareQrcodeConfigLIZIZ = C1088910eKk.LIZIZ(abstractC1069060doj)) != null && (qrShowInfo = shareQrcodeConfigLIZIZ.getQrShowInfo()) != null && qrShowInfo.getCanceledOnTouchOutside() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(qModel, 3858));
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.x4b);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04hz
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ViewEventTracker.onViewClick(view);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view);
                                        } else {
                                            OperateMonitor.onClick(view, ViewOnClickListenerC1212404hz.class.getName());
                                            LIZ(this, view);
                                        }
                                    }

                                    public static void LIZ(ViewOnClickListenerC1212404hz viewOnClickListenerC1212404hz, View view) {
                                        String simpleName;
                                        viewOnClickListenerC1212404hz.getClass();
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",2,");
                                                sb.append(viewOnClickListenerC1212404hz.toString());
                                                sb.append(',');
                                                if (view == null) {
                                                    simpleName = null;
                                                } else {
                                                    simpleName = view.getClass().getSimpleName();
                                                }
                                                sb.append(simpleName);
                                                sb.append(',');
                                                sb.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb.toString());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.QrCodePortraitPanelPresenter$onBind$2$2", "com_ss_android_ugc_aweme_share_qrcode_QrCodePortraitPanelPresenter$onBind$2$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                            }
                        }
                    }
                };
            }

            public final void LJI(C1088940eKn item) {
                Intrinsics.checkNotNullParameter(item, "item");
                super.LIZJ(item, R.id.x1__res_0x7f0a9ceb);
            }

            public final void LJII(C1069070dok item) {
                Intrinsics.checkNotNullParameter(item, "item");
                super.LIZJ(item, R.id.x4b);
            }
        };
        r7.LJI(new C1069070dok() { // from class: X.0eKn
            @Override // X.C1069070dok
            public final C1069070dok LIZIZ(int i, AbstractC1069140dor channel) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                return this;
            }

            @Override // X.C1069070dok
            public final C1069070dok LIZJ(C1069070dok item, int i) {
                Intrinsics.checkNotNullParameter(item, "item");
                return this;
            }

            {
                new QrCodePreviewPresenter();
            }
        });
        C1069070dok c1069070dok = new C1069070dok(R.layout.__res_0x7f0d3374, (QPresenter) null, 6);
        c1069070dok.LIZJ(new C05FX(new QPresenter() { // from class: X.052k
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                if (!(qModel instanceof C1069070dok)) {
                    return;
                }
                QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
                if (!(qModel2 instanceof C05FX)) {
                    return;
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x5b);
                if (textView != null) {
                    C05FX c05fx = (C05FX) qModel2;
                    if (c05fx.n.length() > 0) {
                        textView.setText(c05fx.n);
                    }
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.c1__res_0x7f0a17f9);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(qModel, 3859));
                }
            }
        }, "分享到", 1), -1);
        C1065090diK c1065090diK = new C1065090diK(new C1067900dmr(4, 0, 4, 52), 3);
        c1069070dok.LIZJ(c1065090diK, -1);
        ArrayList arrayList = new ArrayList();
        Iterator<DecorateQrChannel> it = config.getQrShowInfo().c.iterator();
        while (it.hasNext()) {
            QrAdapterChannelModel qrAdapterChannelModel = new QrAdapterChannelModel(it.next());
            if (qrAdapterChannelModel.LJI()) {
                arrayList.add(qrAdapterChannelModel);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbstractC1069140dor abstractC1069140dor = (AbstractC1069140dor) it2.next();
            if ((abstractC1069140dor instanceof AbstractC1069140dor) && abstractC1069140dor != null) {
                c1065090diK.LIZIZ(-1, abstractC1069140dor);
            }
        }
        r7.LJII(c1069070dok);
        r7.l = commonModel;
        shareQrDialog.init(r7);
        return shareQrDialog;
    }
}
