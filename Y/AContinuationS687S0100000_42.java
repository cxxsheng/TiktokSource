package Y;

import X.AbstractC1549270qJG;
import X.AnonymousClass0876;
import X.C033R;
import X.C15IQ;
import X.C16CU;
import X.C16ZF;
import X.C19588611dh;
import X.C20670515no;
import X.C20712915ue;
import X.C20834516Ya;
import X.C20849516ba;
import X.C20850016bf;
import X.C20850216bh;
import X.C20850316bi;
import X.C2360181HKj;
import X.InterfaceC20668915nY;
import X.InterfaceC20693515rW;
import X.InterfaceC20850416bj;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedane.aweme.map.api.OnRoutePlannedListener;
import com.bytedane.aweme.map.api.data.RouteData;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.im.infra.utils.NullableExtensionsKt;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.commercialize.star.StarAtlasOrderApi;
import com.ss.android.ugc.aweme.commercialize.star.StarAtlasOrderResponse;
import com.ss.android.ugc.aweme.familiar.innerview.leftcorner.manager.FamiliarLeftCornerManager;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.map.impl.compat.GDMap2DStrategyImpl;
import com.ss.android.ugc.aweme.miniapp_api.model.AddressInfo;
import com.ss.android.ugc.aweme.miniapp_impl.address.AddressListActivity;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import com.ss.android.ugc.aweme.qrcode.data.QrCodeScannedEvent;
import com.ss.android.ugc.aweme.qrcode.presenter.ScanSuccessObj;
import com.ss.android.ugc.aweme.qrcode.presenter.VisualCloseAfterScan;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.search.model.WebFeedbackResponse;
import com.ss.android.ugc.aweme.setting.model.PushPermissionGuideDialogData;
import com.ss.android.ugc.aweme.setting.model.PushPermissionGuideResponse;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.tc21.BaseShareDialog;
import com.ss.android.ugc.aweme.tc21.picture.SharePictureDialog;
import com.ss.android.ugc.aweme.tc21.video.ShareVideoDialog;
import com.ss.android.ugc.aweme.tc21.video.VideoUrlModel;
import com.ss.android.ugc.aweme.tc21.view.ShareVideoProgressLayout;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class AContinuationS687S0100000_42 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            case 11:
                return then$11(this, task);
            case 12:
                return then$12(this, task);
            case 13:
                return then$13(this, task);
            case 14:
                return then$14(this, task);
            default:
                return null;
        }
    }

    public AContinuationS687S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$7(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) task.getResult();
        ((C16CU) aContinuationS687S0100000_42.l0).LJIIZILJ(poiAwemeFeedResponse);
        return poiAwemeFeedResponse;
    }

    public static final Object then$8(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) task.getResult();
        ((C16CU) aContinuationS687S0100000_42.l0).LJIIZILJ(poiAwemeFeedResponse);
        return poiAwemeFeedResponse;
    }

    public static final Object then$14(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        ((AddressListActivity) ((C20849516ba) aContinuationS687S0100000_42.l0).getActivity()).Y3((C20849516ba) aContinuationS687S0100000_42.l0);
        return null;
    }

    public static final Object then$5(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        PlatformAbility.LIZIZ.getInnerPush().LIZJ(((NotificationManager) aContinuationS687S0100000_42.l0).n);
        ((NotificationManager) aContinuationS687S0100000_42.l0).n = false;
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        boolean z;
        InterfaceC20668915nY interfaceC20668915nY = (InterfaceC20668915nY) aContinuationS687S0100000_42.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveViewSnapshotAsFile final, success:");
        if (task.getResult() != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C20670515no.LIZIZ(StringBuilderCache.release(sb));
        if (task.getResult() != null) {
            if (interfaceC20668915nY != null) {
                interfaceC20668915nY.LIZ((String) task.getResult());
                return null;
            }
            return null;
        }
        if (interfaceC20668915nY == null) {
            return null;
        }
        interfaceC20668915nY.LIZIZ(new RuntimeException("save fail."));
        return null;
    }

    public static final Object then$4(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        boolean zBooleanValue = false;
        if (task != null && task.isCompleted()) {
            ((BaseFamiliarTitleBarForm) aContinuationS687S0100000_42.l0).i.storeLong(BaseFamiliarTitleBarForm.j, System.currentTimeMillis());
            Keva keva = FamiliarLeftCornerManager.LIZ;
            Boolean bool = (Boolean) task.getResult();
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            FamiliarLeftCornerManager.LIZJ(zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        Object result;
        Integer numValueOf;
        WebFeedbackResponse webFeedbackResponse;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request WebTranscode response: ");
        String message = null;
        if (task != null) {
            result = task.getResult();
        } else {
            result = null;
        }
        sb.append(result);
        sb.append(",response.isCompleted: ");
        sb.append(task.isCompleted());
        sb.append(", status_code:  ");
        WebFeedbackResponse webFeedbackResponse2 = (WebFeedbackResponse) task.getResult();
        if (webFeedbackResponse2 != null) {
            numValueOf = Integer.valueOf(webFeedbackResponse2.getStatus_code());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", message: ");
        WebFeedbackResponse webFeedbackResponse3 = (WebFeedbackResponse) task.getResult();
        if (webFeedbackResponse3 != null) {
            message = webFeedbackResponse3.getMessage();
        }
        sb.append(message);
        ALog.d("CommonBizRootContainer", StringBuilderCache.release(sb));
        if (task.isCompleted() && (webFeedbackResponse = (WebFeedbackResponse) task.getResult()) != null && webFeedbackResponse.getStatus_code() == 0) {
            final AbstractC1549270qJG abstractC1549270qJG = (AbstractC1549270qJG) aContinuationS687S0100000_42.l0;
            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0qQD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity = abstractC1549270qJG.z;
                    if (activity != null) {
                        DuxToast.showText(activity, "感谢反馈，我们将继续优化");
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Object then$10(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        String string;
        String string2;
        Object obj;
        Object obj2;
        if (task != null) {
            Function1 function1 = (Function1) aContinuationS687S0100000_42.l0;
            if (task.getResult() != null) {
                Object result = task.getResult();
                Intrinsics.checkNotNull(result);
                if (((BaseResponse) result).status_code == 0) {
                    Object result2 = task.getResult();
                    Intrinsics.checkNotNull(result2);
                    PushPermissionGuideResponse pushPermissionGuideResponse = (PushPermissionGuideResponse) result2;
                    String title = pushPermissionGuideResponse.getTitle();
                    String content = pushPermissionGuideResponse.getContent();
                    Map<String, Object> extraData = pushPermissionGuideResponse.getExtraData();
                    if (extraData == null || (obj2 = extraData.get("positive_btn_text")) == null || (string = obj2.toString()) == null) {
                        string = ResUtilKt.getString(R.string.__res_0x7f117ed7);
                    }
                    Map<String, Object> extraData2 = pushPermissionGuideResponse.getExtraData();
                    if (extraData2 == null || (obj = extraData2.get("negative_btn_text")) == null || (string2 = obj.toString()) == null) {
                        string2 = ResUtilKt.getString(R.string.__res_0x7f117ec8);
                    }
                    PushPermissionGuideDialogData pushPermissionGuideDialogData = new PushPermissionGuideDialogData(title, content, string, string2, -1, pushPermissionGuideResponse);
                    C15IQ.LIZ = false;
                    function1.invoke(pushPermissionGuideDialogData);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$13(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        if (((BaseResponse) task.getResult()).status_code == 0) {
            C20850216bh c20850216bh = (C20850216bh) ((ACListenerS562S0100000_42) aContinuationS687S0100000_42.l0).l0;
            InterfaceC20850416bj interfaceC20850416bj = c20850216bh.b;
            if (interfaceC20850416bj != null) {
                AddressInfo addressInfo = c20850216bh.a;
                C20850316bi c20850316bi = (C20850316bi) interfaceC20850416bj;
                if (!CollectionUtils.isEmpty(c20850316bi.LIZ.a) && addressInfo != null) {
                    int iIndexOf = c20850316bi.LIZ.a.indexOf(addressInfo);
                    C20850016bf c20850016bf = c20850316bi.LIZ;
                    if (iIndexOf == c20850016bf.c) {
                        c20850016bf.c = 0;
                    }
                    if (iIndexOf >= 0) {
                        c20850016bf.a.remove(iIndexOf);
                        c20850316bi.LIZ.notifyDataSetChanged();
                        if (c20850316bi.LIZ.a.size() == 0) {
                            c20850316bi.LIZ.b.X3(true, null, true);
                            c20850316bi.LIZ.c = 0;
                        }
                    }
                }
            }
            return null;
        }
        DmtToast.makeNegativeToast(((C20850216bh) ((ACListenerS562S0100000_42) aContinuationS687S0100000_42.l0).l0).c.j, ((BaseResponse) task.getResult()).status_msg).show();
        return null;
    }

    public static final Object then$2(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        Object result;
        Integer numValueOf;
        WebFeedbackResponse webFeedbackResponse;
        String str = ((SearchSynthesisBulletActivity) aContinuationS687S0100000_42.l0).b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request WebTranscode response: ");
        String message = null;
        if (task != null) {
            result = task.getResult();
        } else {
            result = null;
        }
        sb.append(result);
        sb.append(",response.isCompleted: ");
        sb.append(task.isCompleted());
        sb.append(", status_code:  ");
        WebFeedbackResponse webFeedbackResponse2 = (WebFeedbackResponse) task.getResult();
        if (webFeedbackResponse2 != null) {
            numValueOf = Integer.valueOf(webFeedbackResponse2.getStatus_code());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", message: ");
        WebFeedbackResponse webFeedbackResponse3 = (WebFeedbackResponse) task.getResult();
        if (webFeedbackResponse3 != null) {
            message = webFeedbackResponse3.getMessage();
        }
        sb.append(message);
        ALog.d(str, StringBuilderCache.release(sb));
        if (task.isCompleted() && (webFeedbackResponse = (WebFeedbackResponse) task.getResult()) != null && webFeedbackResponse.getStatus_code() == 0) {
            final SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aContinuationS687S0100000_42.l0;
            TimonTransmit.android_app_Activity_runOnUiThread(searchSynthesisBulletActivity, new Runnable() { // from class: X.0qQE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxToast.showText(searchSynthesisBulletActivity, "感谢反馈，我们将继续优化");
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        ListenableFuture<StarAtlasOrderResponse> listenableFutureCheckStarAtlasOrder;
        Boolean boolValueOf;
        List<C16ZF> listLIZLLL;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isCompleted()) {
            AnonymousClass0876 anonymousClass0876 = (AnonymousClass0876) task.getResult();
            boolean z = false;
            if (anonymousClass0876 != null && Intrinsics.areEqual(anonymousClass0876.LIZIZ(), Boolean.TRUE)) {
                AnonymousClass0876 anonymousClass08762 = (AnonymousClass0876) task.getResult();
                if (anonymousClass08762 != null && (listLIZLLL = anonymousClass08762.LIZLLL()) != null) {
                    boolValueOf = Boolean.valueOf(!listLIZLLL.isEmpty());
                } else {
                    boolValueOf = null;
                }
                if (NullableExtensionsKt.LIZ(boolValueOf)) {
                    z = true;
                }
            }
            listenableFutureCheckStarAtlasOrder = StarAtlasOrderApi.LIZ().checkStarAtlasOrderWithMarketingTool(1, 10, !z);
        } else {
            listenableFutureCheckStarAtlasOrder = StarAtlasOrderApi.LIZ().checkStarAtlasOrder(1, 10);
        }
        Futures.addCallback(listenableFutureCheckStarAtlasOrder, (C20834516Ya) aContinuationS687S0100000_42.l0, MainThreadExecutor.INSTANCE);
        return Unit.INSTANCE;
    }

    public static final Object then$6(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        List<RouteData> listFilterNotNull;
        OnRoutePlannedListener onRoutePlannedListener = ((GDMap2DStrategyImpl) aContinuationS687S0100000_42.l0).w;
        if (onRoutePlannedListener != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List list = (List) task.getResult();
            if (list != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
                for (RouteData routeData : listFilterNotNull) {
                    linkedHashMap.put(routeData.getRoutePlan(), Integer.valueOf(routeData.getDuration()));
                }
            }
            onRoutePlannedListener.onAllRoutePlanned(linkedHashMap);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$11(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        ShareManager shareManagerInst = ShareManager.inst();
        String str = ((SharePictureDialog) aContinuationS687S0100000_42.l0).mSharePlatform;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSharePlatform");
            str = null;
        }
        ShareHelper.goShareChannelMainPage(shareManagerInst.getShareItem(str), ((SharePictureDialog) aContinuationS687S0100000_42.l0).getContext());
        super/*android.app.Dialog*/.dismiss();
        InterfaceC20693515rW interfaceC20693515rW = ((SharePictureDialog) aContinuationS687S0100000_42.l0).shareListener;
        if (interfaceC20693515rW != null) {
            interfaceC20693515rW.onSuccess();
        }
        if (((Boolean) task.getResult()).booleanValue()) {
            CrashlyticsWrapper.log(4, "ShareActivity", "SharePictureDialog, finish share");
            C20712915ue.LIZJ("save", "0", "0", "picture_dialog");
        } else {
            ((SharePictureDialog) aContinuationS687S0100000_42.l0).mShareFailMsg = "save_fail";
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), ((SharePictureDialog) aContinuationS687S0100000_42.l0).getContext().getResources().getString(R.string.__res_0x7f118141)).show();
            CrashlyticsWrapper.log(4, "ShareActivity", "SharePictureDialog, button text: share command");
            C20712915ue.LIZJ("save", GeckoXAdapter.INVALID_BUCKET_ID, "1002", "picture_dialog");
        }
        return Unit.INSTANCE;
    }

    public static final Object then$9(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        boolean z;
        String queryParameter;
        String str;
        String localClassName;
        String localClassName2;
        String query = Uri.parse(((ScanSuccessObj) aContinuationS687S0100000_42.l0).LIZJ).getQuery();
        if (query != null && query.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            queryParameter = Uri.parse(((ScanSuccessObj) aContinuationS687S0100000_42.l0).LIZJ).getQueryParameter("u_code");
        } else {
            queryParameter = null;
        }
        QrCodeScannedEvent qrCodeScannedEvent = new QrCodeScannedEvent();
        ScanSuccessObj scanSuccessObj = (ScanSuccessObj) aContinuationS687S0100000_42.l0;
        qrCodeScannedEvent.LJIJJ = scanSuccessObj.LIZJ;
        qrCodeScannedEvent.LJIJJLI = scanSuccessObj.LJFF;
        qrCodeScannedEvent.LIZJ = scanSuccessObj.LJ;
        String string = C2360181HKj.LIZ.getString(C2360181HKj.LJ, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        qrCodeScannedEvent.LJJIFFI = string;
        qrCodeScannedEvent.LJIL = ((C033R) task.getResult()).LIZ;
        qrCodeScannedEvent.LJJ = queryParameter;
        if (((ScanSuccessObj) aContinuationS687S0100000_42.l0).LIZIZ == 2) {
            str = "shaped";
        } else {
            str = "general";
        }
        qrCodeScannedEvent.LJJI = str;
        qrCodeScannedEvent.LJJIIJ = ((C033R) task.getResult()).LIZIZ;
        qrCodeScannedEvent.LJJII = ((ScanSuccessObj) aContinuationS687S0100000_42.l0).LJI;
        qrCodeScannedEvent.LJJIII = ((C033R) task.getResult()).LIZJ;
        qrCodeScannedEvent.post();
        if (((Boolean) VisualCloseAfterScan.LIZ.getValue()).booleanValue()) {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null && (localClassName2 = topActivity.getLocalClassName()) != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "VisualSearchActivity", false, 2, (Object) null)) {
                ActivityStack.getTopActivity().finish();
            }
            Activity previousActivity = ActivityStack.getPreviousActivity();
            if (previousActivity != null && (localClassName = previousActivity.getLocalClassName()) != null && StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "VisualSearchActivity", false, 2, (Object) null)) {
                ActivityStack.getPreviousActivity().finish();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$12(AContinuationS687S0100000_42 aContinuationS687S0100000_42, Task task) {
        String str;
        if (((ShareVideoDialog) aContinuationS687S0100000_42.l0).isShowing()) {
            if (task.getResult() == null) {
                ((ShareVideoDialog) aContinuationS687S0100000_42.l0).mShareFailMsg = "get video info fail";
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ShareVideoDialog, ");
                sb.append(((ShareVideoDialog) aContinuationS687S0100000_42.l0).mShareFailMsg);
                CrashlyticsWrapper.log(4, "ShareActivity", StringBuilderCache.release(sb));
                C20712915ue.LIZJ("getVideoInfo", GeckoXAdapter.INVALID_BUCKET_ID, "1003", "video_dialog");
                ShareVideoProgressLayout shareVideoProgressLayout = ((ShareVideoDialog) aContinuationS687S0100000_42.l0).shareVideoButton;
                if (shareVideoProgressLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareVideoButton");
                    shareVideoProgressLayout = null;
                }
                shareVideoProgressLayout.LIZ();
                ShareVideoDialog shareVideoDialog = (ShareVideoDialog) aContinuationS687S0100000_42.l0;
                ShareVideoProgressLayout shareVideoProgressLayout2 = shareVideoDialog.shareVideoButton;
                if (shareVideoProgressLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareVideoButton");
                    shareVideoProgressLayout2 = null;
                }
                BaseShareDialog.viewPressedAlpha$default(shareVideoDialog, shareVideoProgressLayout2, 0.0f, 0.0f, 6, null);
                ((ShareVideoDialog) aContinuationS687S0100000_42.l0).stopAutoProgress();
            } else {
                ShareVideoDialog shareVideoDialog2 = (ShareVideoDialog) aContinuationS687S0100000_42.l0;
                Object result = task.getResult();
                Intrinsics.checkNotNull(result);
                shareVideoDialog2.mUrlModel = (VideoUrlModel) result;
                ShareVideoDialog shareVideoDialog3 = (ShareVideoDialog) aContinuationS687S0100000_42.l0;
                VideoUrlModel videoUrlModel = shareVideoDialog3.mUrlModel;
                if (videoUrlModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mUrlModel");
                    videoUrlModel = null;
                }
                List<String> urlList = videoUrlModel.getUrlList();
                if (urlList != null) {
                    str = urlList.get(0);
                } else {
                    str = null;
                }
                shareVideoDialog3.mDownloadVideoUrl = str;
                ((ShareVideoDialog) aContinuationS687S0100000_42.l0).stopAutoProgress();
                if (StringUtilsKt.isNonNullOrEmpty(((ShareVideoDialog) aContinuationS687S0100000_42.l0).mDownloadVideoUrl)) {
                    CrashlyticsWrapper.log(4, "ShareActivity", "ShareVideoDialog, start downloadShortVideo");
                    C19588611dh mVideoDownloaderWrapper = ((ShareVideoDialog) aContinuationS687S0100000_42.l0).getMVideoDownloaderWrapper();
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    String str2 = ((ShareVideoDialog) aContinuationS687S0100000_42.l0).mDownloadVideoUrl;
                    Intrinsics.checkNotNull(str2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(DigestUtils.md5Hex(((ShareVideoDialog) aContinuationS687S0100000_42.l0).mDownloadVideoUrl));
                    sb2.append(".mp4");
                    mVideoDownloaderWrapper.LIZIZ(applicationContext, "", str2, StringBuilderCache.release(sb2), ShareUtilImpl.LJJJLIIL().LJJI());
                } else {
                    ((ShareVideoDialog) aContinuationS687S0100000_42.l0).mShareFailMsg = "get video url fail";
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("ShareVideoDialog, ");
                    sb3.append(((ShareVideoDialog) aContinuationS687S0100000_42.l0).mShareFailMsg);
                    CrashlyticsWrapper.log(4, "ShareActivity", StringBuilderCache.release(sb3));
                    C20712915ue.LIZJ("getVideoInfo", GeckoXAdapter.INVALID_BUCKET_ID, "1003", "video_dialog");
                    ShareVideoProgressLayout shareVideoProgressLayout3 = ((ShareVideoDialog) aContinuationS687S0100000_42.l0).shareVideoButton;
                    if (shareVideoProgressLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shareVideoButton");
                        shareVideoProgressLayout3 = null;
                    }
                    shareVideoProgressLayout3.LIZ();
                    ShareVideoDialog shareVideoDialog4 = (ShareVideoDialog) aContinuationS687S0100000_42.l0;
                    ShareVideoProgressLayout shareVideoProgressLayout4 = shareVideoDialog4.shareVideoButton;
                    if (shareVideoProgressLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shareVideoButton");
                        shareVideoProgressLayout4 = null;
                    }
                    BaseShareDialog.viewPressedAlpha$default(shareVideoDialog4, shareVideoProgressLayout4, 0.0f, 0.0f, 6, null);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
