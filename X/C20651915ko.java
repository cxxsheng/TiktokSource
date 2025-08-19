package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.hostbusiness.MarqueeQrCodeShareParams;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.SummerLiveSharePanelParams;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20651915ko {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(LiveSharePackage sharePackage) {
        InterfaceC1618870s7W interfaceC1618870s7W;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (sharePackage.a.getLiveQrCodeConfig().LIZ == 2) {
            return Math.min(sharePackage.a.getLiveQrCodeConfig().LIZJ.size(), sharePackage.a.getLiveQrCodeConfig().LIZLLL.size());
        }
        C1484740odB liveQrCodeConfig = sharePackage.a.getLiveQrCodeConfig();
        if (liveQrCodeConfig != null && (interfaceC1618870s7W = liveQrCodeConfig.LJ) != null) {
            return interfaceC1618870s7W.LJIIJ();
        }
        return 0;
    }

    public static ShareQrCodeParams LIZJ(LiveSharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1484740odB liveQrCodeConfig = sharePackage.a.getLiveQrCodeConfig();
        if (liveQrCodeConfig != null && liveQrCodeConfig.LIZ == 2) {
            return SummerLiveSharePanelParams.INSTANCE;
        }
        MarqueeQrCodeShareParams marqueeQrCodeShareParamsLJJLI = LiveOuterService.LLLLLLIL().LJJLI();
        if (marqueeQrCodeShareParamsLJJLI instanceof ShareQrCodeParams) {
            return marqueeQrCodeShareParamsLJJLI;
        }
        return null;
    }

    public static ShareQrcodeConfig LIZ(int i, final ShareQrCodeParams params, final LiveSharePackage sharePackage, Context context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        QrShowInfo qrShowInfoLJIIL = params.LJIIL(C1280360jJX.LIZIZ(context), sharePackage);
        qrShowInfoLJIIL.getClass();
        C20651215kh c20651215kh = new C20651215kh(new AbstractC20650415kZ() { // from class: X.15kl
            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZIZ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return params.LJIILJJIL(config, sharePackage);
            }

            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return params.LJIILL(config, sharePackage);
            }

            @Override // X.AbstractC20650415kZ
            public final void LJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startShare config ");
                sb.append(config);
                CrashlyticsWrapper.log("LoopBuilder", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZLLL(ShareQrcodeConfig config, String viewType) {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(viewType, "viewType");
                return params.LJIILLIIL(config, sharePackage, viewType);
            }
        });
        Bundle bundle = new Bundle();
        c20651215kh.LJIIIIZZ = bundle;
        bundle.putInt("page_pos", i);
        c20651215kh.LIZIZ = sharePackage.e;
        c20651215kh.LJIIJ = sharePackage.getIdentifier();
        Map<C20650815kd, Integer> mapLJIIIZ = params.LJIIIZ(sharePackage, c20651215kh.LJIIIIZZ);
        Intrinsics.checkNotNullParameter(mapLJIIIZ, "<set-?>");
        c20651215kh.LJ = mapLJIIIZ;
        QrCodeMessage qrCodeMessageLJIIJJI = params.LJIIJJI(sharePackage, c20651215kh.LJIIIIZZ);
        Intrinsics.checkNotNullParameter(qrCodeMessageLJIIJJI, "<set-?>");
        c20651215kh.LIZJ = qrCodeMessageLJIIJJI;
        c20651215kh.LJIIJJI = sharePackage.getExtras().getString("enter_from");
        c20651215kh.LIZLLL = qrShowInfoLJIIL;
        Activity activityLIZIZ = C1280360jJX.LIZIZ(context);
        Intrinsics.checkNotNullParameter(activityLIZIZ, "<set-?>");
        c20651215kh.LJFF = activityLIZIZ;
        c20651215kh.LJI = Integer.valueOf(sharePackage.getExtras().getInt("SHARE_QR_TYPE", 1));
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"preview_card", "default"});
        Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
        c20651215kh.LJII = listListOf;
        QrShowInfo qrShowInfo = c20651215kh.LIZLLL;
        QRCodeInfo qRCodeInfoLIZIZ = null;
        if (qrShowInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrShowInfo");
            qrShowInfo = null;
        }
        qrShowInfo.b = true;
        ShareQrcodeConfig shareQrcodeConfig = new ShareQrcodeConfig(c20651215kh);
        String string = sharePackage.a.getExtras().getString("downgrade_share_info");
        if (string != null) {
            qRCodeInfoLIZIZ = C20652115kq.LIZ(string).LIZIZ();
        }
        shareQrcodeConfig.LJI = qRCodeInfoLIZIZ;
        return shareQrcodeConfig;
    }
}
