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
import com.bytedance.android.shopping.inflow.promo.data.repo.PromoFeedActivityRepository;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQN, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DQN implements IECRouter {
    public boolean LIZ;
    public ECLoadingDialog LIZIZ;
    public final TransmitHandler LIZJ;

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final String schema() {
        return "ec_inflow_activity_product_feed";
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean supportDeepLink() {
        return IECRouter.DefaultImpls.supportDeepLink(this);
    }

    public C0DQN() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PromoProductFeedRouter_<init>_handler");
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
        this.LIZJ.postDelayed(new Runnable() { // from class: X.0DQP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0DQN c0dqn = this.a;
                if (c0dqn.LIZ) {
                    ECLoadingDialog eCLoadingDialog = new ECLoadingDialog(context, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCLoadingDialog);
                    c0dqn.LIZIZ = eCLoadingDialog;
                }
            }
        }, 1000L);
        InFeedParams inFeedParamsLIZ = C0DPE.LIZ(3, uri);
        if (inFeedParamsLIZ.getDisplay() == 0) {
            InFeedCardRepository inFeedCardRepositoryLIZLLL = C0DQM.LIZLLL(inFeedParamsLIZ);
            PromoFeedActivityRepository promoFeedActivityRepositoryLIZIZ = C343040DQd.LIZIZ(inFeedParamsLIZ);
            inFeedCardRepositoryLIZLLL.LJJIFFI(new ALambdaS230S0300000_7(this, context, inFeedParamsLIZ, 28));
            inFeedCardRepositoryLIZLLL.LJJI(false);
            promoFeedActivityRepositoryLIZIZ.LJJ();
            String activityBg = inFeedParamsLIZ.getActivityBg();
            if (activityBg != null && activityBg.length() != 0) {
                ECUrlModel eCUrlModel = new ECUrlModel();
                eCUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(activityBg));
                ECFrescoHelper.requestImage(eCUrlModel, new ECFrescoHelper.Callback() { // from class: X.0DQQ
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
        } else {
            InFeedCardListStyleRepository inFeedCardListStyleRepositoryLIZIZ = C0DQM.LIZIZ(inFeedParamsLIZ);
            PromoFeedActivityRepository promoFeedActivityRepositoryLIZIZ2 = C343040DQd.LIZIZ(inFeedParamsLIZ);
            inFeedCardListStyleRepositoryLIZIZ.LJJ(new ALambdaS230S0300000_7(this, context, inFeedParamsLIZ, 29));
            Integer outerCardType = inFeedParamsLIZ.getOuterCardType();
            if (outerCardType != null && outerCardType.intValue() == 0) {
                promoFeedActivityRepositoryLIZIZ2.LJJ();
                return true;
            }
        }
        return true;
    }
}
