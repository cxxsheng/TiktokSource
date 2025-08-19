package X;

import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LifecycleDialogFragment;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.qrcode.QrAdapterChannelModel;
import com.ss.android.ugc.aweme.share.qrcode.loop.LoopPresenter;
import com.ss.android.ugc.aweme.share.qrcode.loop.land.LoopItemLandModel;
import com.ss.android.ugc.aweme.sharefeed.dialog.landscape.LandscapeShareDialogPanel;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.android.ugc.aweme.sharer.panelv2.base.DefaultChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eKW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088770eKW {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (IMProxy.get().getExperimentService().LJZ() && Intrinsics.areEqual("channels", "channels")) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            C197301121g.LIZIZ(mutableList, AFLambdaS382S0000000_24.get$arr$(112));
            return mutableList;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.ss.android.ugc.aweme.share.service.IShareFeedService] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0dok, X.0eKd, com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel] */
    public static void LIZIZ(C1086920eHX config, FragmentActivity activity, final SharePackage sharePackage) {
        ?? channelList;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!(sharePackage instanceof LiveSharePackage)) {
            return;
        }
        final ?? r5 = new SharePanelModel() { // from class: X.0eKd
            {
                new QPresenter() { // from class: X.052f
                    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                    public final void onBind(QModel qModel) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.u_u_res_0x7f0a8b9d), new View.OnClickListener() { // from class: X.04hT
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, ViewOnClickListenerC1209204hT.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1209204hT viewOnClickListenerC1209204hT, View view) {
                                String simpleName;
                                viewOnClickListenerC1209204hT.getClass();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(viewOnClickListenerC1209204hT.toString());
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.sha.imp.pk.loop.LandQrPanelPresenter$onBind$1", "com_ss_android_ugc_aweme_refactor_douyin_share_improve_pkg_loop_LandQrPanelPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.u_v_res_0x7f0a8b9e), new View.OnClickListener() { // from class: X.04hU
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, ViewOnClickListenerC1209304hU.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1209304hU viewOnClickListenerC1209304hU, View view) {
                                String simpleName;
                                viewOnClickListenerC1209304hU.getClass();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(viewOnClickListenerC1209304hU.toString());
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.sha.imp.pk.loop.LandQrPanelPresenter$onBind$2", "com_ss_android_ugc_aweme_refactor_douyin_share_improve_pkg_loop_LandQrPanelPresenter$onBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                };
            }
        };
        AbstractC1082920eB5 abstractC1082920eB5 = new AbstractC1082920eB5() { // from class: X.0eKe
            public final String LJII = "live";
            public final int LJIIIIZZ = -1;

            @Override // X.AbstractC1082920eB5
            public final String LJ() {
                return this.LJII;
            }

            @Override // X.AbstractC1082920eB5
            public final int LJI() {
                return this.LJIIIIZZ;
            }
        };
        abstractC1082920eB5.LIZIZ = sharePackage;
        r5.l = abstractC1082920eB5;
        C1087030eHi c1087030eHi = new C1087030eHi();
        c1087030eHi.LJIIIZ = sharePackage;
        C1086920eHX c1086920eHXLJ = c1087030eHi.LJ();
        Intrinsics.checkNotNullParameter(c1086920eHXLJ, "<set-?>");
        r5.n = c1086920eHXLJ;
        SharePanelModel sharePanelModel = new SharePanelModel() { // from class: X.0eKX
            @Override // X.C1069070dok
            public final boolean LIZLLL() {
                return false;
            }

            {
                LoopPresenter loopPresenter = new LoopPresenter(1);
                List<QUIModule> list = this.k;
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                loopPresenter.b = list;
            }

            @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
            public final SharePanelModel LJII(int i, SharePanelModel item) {
                Intrinsics.checkNotNullParameter(item, "item");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loopPanelModel add Pannel parentId ");
                sb.append(i);
                sb.append(" SharePanelModel ");
                sb.append(item);
                CrashlyticsWrapper.log("LoopLandPanelModel", StringBuilderCache.release(sb));
                return this;
            }
        };
        ArrayList arrayList = new ArrayList();
        SharePackage sharePackageLIZIZ = abstractC1082920eB5.LIZIZ();
        Intrinsics.checkNotNull(sharePackageLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackageLIZIZ;
        if (C20651915ko.LIZJ(liveSharePackage) != null) {
            int iLIZIZ = C20651915ko.LIZIZ(liveSharePackage);
            int i = 1;
            if (1 <= iLIZIZ) {
                while (true) {
                    arrayList.add(new LoopItemLandModel(DefaultChannelKey.f67default));
                    if (i == iLIZIZ) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subModules list size ");
        sb.append(arrayList.size());
        CrashlyticsWrapper.log("LoopLandPanelModel", StringBuilderCache.release(sb));
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            AbstractC1069140dor abstractC1069140dor = (AbstractC1069140dor) it.next();
            if ((abstractC1069140dor instanceof InterfaceC1064730dhk) && abstractC1069140dor != null) {
                abstractC1069140dor.setPos(i2);
            }
            if ((abstractC1069140dor instanceof AbstractC1069140dor) && abstractC1069140dor != null) {
                sharePanelModel.LIZIZ(-1, abstractC1069140dor);
            }
            i2 = i3;
        }
        r5.LJII(R.id.x1__res_0x7f0a9ceb, sharePanelModel);
        C1081220e8L item = ShareFeedImpl.LJJI().LJIIIIZZ();
        Intrinsics.checkNotNullParameter(item, "item");
        r5.LJII(R.id.u_v_res_0x7f0a8b9e, item);
        if (!IMProxy.get().getExperimentService().LJLLI(config.LJIILIIL)) {
            LiveSharePackage liveSharePackage2 = (LiveSharePackage) sharePackage;
            ArrayList arrayList2 = new ArrayList();
            ShareQrCodeParams shareQrCodeParamsLIZJ = C20651915ko.LIZJ(liveSharePackage2);
            if (shareQrCodeParamsLIZJ != null) {
                Iterator<DecorateQrChannel> it2 = C20651915ko.LIZ(0, shareQrCodeParamsLIZJ, liveSharePackage2, activity).getQrShowInfo().c.iterator();
                while (it2.hasNext()) {
                    QrAdapterChannelModel qrAdapterChannelModel = new QrAdapterChannelModel(it2.next());
                    if (qrAdapterChannelModel.LJI()) {
                        arrayList2.add(qrAdapterChannelModel);
                    }
                }
                channelList = LIZ(arrayList2);
            } else {
                channelList = LIZ(arrayList2);
            }
        } else {
            LiveSharePackage liveSharePackage3 = (LiveSharePackage) sharePackage;
            channelList = new ArrayList();
            ShareQrCodeParams shareQrCodeParamsLIZJ2 = C20651915ko.LIZJ(liveSharePackage3);
            if (shareQrCodeParamsLIZJ2 != null) {
                Iterator<DecorateQrChannel> it3 = C20651915ko.LIZ(0, shareQrCodeParamsLIZJ2, liveSharePackage3, activity).getQrShowInfo().c.iterator();
                while (it3.hasNext()) {
                    QrAdapterChannelModel qrAdapterChannelModel2 = new QrAdapterChannelModel(it3.next());
                    if (qrAdapterChannelModel2.LJI()) {
                        channelList.add(qrAdapterChannelModel2);
                    }
                }
            }
        }
        C1066890dlE c1066890dlE = new C1066890dlE(new C1067900dmr(20, 0, 20, 0), 3);
        VisualMode uiMode = VisualMode.night;
        int key = ChannelUiKey.LANDSCAPE_UI_TYPE_V2.getKey();
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(uiMode, "uiMode");
        for (AbstractC1069140dor abstractC1069140dor2 : channelList) {
            boolean z = abstractC1069140dor2 instanceof InterfaceC1064730dhk;
            if (z) {
                if (abstractC1069140dor2 != null) {
                    abstractC1069140dor2.LIZ(uiMode);
                }
                if (z && abstractC1069140dor2 != null) {
                    abstractC1069140dor2.LJ(key);
                }
            }
            if ((abstractC1069140dor2 instanceof AbstractC1069140dor) && abstractC1069140dor2 != null) {
                c1066890dlE.LIZIZ(-1, abstractC1069140dor2);
            }
        }
        r5.LJII(R.id.u_u_res_0x7f0a8b9d, c1066890dlE);
        LandscapeShareDialogPanel landscapeShareDialogPanelLJIILL = ShareFeedImpl.LJJI().LJIILL(activity, R.style.__res_0x7f120740, r5);
        final LifecycleDialogFragment lifecycleDialogFragment = new LifecycleDialogFragment();
        lifecycleDialogFragment.setDialog(landscapeShareDialogPanelLJIILL);
        AbstractC1069060doj abstractC1069060doj = r5.l;
        if (abstractC1069060doj != null) {
            abstractC1069060doj.LIZLLL(landscapeShareDialogPanelLJIILL);
            abstractC1069060doj.LIZLLL = lifecycleDialogFragment;
            HashMap<String, Object> map = abstractC1069060doj.LJ;
            final LiveSharePackage liveSharePackage4 = (LiveSharePackage) sharePackage;
            final ShareQrCodeParams shareQrCodeParamsLIZJ3 = C20651915ko.LIZJ(liveSharePackage4);
            map.put("qr_code_listener", new C1090390eN8() { // from class: X.0eL3
                @Override // X.C1090390eN8
                public final void LIZJ() {
                    ShareQrCodeParams shareQrCodeParams = shareQrCodeParamsLIZJ3;
                    if (shareQrCodeParams != null) {
                        shareQrCodeParams.LJI(liveSharePackage4, null);
                    }
                }

                @Override // X.C1090390eN8
                public final void LIZIZ(String key2) {
                    Intrinsics.checkNotNullParameter(key2, "key");
                    ShareQrCodeParams shareQrCodeParams = shareQrCodeParamsLIZJ3;
                    if (shareQrCodeParams != null) {
                        shareQrCodeParams.LJIIZILJ(liveSharePackage4, key2);
                    }
                }

                @Override // X.C1090390eN8
                public final void LJ(String key2) {
                    Intrinsics.checkNotNullParameter(key2, "key");
                    ShareQrCodeParams shareQrCodeParams = shareQrCodeParamsLIZJ3;
                    if (shareQrCodeParams != null) {
                        shareQrCodeParams.LJIJ(liveSharePackage4, key2);
                    }
                }
            });
        }
        lifecycleDialogFragment.init(activity, null, new ALambdaS908S0100000_24(lifecycleDialogFragment, 585));
        lifecycleDialogFragment.setDialogFragmentLifecycleListener(new C1088830eKc() { // from class: X.0eKZ
            public final String LIZ;

            @Override // X.C1088830eKc
            public final void LIZ() {
                SharePackage sharePackageLIZIZ2;
                String str = this.LIZ;
                AbstractC1069060doj abstractC1069060doj2 = r5.l;
                if (abstractC1069060doj2 != null) {
                    sharePackageLIZIZ2 = abstractC1069060doj2.LIZIZ();
                } else {
                    sharePackageLIZIZ2 = null;
                }
                C1088820eKb.LIZIZ(str, sharePackageLIZIZ2, lifecycleDialogFragment);
            }

            @Override // X.C1088830eKc
            public final void LIZIZ(DialogInterface dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                C1088820eKb.LIZ(sharePackage, this.LIZ);
            }

            {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("QrCodeSharePanel:");
                sb2.append(hashCode());
                this.LIZ = StringBuilderCache.release(sb2);
            }
        });
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        lifecycleDialogFragment.show(supportFragmentManager, "SHARE_QR_PANEL");
    }
}
