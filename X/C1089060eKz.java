package X;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.qrcode.ShareQrDialog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089060eKz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final ShareQrCodeParams shareQrCodeParams, final ShareQrcodeConfig config, final C1069070dok model, final LiveSharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!Intrinsics.areEqual(((LinkedHashMap) config.LJII).get("download_finish"), Boolean.TRUE)) {
            DuxToast.showToast(config.getContext(), "图片加载失败，请稍后再试", (Drawable) null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadSuccess config ");
        sb.append(config);
        sb.append(" model ");
        sb.append(model);
        CrashlyticsWrapper.log("LoopHelper", StringBuilderCache.release(sb));
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0eLD
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                ShareQrDialog shareQrDialogLIZ;
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                AbsFragmentInfer dialogFragment;
                Dialog dialog = model.e;
                if (dialog != null) {
                    dialog.dismiss();
                }
                AbstractC1069060doj abstractC1069060doj = model.l;
                InterfaceC2256481DDn interfaceC2256481DDn = null;
                if (abstractC1069060doj != null) {
                    ShareQrcodeConfig shareQrcodeConfig = config;
                    final ShareQrCodeParams shareQrCodeParams2 = shareQrCodeParams;
                    final SharePackage sharePackage2 = sharePackage;
                    shareQrDialogLIZ = C1088910eKk.LIZ(shareQrcodeConfig.getContext(), shareQrcodeConfig, new C1090390eN8() { // from class: X.0eLE
                        @Override // X.C1090390eN8
                        public final void LIZJ() {
                            C20675815of.LIZJ(sharePackage2, "two_level", false);
                        }

                        @Override // X.C1090390eN8
                        public final void LIZIZ(String key) {
                            Intrinsics.checkNotNullParameter(key, "key");
                            ShareQrCodeParams shareQrCodeParams3 = shareQrCodeParams2;
                            if (shareQrCodeParams3 != null) {
                                shareQrCodeParams3.LJIIZILJ(sharePackage2, key);
                            }
                        }

                        @Override // X.C1090390eN8
                        public final void LJ(String key) {
                            Intrinsics.checkNotNullParameter(key, "key");
                            ShareQrCodeParams shareQrCodeParams3 = shareQrCodeParams2;
                            if (shareQrCodeParams3 != null) {
                                shareQrCodeParams3.LJIJ(sharePackage2, key);
                            }
                        }
                    }, abstractC1069060doj);
                } else {
                    shareQrDialogLIZ = 0;
                }
                config.getDymModel().setDialog(shareQrDialogLIZ);
                config.getQrShowInfo().setQrDataLoadFinish(true);
                if (shareQrDialogLIZ != 0) {
                    AbsFragmentInfer absFragmentInfer = new AbsFragmentInfer();
                    absFragmentInfer.setDialog(shareQrDialogLIZ);
                    C2256571DDw c2256571DDw = C2256571DDw.LIZIZ;
                    if (shareQrDialogLIZ instanceof InterfaceC2256481DDn) {
                        interfaceC2256481DDn = shareQrDialogLIZ;
                    }
                    absFragmentInfer.setIsNeedCloseByConfigChange(c2256571DDw.LJIILL(interfaceC2256481DDn));
                    shareQrDialogLIZ.setDiaFragment(absFragmentInfer);
                    AbstractC1069060doj abstractC1069060doj2 = shareQrDialogLIZ.getPanelModel().l;
                    if (abstractC1069060doj2 != null) {
                        abstractC1069060doj2.LIZLLL(shareQrDialogLIZ);
                        abstractC1069060doj2.LIZLLL = shareQrDialogLIZ.getDialogFragment();
                    }
                    Activity activity = config.getContext();
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (dialogFragment = shareQrDialogLIZ.getDialogFragment()) != null) {
                        dialogFragment.show(supportFragmentManager, "qr_panel");
                    }
                    shareQrDialogLIZ.anim(true);
                }
            }
        });
    }
}
