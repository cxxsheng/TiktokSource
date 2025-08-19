package Y;

import X.C1002310c54;
import X.C1015870cQw;
import X.C1087470eIQ;
import X.C1320800kMl;
import X.C1354850lFg;
import X.C16B1;
import X.C16DU;
import X.C16EO;
import X.C16LP;
import X.C1723450uqC;
import X.C1909180zfl;
import X.C20648815kJ;
import X.C20707215tj;
import X.C20715015uz;
import X.C20728915xE;
import X.C207564163z;
import X.C207613165w;
import X.C207688168t;
import X.C207715169u;
import X.C20816316Ra;
import X.C20816416Rb;
import X.C20850216bh;
import X.C2222081BrH;
import X.C2266301DgP;
import X.InterfaceC20649215kN;
import X.InterfaceC207680168l;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.EventType;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.host.poi.plugin.pdp.delivery.DeliveryGoodsDetailPrefetchDataManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.task.ToolsPluginServiceTask;
import com.ss.android.ugc.aweme.closefriends.feed.ui.CloseFriendsMomentPhotosPresenter;
import com.ss.android.ugc.aweme.commercialize.anchor.BaseAnchorListManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.api.AwemeStatsApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.ui.bottom.widget.helper.PoiFeedHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.skyeye.SkyEyeBarLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.miniapp_impl.address.AddressApi;
import com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageNavigationBar;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor;
import com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor$mobAnchorClick$1$1;
import com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor$mobAnchorShow$1$1;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel;
import com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.profile.cover.VideoDownloadHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.view.QRCodeWebViewDialog;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.share.fe.method.AwemeIdShareChannel;
import com.ss.android.ugc.aweme.share.utils.ExternalServiceManager;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.ui.common.PublishActivity;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniEditActivity;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.ugc.aweme.creation.BizData;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ACallableS429S0100000_42 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return call$25(this);
            case 26:
                return call$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return call$27(this);
            case 28:
                return call$28(this);
            case 29:
                return call$29(this);
            default:
                return null;
        }
    }

    public static final Object call$15(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        ((BaseAnchorV2) aCallableS429S0100000_42.l0).LJJIIZI();
        return null;
    }

    public static final Object call$19(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        ((PopupToast) aCallableS429S0100000_42.l0).hidePopupToast();
        return null;
    }

    public static final Object call$2(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        DeliveryGoodsDetailPrefetchDataManager deliveryGoodsDetailPrefetchDataManager = DeliveryGoodsDetailPrefetchDataManager.LIZ;
        DitoPage ditoPage = (DitoPage) aCallableS429S0100000_42.l0;
        deliveryGoodsDetailPrefetchDataManager.getClass();
        DeliveryGoodsDetailPrefetchDataManager.LJIIIZ(ditoPage);
        return Unit.INSTANCE;
    }

    public static final Object call$20(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        return DetailFeedManager.LIZLLL(((AwemeIdShareChannel) aCallableS429S0100000_42.l0).b, "");
    }

    public static final Object call$23(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager deliveryGoodsDetailPrefetchDataManager = com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LIZ;
        com.bytedance.ies.ugc.aweme.dito.data.DitoPage ditoPage = (com.bytedance.ies.ugc.aweme.dito.data.DitoPage) aCallableS429S0100000_42.l0;
        deliveryGoodsDetailPrefetchDataManager.getClass();
        com.ss.android.ugc.aweme.trade.goods.biz.delivery.prefetch.DeliveryGoodsDetailPrefetchDataManager.LJIIIZ(ditoPage);
        return Unit.INSTANCE;
    }

    public static final Object call$24(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        ((C20816316Ra) aCallableS429S0100000_42.l0).LJJJLIIL(8);
        return Unit.INSTANCE;
    }

    public static final Object call$25(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        ((C20816316Ra) aCallableS429S0100000_42.l0).LJJJLIIL(8);
        return Unit.INSTANCE;
    }

    public static final Object call$26(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        final ToolsPluginServiceTask toolsPluginServiceTask = (ToolsPluginServiceTask) aCallableS429S0100000_42.l0;
        ExternalServiceManager.Companion.LIZIZ(new C20707215tj() { // from class: X.15ti
            @Override // X.C20707215tj
            public final void LIZ() {
                CrashlyticsWrapper.log(4, "ToolsPluginServiceTask", "加载工具线插件完成");
                C20707215tj c20707215tj = toolsPluginServiceTask.LIZ;
                if (c20707215tj != null) {
                    c20707215tj.LIZ();
                }
            }

            @Override // X.C20707215tj
            public final void LIZIZ() {
                CrashlyticsWrapper.log(6, "ToolsPluginServiceTask", "加载工具线插件失败");
                C20707215tj c20707215tj = toolsPluginServiceTask.LIZ;
                if (c20707215tj != null) {
                    c20707215tj.LIZIZ();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        ((C20816416Rb) aCallableS429S0100000_42.l0).LJJJJIZL(8);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        ((C20816416Rb) aCallableS429S0100000_42.l0).LJJJJIZL(8);
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        ((BaseAnchorListManager) aCallableS429S0100000_42.l0).LJIILJJIL();
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        return DetailFeedManager.LIZLLL(((C16LP) aCallableS429S0100000_42.l0).getItemId(), "");
    }

    public static final Object call$0(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        int i;
        boolean zLIZIZ = ((InterfaceC20649215kN) aCallableS429S0100000_42.l0).LIZIZ();
        C20648815kJ c20648815kJ = C20648815kJ.LIZ;
        if (zLIZIZ) {
            i = C20648815kJ.LIZJ;
        } else {
            i = C20648815kJ.LIZLLL;
        }
        c20648815kJ.getClass();
        C20648815kJ.LJI = i;
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        FileHelper.LJIJJ(C20715015uz.LIZ());
        FileHelper.LIZIZ(((C2222081BrH) aCallableS429S0100000_42.l0).LIZLLL.getVideoPath(), C20715015uz.LIZ());
        return null;
    }

    public static final Object call$16(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        ((VideoDownloadHelper) aCallableS429S0100000_42.l0).LIZ();
        Activity activity = ((VideoDownloadHelper) aCallableS429S0100000_42.l0).a;
        DmtToast.makeNegativeToast(activity, activity.getString(R.string.__res_0x7f112620)).show();
        return Unit.INSTANCE;
    }

    public static final Object call$27(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        String name = ((InterfaceC207680168l) aCallableS429S0100000_42.l0).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        JSONObject json = ((InterfaceC207680168l) aCallableS429S0100000_42.l0).toJson();
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C1002310c54.LIZLLL(name, json);
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        ((BaseAnchorListManager) aCallableS429S0100000_42.l0).getClass();
        if (BaseAnchorListManager.LJIIIIZZ()) {
            ((BaseAnchorListManager) aCallableS429S0100000_42.l0).LJIILJJIL();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        if (!((SkyEyeBarLogic) aCallableS429S0100000_42.l0).tryHandleSkyEyeSecurityProblem(C1723450uqC.LIZ().LJII(((SkyEyeBarLogic) aCallableS429S0100000_42.l0).sessionInfo.getConversationId()), (SkyEyeBarLogic) aCallableS429S0100000_42.l0) && ((SkyEyeBarLogic) aCallableS429S0100000_42.l0).checkPriorityState() == -1) {
            IMLog.i("skyEye init to hide");
            ((SkyEyeBarLogic) aCallableS429S0100000_42.l0).requestToHide();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$18(Y.ACallableS429S0100000_42 r14) {
        /*
            r6 = 0
            java.lang.Object r0 = r14.l0     // Catch: java.lang.Throwable -> L11
            com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog r0 = (com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog) r0     // Catch: java.lang.Throwable -> L11
            java.util.concurrent.CountDownLatch r3 = r0.qrCodeLatch     // Catch: java.lang.Throwable -> L11
            if (r3 == 0) goto L20
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L11
            r0 = 500(0x1f4, double:2.47E-321)
            r3.await(r0, r2)     // Catch: java.lang.Throwable -> L11
            goto L20
        L11:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.re.dou.sha.imp.bu.BusinessQRShareDialog$saveShareImg$1"
            java.lang.String r2 = "cal"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L5b
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L5b
        L20:
            java.lang.Object r2 = r14.l0
            com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog r2 = (com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog) r2
            r2.qrCodeLatch = r6
            boolean r0 = r2.mQrCodeImgLoadSuccess
            if (r0 != 0) goto L52
            com.bytedance.dux.toast.DuxToastV2 r3 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
            android.app.Activity r4 = r2.context
            r0 = 2131849976(0x7f1172f8, float:1.9333501E38)
            java.lang.CharSequence r5 = r4.getText(r0)
            r8 = 0
            r12 = 252(0xfc, float:3.53E-43)
            r7 = r6
            r9 = r8
            r10 = r6
            r11 = r8
            r13 = r6
            com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r0 = r14.l0
            com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog r0 = (com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog) r0
            boolean r0 = r0.isShowing()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r14.l0
            com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog r0 = (com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog) r0
            r0.dismiss()
        L51:
            return r6
        L52:
            android.graphics.Bitmap r1 = r2.bitMap
            int r0 = r2.bottomBmpHeight
            android.net.Uri r6 = r2.drawQrCode(r1, r0)
            return r6
        L5b:
            r1 = move-exception
            java.lang.Object r0 = r14.l0
            com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog r0 = (com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog) r0
            r0.qrCodeLatch = r6
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS429S0100000_42.call$18(Y.ACallableS429S0100000_42):java.lang.Object");
    }

    public static final Object call$21(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        BizData bizData;
        Map<String, String> passThrough;
        JSONObject jSONObjectLJJLIIJ;
        PublishActivity publishActivity = (PublishActivity) aCallableS429S0100000_42.l0;
        publishActivity.getClass();
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        PublishPageParams publishPageParams = publishActivity.c;
        if (publishPageParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageParams");
            publishPageParams = null;
        }
        Creation composerData = publishPageParams.a.getComposerData();
        if (composerData != null && (bizData = composerData.getBizData()) != null && (passThrough = bizData.getPassThrough()) != null && iPoiServiceLLJJJJLIIL != null && (jSONObjectLJJLIIJ = iPoiServiceLLJJJJLIIL.LJJLIIJ(passThrough)) != null) {
            BcmParams bcmParams = new BcmParams();
            try {
                bcmParams.put("life_alliance_task_id", jSONObjectLJJLIIJ.optString("life_task_id"));
                bcmParams.put("life_alliance_task_order_id", jSONObjectLJJLIIJ.optString("life_task_order_id"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.pub21", "addLifeBcmAndSchemaDiffParams", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            BcmSDK bcmSDK = BcmSDK.LIZIZ;
            PageFinder pageFinderVia = PageFinder.via(publishActivity);
            bcmSDK.getClass();
            BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
            if (iPoiServiceLLJJJJLIIL != null) {
                iPoiServiceLLJJJJLIIL.LLFF(jSONObjectLJJLIIJ);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$22(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        Creation creation;
        BizData bizData;
        Map<String, String> passThrough;
        JSONObject jSONObjectLJJLIIJ;
        InfiniEditActivity infiniEditActivity = (InfiniEditActivity) aCallableS429S0100000_42.l0;
        infiniEditActivity.getClass();
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        CreationData creationData = infiniEditActivity.k;
        if (creationData != null && (creation = creationData.getCreation()) != null && (bizData = creation.getBizData()) != null && (passThrough = bizData.getPassThrough()) != null && iPoiServiceLLJJJJLIIL != null && (jSONObjectLJJLIIJ = iPoiServiceLLJJJJLIIL.LJJLIIJ(passThrough)) != null) {
            BcmParams bcmParams = new BcmParams();
            try {
                bcmParams.put("life_alliance_task_id", jSONObjectLJJLIIJ.optString("life_task_id"));
                bcmParams.put("life_alliance_task_order_id", jSONObjectLJJLIIJ.optString("life_task_order_id"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.inf22", "alifbcp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            BcmSDK bcmSDK = BcmSDK.LIZIZ;
            PageFinder pageFinderVia = PageFinder.via(infiniEditActivity);
            bcmSDK.getClass();
            BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$28(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("is_long_item", 0);
        eventMapBuilder.appendParam("start_download", ((C20728915xE) aCallableS429S0100000_42.l0).LJJJJLL);
        eventMapBuilder.appendParam("impr_type", C16EO.LJIIJ(((C20728915xE) aCallableS429S0100000_42.l0).LJIJI));
        eventMapBuilder.appendParam("is_self_video", C1087470eIQ.LIZJ(((C20728915xE) aCallableS429S0100000_42.l0).LJIJI) ? 1 : 0);
        eventMapBuilder.appendParam("aweme_id", ((C20728915xE) aCallableS429S0100000_42.l0).LJIJI.getAid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_start", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.video.GalleryShareHelper", "com.ss.android.ugc.aweme.share.video.GalleryShareHelper$12", "call", "()Ljava/lang/Void;", "0");
        return null;
    }

    public static final Object call$29(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        long jLongValue;
        if (((C20850216bh) ((ACListenerS562S0100000_42) aCallableS429S0100000_42.l0).l0).a.getId() == null) {
            jLongValue = 0;
        } else {
            jLongValue = ((C20850216bh) ((ACListenerS562S0100000_42) aCallableS429S0100000_42.l0).l0).a.getId().longValue();
        }
        return AddressApi.LIZIZ(((C20850216bh) ((ACListenerS562S0100000_42) aCallableS429S0100000_42.l0).l0).a.getDistrictCode(), jLongValue, 2, ((C20850216bh) ((ACListenerS562S0100000_42) aCallableS429S0100000_42.l0).l0).a.getName(), ((C20850216bh) ((ACListenerS562S0100000_42) aCallableS429S0100000_42.l0).l0).a.getTelephone(), ((C20850216bh) ((ACListenerS562S0100000_42) aCallableS429S0100000_42.l0).l0).a.getAddress());
    }

    public static final Object call$5(ACallableS429S0100000_42 aCallableS429S0100000_42) throws Exception {
        String aid;
        int followStatus;
        User author;
        User author2;
        C2266301DgP c2266301DgP = new C2266301DgP();
        CloseFriendsMomentPhotosPresenter closeFriendsMomentPhotosPresenter = (CloseFriendsMomentPhotosPresenter) aCallableS429S0100000_42.l0;
        c2266301DgP.LIZJ = 122;
        Aweme aweme = closeFriendsMomentPhotosPresenter.j;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        c2266301DgP.LIZIZ = aid;
        int followerStatus = 0;
        c2266301DgP.LIZ = 0;
        c2266301DgP.LJJJIL = 1;
        Aweme aweme2 = closeFriendsMomentPhotosPresenter.j;
        if (aweme2 != null && (author2 = aweme2.getAuthor()) != null) {
            followStatus = author2.getFollowStatus();
        } else {
            followStatus = 0;
        }
        c2266301DgP.LJ = followStatus;
        Aweme aweme3 = closeFriendsMomentPhotosPresenter.j;
        if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
            followerStatus = author.getFollowerStatus();
        }
        c2266301DgP.LJFF = followerStatus;
        AwemeStatsApi.LIZJ(c2266301DgP.LIZ(), null);
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS429S0100000_42 aCallableS429S0100000_42) throws JSONException {
        String aid;
        Long l;
        C16DU c16du = (C16DU) aCallableS429S0100000_42.l0;
        JSONObject jSONObjectLJJJJLI = c16du.LJJJJLI();
        if (c16du.G) {
            jSONObjectLJJJJLI.put("stay_duration", SystemClock.elapsedRealtime() - c16du.F);
        }
        Lazy lazy = PoiFeedHelper.LIZ;
        if (PoiFeedHelper.LIZJ(c16du.H.LJIIL())) {
            String str = c16du.h;
            if (str == null) {
                str = "";
            }
            Aweme awemeLJJIJLIJ = c16du.LJJIJLIJ();
            if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                aid = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            Aweme awemeLJJIJLIJ2 = c16du.LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null) {
                l = awemeLJJIJLIJ2.authorUserId;
            } else {
                l = null;
            }
            C1320800kMl.LIZJ(str, "life_leaderboard", aid, String.valueOf(l), null, new ALambdaS926S0100000_42(c16du, 226));
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("outer_store_bar_click", jSONObjectLJJJJLI, "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBarPoiTradeDouPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBarPoiTradeDouPresenter", "mobClickImpl", "()V", "0");
        }
        c16du.G = false;
        return null;
    }

    public static final Object call$12(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String strLJII;
        C207564163z c207564163zLIZJ;
        PoiBundle poiBundle = ((PoiQuickPageNavigationBar) aCallableS429S0100000_42.l0).y;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        PoiBundle poiBundle2 = ((PoiQuickPageNavigationBar) aCallableS429S0100000_42.l0).y;
        if (poiBundle2 != null) {
            str = poiBundle2.previousPageExtra;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        PoiBundle poiBundle3 = ((PoiQuickPageNavigationBar) aCallableS429S0100000_42.l0).y;
        if (poiBundle3 == null || (str2 = poiBundle3.enterId) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str2);
        PoiBundle poiBundle4 = ((PoiQuickPageNavigationBar) aCallableS429S0100000_42.l0).y;
        if (poiBundle4 != null) {
            str3 = poiBundle4.searchParams;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_params", str3);
        PoiBundle poiBundle5 = ((PoiQuickPageNavigationBar) aCallableS429S0100000_42.l0).y;
        if (poiBundle5 != null) {
            str4 = poiBundle5.poiId;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str4);
        PoiBundle poiBundle6 = ((PoiQuickPageNavigationBar) aCallableS429S0100000_42.l0).y;
        if (poiBundle6 != null) {
            str5 = poiBundle6.from;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", str5);
        C1909180zfl model = ((PoiQuickPageNavigationBar) aCallableS429S0100000_42.l0).getModel();
        if (model != null && (c207564163zLIZJ = model.LIZJ()) != null) {
            strLJII = c207564163zLIZJ.LJII();
        } else {
            strLJII = null;
        }
        eventMapBuilderNewBuilder.appendParam("user_type", strLJII);
        C1015870cQw.LIZLLL(eventMapBuilderNewBuilder, (PoiQuickPageNavigationBar) aCallableS429S0100000_42.l0, "c20487.d8351", false);
        C1002310c54.LIZ(eventMapBuilderNewBuilder, EventType.CLICK);
        C207613165w.LIZLLL(poiBundle, "click_poi_more_button", eventMapBuilderNewBuilder);
        return null;
    }

    public static final Object call$13(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        PoiViewModel poiViewModel;
        MutableLiveData<C207715169u> mutableLiveData;
        C207715169u value;
        C207688168t c207688168t = new C207688168t("anchor_entrance_show");
        c207688168t.LJI(((PoiBaseAnchor) aCallableS429S0100000_42.l0).LJJIFFI().getAweme(), "aweme");
        c207688168t.LJI(((PoiBaseAnchor) aCallableS429S0100000_42.l0).LJJIFFI().me(), "event_type");
        c207688168t.LJI(((PoiBaseAnchor) aCallableS429S0100000_42.l0).LJJIFFI().m7(), "request_id");
        Aweme aweme = ((PoiBaseAnchor) aCallableS429S0100000_42.l0).LJJIFFI().getAweme();
        String strMe = ((PoiBaseAnchor) aCallableS429S0100000_42.l0).LJJIFFI().me();
        Context context = ((PoiBaseAnchor) aCallableS429S0100000_42.l0).a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c207688168t.LJFF(new C1354850lFg((Activity) context, aweme, strMe));
        C16B1 c16b1LJJIFFI = ((PoiBaseAnchor) aCallableS429S0100000_42.l0).LJJIFFI();
        if ((c16b1LJJIFFI instanceof PoiViewModel) && (poiViewModel = (PoiViewModel) c16b1LJJIFFI) != null && (mutableLiveData = poiViewModel.j) != null && (value = mutableLiveData.getValue()) != null && value.LJIIJJI != null) {
            c207688168t.LJ(1, "if_new_type");
        }
        if (((PoiBaseAnchor) aCallableS429S0100000_42.l0).e == QUIModuleBusinessScene.FEED_LAYER_MASK) {
            c207688168t.LJI("title_toast", "show_from");
        }
        PhotosService.LIZIZ.LJJLIIIJJIZ(((PoiBaseAnchor) aCallableS429S0100000_42.l0).d, new PoiBaseAnchor$mobAnchorShow$1$1(c207688168t));
        c207688168t.LIZJ();
        ((PoiBaseAnchor) aCallableS429S0100000_42.l0).LJJIJ();
        return null;
    }

    public static final Object call$14(ACallableS429S0100000_42 aCallableS429S0100000_42) {
        PoiViewModel poiViewModel;
        MutableLiveData<C207715169u> mutableLiveData;
        C207715169u value;
        C207688168t c207688168t = new C207688168t("anchor_entrance_click");
        c207688168t.LJI(((PoiBaseAnchor) aCallableS429S0100000_42.l0).LJJIFFI().getAweme(), "aweme");
        c207688168t.LJI(((PoiBaseAnchor) aCallableS429S0100000_42.l0).LJJIFFI().me(), "event_type");
        c207688168t.LJI(((PoiBaseAnchor) aCallableS429S0100000_42.l0).LJJIFFI().m7(), "request_id");
        Aweme aweme = ((PoiBaseAnchor) aCallableS429S0100000_42.l0).LJJIFFI().getAweme();
        String strMe = ((PoiBaseAnchor) aCallableS429S0100000_42.l0).LJJIFFI().me();
        Context context = ((PoiBaseAnchor) aCallableS429S0100000_42.l0).a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c207688168t.LJFF(new C1354850lFg((Activity) context, aweme, strMe));
        C16B1 c16b1LJJIFFI = ((PoiBaseAnchor) aCallableS429S0100000_42.l0).LJJIFFI();
        if ((c16b1LJJIFFI instanceof PoiViewModel) && (poiViewModel = (PoiViewModel) c16b1LJJIFFI) != null && (mutableLiveData = poiViewModel.j) != null && (value = mutableLiveData.getValue()) != null && value.LJIIJJI != null) {
            c207688168t.LJ(1, "if_new_type");
        }
        if (((PoiBaseAnchor) aCallableS429S0100000_42.l0).e == QUIModuleBusinessScene.FEED_LAYER_MASK) {
            c207688168t.LJI("title_toast", "show_from");
        }
        PhotosService.LIZIZ.LJJLIIIJJIZ(((PoiBaseAnchor) aCallableS429S0100000_42.l0).d, new PoiBaseAnchor$mobAnchorClick$1$1(c207688168t));
        c207688168t.LIZJ();
        ((PoiBaseAnchor) aCallableS429S0100000_42.l0).LJJIIZ();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS429S0100000_42 r9) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS429S0100000_42.call$1(Y.ACallableS429S0100000_42):java.lang.Object");
    }

    public static final Object call$17(ACallableS429S0100000_42 aCallableS429S0100000_42) throws Throwable {
        String strMd5Hex;
        boolean zSaveBitmapToSD;
        if (TextUtils.isEmpty(((QRCodeWebViewDialog) aCallableS429S0100000_42.l0).mQrcodeUrl)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append("");
            strMd5Hex = DigestUtils.md5Hex(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(((QRCodeWebViewDialog) aCallableS429S0100000_42.l0).mQrcodeUrl);
            sb2.append(System.currentTimeMillis());
            strMd5Hex = DigestUtils.md5Hex(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("share_card_");
        sb3.append(strMd5Hex);
        sb3.append(".png");
        String strRelease = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(((QRCodeWebViewDialog) aCallableS429S0100000_42.l0).mContext));
        sb4.append("/share/");
        String strRelease2 = StringBuilderCache.release(sb4);
        File file = new File(strRelease2, strRelease);
        if (!file.exists()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((QRCodeWebViewDialog) aCallableS429S0100000_42.l0).getContext()), R.layout.__res_0x7f0d44d4, null, false);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x3r);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            QRCodeWebViewDialog qRCodeWebViewDialog = (QRCodeWebViewDialog) aCallableS429S0100000_42.l0;
            int iRound = Math.round(750.0f / (qRCodeWebViewDialog.actualWidth / qRCodeWebViewDialog.actualHeight));
            layoutParams.height = iRound;
            int i = iRound - 750;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            QRCodeWebViewDialog qRCodeWebViewDialog2 = (QRCodeWebViewDialog) aCallableS429S0100000_42.l0;
            Bitmap bitmap = qRCodeWebViewDialog2.mBitmap;
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
            } else {
                imageView.setImageBitmap(qRCodeWebViewDialog2.mShareImage.getDrawingCache());
            }
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x5t)).setImageBitmap(((QRCodeWebViewDialog) aCallableS429S0100000_42.l0).mQrImage.getDrawingCache());
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x2e)).setText(((QRCodeWebViewDialog) aCallableS429S0100000_42.l0).mShareDescString);
            ((QRCodeWebViewDialog) aCallableS429S0100000_42.l0).layoutView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 750, i + 1194);
            zSaveBitmapToSD = BitmapUtils.saveBitmapToSD(((QRCodeWebViewDialog) aCallableS429S0100000_42.l0).loadBitmapFromView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate), strRelease2, strRelease);
            if (zSaveBitmapToSD) {
            }
            return Boolean.valueOf(zSaveBitmapToSD);
        }
        zSaveBitmapToSD = true;
        String strSaveToGallery = ((QRCodeWebViewDialog) aCallableS429S0100000_42.l0).saveToGallery(file.getAbsolutePath());
        if (!TextUtils.isEmpty(strSaveToGallery)) {
            ShareService shareServiceLIZIZ = ShareServiceImpl.LIZIZ();
            UGPermissionsCert.LIZ.getClass();
            shareServiceLIZIZ.forceIgnoreCheckAfterImgSave(UGFileUtilsKt.convertToAbsPath(strSaveToGallery, false, UGPermissionsCert.LJIJJLI));
        }
        return Boolean.valueOf(zSaveBitmapToSD);
    }

    public ACallableS429S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
