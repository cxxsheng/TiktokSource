package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.hostbusiness.MarqueeQrCodeShareParams;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LifecycleDialogFragment;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel;
import com.ss.android.ugc.aweme.shareplatform.ui.ShareDialogPanelWithPad;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eS0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093410eS0 {
    public static final C1093410eS0 LIZ = new C1093410eS0();

    public static SharePanelModel LIZ(C1086920eHX c1086920eHX, AbstractC1082920eB5 abstractC1082920eB5) {
        if (abstractC1082920eB5.LJI() == 35) {
            return ShareFeedImpl.LJJI().LJJ(c1086920eHX);
        }
        c1086920eHX.LJFF.getExtras().putString("panel_name", "share_3row_panel");
        return ShareFeedImpl.LJJI().LIZIZ(c1086920eHX);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [com.ss.android.ugc.aweme.share.config.QrCodeDynamicModel] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.app.Dialog] */
    /* JADX WARN: Type inference failed for: r2v7, types: [X.0eTV, com.ss.android.ugc.aweme.share.qrcode.ShareQrDialog] */
    public static void LIZIZ(final Activity activity, final SharePanelModel model, Function1 cb) {
        SharePackage sharePackageLIZIZ;
        int iLJIIIIZZ;
        Bundle extras;
        ShareDialogPanelWithPad shareDialogPanelWithPadLJJJ;
        LiveSharePackage liveSharePackage;
        ShareParams shareParams;
        C1484740odB liveQrCodeConfig;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(cb, "cb");
        AbstractC1069060doj abstractC1069060doj = model.l;
        if (abstractC1069060doj != null) {
            sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
        } else {
            sharePackageLIZIZ = null;
        }
        AbstractC1069060doj abstractC1069060doj2 = model.l;
        Intrinsics.checkNotNull(abstractC1069060doj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.ShareCommonModel");
        AbstractC1082920eB5 abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj2;
        SharePackage sharePackageLIZIZ2 = abstractC1082920eB5.LIZIZ();
        Intrinsics.checkNotNull(sharePackageLIZIZ2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
        ShareParams shareParams2 = ((LiveSharePackage) sharePackageLIZIZ2).a;
        Bundle extras2 = sharePackageLIZIZ2.getExtras();
        ExtraKey extraKey = ExtraKey.isLandscapeFirst;
        if (extras2.getBoolean(extraKey.getValue(), false)) {
            iLJIIIIZZ = R.style.__res_0x7f12073f;
        } else if (!shareParams2.isHideDim() && !C20675515oc.LIZ(shareParams2) && shareParams2.getShareSubScene() != ShareSubScene.LiveMatchMoment) {
            if (sharePackageLIZIZ2.getExtras().getBoolean("poster_share_has_dimming")) {
                iLJIIIIZZ = R.style.__res_0x7f12073c;
            } else {
                iLJIIIIZZ = R.style.__res_0x7f120718;
            }
        } else {
            iLJIIIIZZ = R.style.__res_0x7f12093e;
        }
        if (!Intrinsics.areEqual(abstractC1082920eB5.LJFF(), "qr_code_review") && !sharePackageLIZIZ2.getExtras().getBoolean(extraKey.getValue(), false)) {
            iLJIIIIZZ = PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(iLJIIIIZZ, false);
        }
        if ((sharePackageLIZIZ instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackageLIZIZ) != null && (shareParams = liveSharePackage.a) != null && (liveQrCodeConfig = shareParams.getLiveQrCodeConfig()) != null && liveQrCodeConfig.LIZ == 4) {
            AbstractC1069060doj abstractC1069060doj3 = model.l;
            Intrinsics.checkNotNull(abstractC1069060doj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.ShareCommonModel");
            AbstractC1082920eB5 abstractC1082920eB52 = (AbstractC1082920eB5) abstractC1069060doj3;
            SharePackage sharePackageLIZIZ3 = abstractC1082920eB52.LIZIZ();
            Intrinsics.checkNotNull(sharePackageLIZIZ3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
            final LiveSharePackage liveSharePackage2 = (LiveSharePackage) sharePackageLIZIZ3;
            final MarqueeQrCodeShareParams marqueeQrCodeShareParamsLJJLI = LiveOuterService.LLLLLLIL().LJJLI();
            if (!(marqueeQrCodeShareParamsLJJLI instanceof ShareQrCodeParams)) {
                marqueeQrCodeShareParamsLJJLI = null;
            }
            Intrinsics.checkNotNull(marqueeQrCodeShareParamsLJJLI);
            QrShowInfo qrShowInfoLJIIL = marqueeQrCodeShareParamsLJJLI.LJIIL(activity, liveSharePackage2);
            final InterfaceC1084240eDD interfaceC1084240eDD = model.LJIIJ().LJII;
            C20651215kh c20651215kh = new C20651215kh(new AbstractC20650415kZ() { // from class: X.0eTT
                @Override // X.AbstractC20650415kZ
                public final void LJ(ShareQrcodeConfig config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                }

                @Override // X.AbstractC20650415kZ
                public final ViewGroup LIZIZ(ShareQrcodeConfig config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    ShareQrCodeParams shareQrCodeParams = marqueeQrCodeShareParamsLJJLI;
                    if (shareQrCodeParams != null) {
                        return shareQrCodeParams.LJIILJJIL(config, liveSharePackage2);
                    }
                    return null;
                }

                @Override // X.AbstractC20650415kZ
                public final ViewGroup LIZJ(ShareQrcodeConfig config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    ShareQrCodeParams shareQrCodeParams = marqueeQrCodeShareParamsLJJLI;
                    if (shareQrCodeParams != null) {
                        return shareQrCodeParams.LJIILL(config, liveSharePackage2);
                    }
                    return null;
                }
            });
            c20651215kh.LIZIZ = abstractC1082920eB52.LJI();
            c20651215kh.LIZIZ(marqueeQrCodeShareParamsLJJLI.LJIIIIZZ(liveSharePackage2));
            c20651215kh.LIZLLL(marqueeQrCodeShareParamsLJJLI.LJIIJ(liveSharePackage2));
            c20651215kh.LIZJ(qrShowInfoLJIIL);
            c20651215kh.LJIIJ = liveSharePackage2.getIdentifier();
            c20651215kh.LJIIJJI = liveSharePackage2.getExtras().getString("enter_from");
            c20651215kh.LIZ(activity);
            final ShareQrcodeConfig shareQrcodeConfig = new ShareQrcodeConfig(c20651215kh);
            final ?? LIZ2 = C1088910eKk.LIZ(activity, shareQrcodeConfig, new C1090390eN8() { // from class: X.0eL4
                @Override // X.C1090390eN8
                public final void LIZ() {
                    InterfaceC1084240eDD interfaceC1084240eDD2 = interfaceC1084240eDD;
                    if (interfaceC1084240eDD2 != null) {
                        interfaceC1084240eDD2.LIZ(activity, liveSharePackage2);
                    }
                }

                @Override // X.C1090390eN8
                public final void LIZJ() {
                    ShareQrCodeParams shareQrCodeParams = marqueeQrCodeShareParamsLJJLI;
                    if (shareQrCodeParams != null) {
                        shareQrCodeParams.LJI(liveSharePackage2, null);
                    }
                }

                @Override // X.C1090390eN8
                public final void LJ(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    ShareQrCodeParams shareQrCodeParams = marqueeQrCodeShareParamsLJJLI;
                    if (shareQrCodeParams != null) {
                        shareQrCodeParams.LJIJ(liveSharePackage2, key);
                    }
                }

                @Override // X.C1090390eN8
                public final void LIZIZ(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    InterfaceC1084240eDD interfaceC1084240eDD2 = interfaceC1084240eDD;
                    if (interfaceC1084240eDD2 != null) {
                        interfaceC1084240eDD2.onChannelShare(key, true, liveSharePackage2, activity);
                    }
                    liveSharePackage2.getExtras().putString("click_button", key);
                    ShareQrCodeParams shareQrCodeParams = marqueeQrCodeShareParamsLJJLI;
                    if (shareQrCodeParams != null) {
                        shareQrCodeParams.LJ(liveSharePackage2, null);
                    }
                    ShareQrCodeParams shareQrCodeParams2 = marqueeQrCodeShareParamsLJJLI;
                    if (shareQrCodeParams2 != null) {
                        shareQrCodeParams2.LJIIZILJ(liveSharePackage2, key);
                    }
                }
            }, abstractC1082920eB52);
            shareQrcodeConfig.getDymModel().setDialog(LIZ2);
            ShareQrCodeManager.LIZIZ(shareQrcodeConfig, new AbstractC20650215kX() { // from class: X.0eS1
                @Override // X.AbstractC20650215kX
                public final void LIZ(int i, boolean z) {
                    ShareQrCodeParams shareQrCodeParams = marqueeQrCodeShareParamsLJJLI;
                    if (shareQrCodeParams != null) {
                        shareQrCodeParams.LJIJJLI(shareQrcodeConfig, i, z, liveSharePackage2);
                    }
                    if (z) {
                        LIZ2.anim(false);
                    }
                }

                @Override // X.AbstractC20650215kX
                public final void LIZIZ(int i, boolean z) {
                    ShareQrCodeParams shareQrCodeParams = marqueeQrCodeShareParamsLJJLI;
                    if (shareQrCodeParams != null) {
                        shareQrCodeParams.LJIL(shareQrcodeConfig, i, z, liveSharePackage2);
                    }
                    if (z) {
                        shareQrcodeConfig.getQrShowInfo().setQrDataLoadFinish(true);
                        LIZ2.anim(true);
                    }
                }
            });
            shareDialogPanelWithPadLJJJ = LIZ2;
        } else if (sharePackageLIZIZ != null && (extras = sharePackageLIZIZ.getExtras()) != null && extras.getBoolean(extraKey.getValue(), false)) {
            shareDialogPanelWithPadLJJJ = ShareUtilImpl.LJJJLIIL().LJJJ(activity, iLJIIIIZZ, model);
        } else if (Intrinsics.areEqual(abstractC1082920eB5.LJFF(), "qr_code_review")) {
            ?? commonShareDialogPanel = new CommonShareDialogPanel(activity, null, iLJIIIIZZ, false);
            commonShareDialogPanel.needNotSlideDismiss();
            CommonShareDialogPanel.init$default(commonShareDialogPanel, model, 0, 2, null);
            shareDialogPanelWithPadLJJJ = commonShareDialogPanel;
        } else {
            ShareDialogPanelWithPad shareDialogPanelWithPad = new ShareDialogPanelWithPad(activity, null, iLJIIIIZZ);
            CommonShareDialogPanel.init$default(shareDialogPanelWithPad, model, 0, 2, null);
            shareDialogPanelWithPadLJJJ = shareDialogPanelWithPad;
        }
        final LifecycleDialogFragment lifecycleDialogFragment = new LifecycleDialogFragment();
        lifecycleDialogFragment.setDialog(shareDialogPanelWithPadLJJJ);
        lifecycleDialogFragment.setDialogFragmentLifecycleListener(new C1088830eKc() { // from class: X.0eKa
            public final String LIZ;

            @Override // X.C1088830eKc
            public final void LIZ() {
                SharePackage sharePackageLIZIZ4;
                AbstractC1069060doj abstractC1069060doj4 = model.l;
                if (abstractC1069060doj4 != null && (sharePackageLIZIZ4 = abstractC1069060doj4.LIZIZ()) != null) {
                    C1088820eKb.LIZIZ(this.LIZ, sharePackageLIZIZ4, lifecycleDialogFragment);
                }
            }

            @Override // X.C1088830eKc
            public final void LIZIZ(DialogInterface dialog) {
                SharePackage sharePackageLIZIZ4;
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                AbstractC1069060doj abstractC1069060doj4 = model.l;
                if (abstractC1069060doj4 != null && (sharePackageLIZIZ4 = abstractC1069060doj4.LIZIZ()) != null) {
                    C1088820eKb.LIZ(sharePackageLIZIZ4, this.LIZ);
                }
            }

            {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveSharePanel:");
                sb.append(hashCode());
                this.LIZ = StringBuilderCache.release(sb);
            }
        });
        lifecycleDialogFragment.init(activity, null, new ALambdaS497S0200000_24((AbsFragmentInfer) lifecycleDialogFragment, (AbsFragmentInfer) cb, (Function1<? super Dialog, Unit>) 129));
        FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        lifecycleDialogFragment.show(supportFragmentManager, "SHARE_PANEL");
    }
}
