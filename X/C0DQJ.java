package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.router.IECRouter;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.feed.view.ECLoadingDialog;
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardListStyleRepository;
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardRepository;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQJ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DQJ implements IECRouter {
    public boolean LIZ;
    public ECLoadingDialog LIZIZ;
    public final TransmitHandler LIZJ;

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final String schema() {
        return "ec_inflow_theme_product_feed";
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean supportDeepLink() {
        return IECRouter.DefaultImpls.supportDeepLink(this);
    }

    public C0DQJ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThemeFeedRouter_<init>_handler");
        this.LIZJ = transmitHandler;
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean open(final Context context, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (this.LIZ) {
            return false;
        }
        this.LIZ = true;
        this.LIZJ.postDelayed(new Runnable() { // from class: X.0DQK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0DQJ c0dqj = this.a;
                if (c0dqj.LIZ) {
                    ECLoadingDialog eCLoadingDialog = new ECLoadingDialog(context, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCLoadingDialog);
                    c0dqj.LIZIZ = eCLoadingDialog;
                }
            }
        }, 1000L);
        InFeedParams inFeedParamsLIZ = C0DPE.LIZ(2, uri);
        if (inFeedParamsLIZ.getDisplay() == 0) {
            InFeedCardRepository inFeedCardRepositoryLIZLLL = C0DQM.LIZLLL(inFeedParamsLIZ);
            C342330DNk.LIZ.put("ec_perf_duration_mall_theme_feed", C0E5M.LIZ.create("ec_perf_duration_mall_theme_feed"));
            C342330DNk.LIZIZ.put("ec_perf_duration_mall_theme_feed", new LinkedHashMap());
            C342330DNk.LIZ(System.currentTimeMillis(), "initial");
            inFeedCardRepositoryLIZLLL.LJJIFFI(new ALambdaS230S0300000_7(this, context, inFeedParamsLIZ, 30));
            inFeedCardRepositoryLIZLLL.LJJI(false);
            String themeBg = inFeedParamsLIZ.getThemeBg();
            if (themeBg != null && themeBg.length() != 0) {
                ECUrlModel eCUrlModel = new ECUrlModel();
                eCUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(themeBg));
                ECFrescoHelper.requestImage(eCUrlModel, new ECFrescoHelper.Callback() { // from class: X.0DQL
                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                    public final void onFailure(Exception exc) {
                    }

                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                    public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                        if (dataSource != null) {
                            dataSource.close();
                        }
                    }
                });
            }
            return true;
        }
        InFeedCardListStyleRepository inFeedCardListStyleRepositoryLIZIZ = C0DQM.LIZIZ(inFeedParamsLIZ);
        C342330DNk.LIZ.put("ec_perf_duration_mall_theme_feed", C0E5M.LIZ.create("ec_perf_duration_mall_theme_feed"));
        C342330DNk.LIZIZ.put("ec_perf_duration_mall_theme_feed", new LinkedHashMap());
        C342330DNk.LIZ(System.currentTimeMillis(), "initial");
        inFeedCardListStyleRepositoryLIZIZ.LJJ(new ALambdaS230S0300000_7(this, context, inFeedParamsLIZ, 31));
        return true;
    }
}
