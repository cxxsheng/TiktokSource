package X;

import X.C15XU;
import X.C20588715ac;
import X.C20588815ad;
import X.C500200Jcl;
import Y.AConsumerS129S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.Json;
import com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.model.share.ShareInfoRequestParam;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECFrescoService;
import com.bytedance.android.ec.sdk.helper.ECOrderShowOffService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.order.PreviewPanelFragment;
import com.bytedance.android.shopping.order.PublishUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS55S2200000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15af, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20589015af extends ECBaseBridgeMethod {
    public final TransmitHandler a;

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return "openCommentPostPannel";
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C20589015af() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECOpenVideoPreviewPanelMethod_<init>_handler");
        this.a = transmitHandler;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) throws JSONException, NumberFormatException {
        final String string;
        long j;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        HashMap map;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (!ECAppInfoService.INSTANCE.isDouyinAndDefault()) {
            iReturn.onFailed(-1, "only support douyin");
        }
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("comment_info");
        if (jSONObjectOptJSONObject == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", -1);
            iReturn.onRawSuccess(jSONObject);
            LIZ(-1, null, "传参错误");
            return;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("comments");
            if (jSONArrayOptJSONArray != null) {
                Iterator it = ((ArrayList) C396401Zf.LIZ(jSONArrayOptJSONArray)).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof HashMap) {
                        map = (HashMap) next;
                    } else {
                        map = null;
                    }
                    arrayList.add(C20588915ae.LIZ(map));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.hy.bri.eco10", "h", "org/json/JSONException", ProfileManager.VERSION);
        }
        long jOptLong = jSONObjectOptJSONObject.optLong("anonymous");
        long jOptLong2 = jSONObjectOptJSONObject.optLong("rank_shop");
        long jOptLong3 = jSONObjectOptJSONObject.optLong("rank_logistic");
        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("from_reason_select");
        JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("post_material");
        if (jSONObjectOptJSONObject2 == null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", -1);
            iReturn.onRawSuccess(jSONObject2);
            LIZ(-1, null, "传参错误");
            return;
        }
        final String strOptString = jSONObjectOptJSONObject2.optString("video_path");
        if (strOptString == null) {
            strOptString = "";
        }
        final ArrayList arrayList2 = new ArrayList();
        try {
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("image_path");
            if (jSONArrayOptJSONArray2 != null) {
                Iterator it2 = ((ArrayList) C396401Zf.LIZ(jSONArrayOptJSONArray2)).iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (next2 instanceof String) {
                        arrayList2.add(next2);
                    }
                }
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.hy.bri.eco10", "h", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (arrayList.isEmpty()) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("code", -1);
            iReturn.onRawSuccess(jSONObject3);
            return;
        }
        C20589115ag c20589115ag = (C20589115ag) arrayList.get(0);
        ShareInfoRequestParam shareInfoRequestParam = new ShareInfoRequestParam(c20589115ag.LIZ, c20589115ag.LIZIZ, c20589115ag.LIZJ, Long.valueOf(jOptLong2), Long.valueOf(jOptLong3), c20589115ag.LJ, null, null, null, 448, null);
        String strOptString2 = params.optString(MiPushMessage.KEY_TOPIC);
        final String strOptString3 = params.optString("enter_from");
        Long l = c20589115ag.LIZ;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            C20589115ag c20589115ag2 = (C20589115ag) it3.next();
            Long l2 = c20589115ag2.LIZ;
            Long l3 = c20589115ag.LIZIZ;
            String str = c20589115ag2.LIZJ;
            Long lValueOf = Long.valueOf(jOptLong2);
            Long lValueOf2 = Long.valueOf(jOptLong3);
            Long l4 = c20589115ag2.LJ;
            Json json = Json.INSTANCE;
            arrayList3.add(new C20588815ad(l2, l3, str, lValueOf, lValueOf2, l4, json.list2json(c20589115ag2.LJFF), json.list2json(c20589115ag2.LJI), Long.valueOf(jOptLong), c20589115ag2.LIZLLL, c20589115ag2.LJII, c20589115ag2.LJIIIIZZ, c20589115ag2.LJIIIZ, c20589115ag2.LJIIJ, strOptString2, Boolean.valueOf(zOptBoolean)));
        }
        Long lValueOf3 = Long.valueOf(Long.parseLong(ECUserService.INSTANCE.getCurrentUserId()));
        String appId = ECBaseHostService.INSTANCE.getIECHostAppInfo().getAppId();
        if (appId != null) {
            j = Long.parseLong(appId);
        } else {
            j = 0;
        }
        final C20590015ap c20590015ap = new C20590015ap(lValueOf3, Long.valueOf(j), 12L, arrayList3);
        boolean zOptBoolean2 = params.optBoolean("is_hide_panel");
        boolean zOptBoolean3 = params.optBoolean("is_silent_post");
        final boolean zOptBoolean4 = params.optBoolean("publish_support_image");
        if (zOptBoolean2) {
            if (zOptBoolean3) {
                final C20588815ad c20588815ad = (C20588815ad) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList3);
                if (c20588815ad != null) {
                    TransmitHandler transmitHandler = PublishUtil.LIZ;
                    final Context context = getContext();
                    final String str2 = strOptString;
                    Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.shopping.order.PublishUtil$getSilentPublishModelObservable$1
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r2v0 */
                        /* JADX WARN: Type inference failed for: r2v1, types: [com.bytedance.android.btm.api.model.PageFinder, java.lang.String] */
                        /* JADX WARN: Type inference failed for: r2v2 */
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<C20588715ac> emitter) throws Resources.NotFoundException {
                            String string2;
                            long jLongValue;
                            String string3;
                            final Integer numValueOf;
                            Activity currentActivity;
                            String string4;
                            Resources resourcesPluginResources;
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            TransmitHandler transmitHandler2 = PublishUtil.LIZ;
                            final Context context2 = context;
                            List<String> list = arrayList2;
                            String str3 = str2;
                            final C20588815ad c20588815ad2 = c20588815ad;
                            boolean z = zOptBoolean4;
                            final ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(emitter, (ObservableEmitter<C20588715ac>) 102);
                            final Bundle bundle = new Bundle();
                            ?? r2 = 0;
                            if (context2 != null && (resourcesPluginResources = PluginResourcesKt.pluginResources(context2)) != null) {
                                string2 = resourcesPluginResources.getString(R.string.__res_0x7f1182d2);
                            } else {
                                string2 = null;
                            }
                            bundle.putString("share_tag", string2);
                            bundle.putStringArray("image_paths", (String[]) list.toArray(new String[0]));
                            bundle.putString("video_path", str3);
                            String strLJFF = c20588815ad2.LJFF();
                            String str4 = "";
                            if (strLJFF == null) {
                                strLJFF = "";
                            }
                            bundle.putString("product_price", strLJFF);
                            String strLJIIL = c20588815ad2.LJIIL();
                            if (strLJIIL == null) {
                                strLJIIL = "";
                            }
                            bundle.putString("product_sales", strLJIIL);
                            bundle.putString("product_title", c20588815ad2.LJIIIIZZ());
                            bundle.putString("activity_extra_json", PublishUtil.LIZIZ(c20588815ad2));
                            bundle.putString("shaidan_source_page", "comment_edit_page");
                            Long lLJIIIZ = c20588815ad2.LJIIIZ();
                            if (lLJIIIZ != null) {
                                jLongValue = lLJIIIZ.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            bundle.putLong("rank_good", jLongValue);
                            bundle.putString(MiPushMessage.KEY_CONTENT, c20588815ad2.LIZ());
                            Long lLJI = c20588815ad2.LJI();
                            if (lLJI == null || (string3 = lLJI.toString()) == null) {
                                string3 = "";
                            }
                            bundle.putString("product_id", string3);
                            String strLJIILIIL = c20588815ad2.LJIILIIL();
                            if (strLJIILIIL != null) {
                                str4 = strLJIILIIL;
                            }
                            bundle.putString(MiPushMessage.KEY_TOPIC, str4);
                            if (z) {
                                if (list.isEmpty() && str3.length() == 0) {
                                    bundle.putInt("publish_type", 0);
                                } else if ((!list.isEmpty()) && str3.length() == 0) {
                                    bundle.putInt("publish_type", 2);
                                } else {
                                    bundle.putInt("publish_type", 1);
                                }
                            } else {
                                bundle.putInt("publish_type", 0);
                            }
                            if (list.isEmpty() && str3.length() == 0) {
                                final ArrayList arrayList4 = new ArrayList();
                                List<String> listLJII = c20588815ad2.LJII();
                                if (listLJII != null && (numValueOf = Integer.valueOf(listLJII.size())) != null && numValueOf.intValue() > 0 && (currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity()) != null) {
                                    final int i = 0;
                                    for (T t2 : c20588815ad2.LJII()) {
                                        int i2 = i + 1;
                                        if (i < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        final String str5 = (String) t2;
                                        C15XU c15xu = new C15XU("ec_order_video_download_image");
                                        Long lLJI2 = c20588815ad2.LJI();
                                        if (lLJI2 != null) {
                                            string4 = lLJI2.toString();
                                        } else {
                                            string4 = r2;
                                        }
                                        c15xu.a = string4;
                                        c15xu.b = numValueOf;
                                        c15xu.post(r2, r2);
                                        ECFrescoService.INSTANCE.downloadImageToCache(currentActivity, str5, new DownloadImageToCacheCallback() { // from class: X.15aa
                                            @Override // com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback
                                            public final void onFinish(final String path) {
                                                Intrinsics.checkNotNullParameter(path, "path");
                                                TransmitHandler transmitHandler3 = PublishUtil.LIZ;
                                                final List<String> list2 = arrayList4;
                                                final int i3 = i;
                                                final Integer num = numValueOf;
                                                final Bundle bundle2 = bundle;
                                                final Context context3 = context2;
                                                final Function1<Object, Unit> function1 = aLambdaS926S0100000_42;
                                                transmitHandler3.post(new Runnable() { // from class: X.0JfD
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        list2.add(path);
                                                        if (i3 == num.intValue() - 1 && (!list2.isEmpty())) {
                                                            if (!list2.isEmpty()) {
                                                                bundle2.putStringArray("product_images", (String[]) list2.toArray(new String[0]));
                                                            }
                                                            ECOrderShowOffService.INSTANCE.getVideoPublishModelBySilent(context3, bundle2, function1);
                                                        }
                                                    }
                                                });
                                            }

                                            @Override // com.bytedance.android.ec.host.api.fresco.DownloadImageToCacheCallback
                                            public final void onError(String str6) {
                                                String string5;
                                                TransmitHandler transmitHandler3 = PublishUtil.LIZ;
                                                final int i3 = i;
                                                final Integer num = numValueOf;
                                                final List<String> list2 = arrayList4;
                                                final Context context3 = context2;
                                                transmitHandler3.post(new Runnable() { // from class: X.05QB
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        Context context4;
                                                        if (i3 == num.intValue() - 1 && list2.isEmpty() && (context4 = context3) != null) {
                                                            UIUtils.displayToast(context4, PluginResourcesKt.pluginResources(context4).getString(R.string.__res_0x7f11192a));
                                                        }
                                                    }
                                                });
                                                C15XU c15xu2 = new C15XU("ec_order_video_download_image_fail");
                                                C20588815ad c20588815ad3 = c20588815ad2;
                                                Integer num2 = numValueOf;
                                                String str7 = str5;
                                                Long lLJI3 = c20588815ad3.LJI();
                                                if (lLJI3 != null) {
                                                    string5 = lLJI3.toString();
                                                } else {
                                                    string5 = null;
                                                }
                                                c15xu2.a = string5;
                                                c15xu2.b = num2;
                                                c15xu2.d = str7;
                                                c15xu2.c = str6;
                                                c15xu2.post(null, null);
                                            }
                                        });
                                        i = i2;
                                        r2 = 0;
                                    }
                                    return;
                                }
                                return;
                            }
                            ECOrderShowOffService.INSTANCE.getVideoPublishModelBySilent(context2, bundle, aLambdaS926S0100000_42);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                    Disposable disposableSubscribe = Observable.zip(observableCreate, PublishUtil.LIZLLL(c20590015ap, shareInfoRequestParam, null, null), new BiFunction() { // from class: X.15ak
                        @Override // io.reactivex.functions.BiFunction
                        public final Object apply(Object obj, Object obj2) {
                            C20588815ad c20588815ad2;
                            C20588715ac videoResponse = (C20588715ac) obj;
                            C20590215ar commentPublishModel = (C20590215ar) obj2;
                            Intrinsics.checkNotNullParameter(videoResponse, "videoResponse");
                            Intrinsics.checkNotNullParameter(commentPublishModel, "commentPublishModel");
                            C20589215ah c20589215ah = commentPublishModel.LIZ;
                            List<C20588815ad> list = c20590015ap.LIZLLL;
                            if (list != null) {
                                c20588815ad2 = (C20588815ad) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                            } else {
                                c20588815ad2 = null;
                            }
                            return new C20589415aj(c20589215ah, c20588815ad2, null, null, videoResponse.LIZ, new ALambdaS55S2200000_42(string, strOptString3, this, commentPublishModel, 2));
                        }
                    }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 93), 19), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 94), 19));
                    Context context2 = getContext();
                    Intrinsics.checkNotNull(disposableSubscribe);
                    C303020BnV.LIZ(context2, disposableSubscribe);
                }
            } else {
                TransmitHandler transmitHandler2 = PublishUtil.LIZ;
                final Context context3 = getContext();
                Observable observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.shopping.order.PublishUtil$getSynthesizedVideoObservable$1
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<C500200Jcl> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        ECOrderShowOffService.INSTANCE.getSynthesizedOrderShowOffVideo(context3, arrayList2, strOptString, new ALambdaS949S0100000_12(emitter, (ObservableEmitter<C500200Jcl>) 3));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
                Disposable disposableSubscribe2 = Observable.zip(observableCreate2, PublishUtil.LIZLLL(c20590015ap, shareInfoRequestParam, null, null), new BiFunction() { // from class: X.15al
                    @Override // io.reactivex.functions.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        C20588815ad c20588815ad2;
                        C500200Jcl videoResponse = (C500200Jcl) obj;
                        C20590215ar commentPublishModel = (C20590215ar) obj2;
                        Intrinsics.checkNotNullParameter(videoResponse, "videoResponse");
                        Intrinsics.checkNotNullParameter(commentPublishModel, "commentPublishModel");
                        C20589215ah c20589215ah = commentPublishModel.LIZ;
                        List<C20588815ad> list = c20590015ap.LIZLLL;
                        if (list != null) {
                            c20588815ad2 = (C20588815ad) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                        } else {
                            c20588815ad2 = null;
                        }
                        return new C20589415aj(c20589215ah, c20588815ad2, videoResponse.LIZ, videoResponse.LIZIZ, null, new ALambdaS55S2200000_42(string, strOptString3, this, commentPublishModel, 1));
                    }
                }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 91), 19), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 92), 19));
                Context context4 = getContext();
                Intrinsics.checkNotNull(disposableSubscribe2);
                C303020BnV.LIZ(context4, disposableSubscribe2);
            }
        } else {
            Context context5 = getContext();
            C0DYA c0dya = new C0DYA() { // from class: X.15aq
                @Override // X.C0DYA
                public final void LIZIZ() throws JSONException {
                    this.LIZ.LIZ(0, null, "成功");
                }

                @Override // X.C0DYA
                public final void LIZJ() throws JSONException {
                    this.LIZ.LIZ(1, null, "");
                }

                @Override // X.C0DYA
                public final void onFailed() throws JSONException {
                    this.LIZ.LIZ(-1, null, "publish failed");
                }
            };
            if ((context5 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context5) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                PreviewPanelFragment.Companion.getClass();
                PreviewPanelFragment previewPanelFragment = new PreviewPanelFragment();
                previewPanelFragment.jsBridgeCallBack = c0dya;
                previewPanelFragment.videoMaterial = strOptString;
                previewPanelFragment.imageMaterial = arrayList2;
                previewPanelFragment.shareInfoRequestParam = shareInfoRequestParam;
                previewPanelFragment.postCommentRequestParam = c20590015ap;
                previewPanelFragment.commentPageContext = context5;
                previewPanelFragment.show(supportFragmentManager, (String) null);
            }
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("code", 0);
        iReturn.onRawSuccess(jSONObject4);
    }

    public final void LIZ(int i, C01OL c01ol, String str) throws JSONException {
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        jSONObject.put("msg", str);
        if (c01ol != null) {
            try {
                jSONObject.put("data", FastJSONObject.anyToJSONObject(GsonUtil.LIZ(), c01ol));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.hy.bri.eco10", "senres1e", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        IECHostAppInfo iECHostAppInfo = ECBaseHostService.INSTANCE.getIECHostAppInfo();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("eventName", "ecPostCommentResponse");
        jSONObject2.put("data", jSONObject);
        iECHostAppInfo.notifyRnAndH5(jSONObject2);
        this.a.post(new Runnable() { // from class: X.15ao
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONObject;
                jSONObject3.put("eventName", "ecPostCommentResponse");
                jSONObject3.put("data", jSONObject4);
                ECLiveHybridUtil.enqueueEvent("notification", jSONObject3);
            }
        });
    }
}
