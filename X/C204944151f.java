package X;

import O.O;
import android.app.Activity;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.DependManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.network.NetUtil;
import com.bytedance.ug.sdk.luckydog.api.task.resource.ILuckyDogResourceRequestApi;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.api.window.DialogProperty;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDialogConstants;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.bytedance.ug.sdk.luckydog.service.ILuckyCatService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.151f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204944151f {
    public static boolean LIZIZ;
    public static PopupModel LIZJ;
    public static C968790bD0 LIZLLL;
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public static volatile boolean LJI;
    public static volatile boolean LJII;
    public static volatile boolean LJIIIZ;
    public static final WeakHandler LJIIJ;
    public static final C152H LIZ = new C152H();
    public static String LJIIIIZZ = "";

    static {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new WeakHandler.IHandler() { // from class: X.1525
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
                if (message != null && message.what == 1) {
                    LuckyDogLogger.i("LuckyDogResourceManager", "block popup queue timeout");
                    LuckyDogSDKApiManager.getInstance().LJIILIIL("LuckyDogResourceManager.handleMsg");
                }
            }
        });
        QmiHandler.setName2(weakHandler, "LuckyDogResourceManager_<clinit>_mHandler");
        LJIIJ = weakHandler;
    }

    public static Activity LIZ() {
        Activity[] activityStack = LifecycleSDK.getActivityStack();
        if (activityStack != null) {
            int i = 0;
            if (activityStack.length != 0) {
                int length = activityStack.length - 1;
                if (length >= 0) {
                    while (true) {
                        Activity activity = activityStack[length - i];
                        if (activity != null && !activity.isFinishing()) {
                            return activity;
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
                return LifecycleSDK.getTopActivity();
            }
        }
        LuckyDogALog.i("LuckyDogResourceManager", "getValidTopActivity, activityStack is empty");
        return null;
    }

    public static void LIZLLL() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDogPluginReady call, isPopupPendingByDogPlugin: ");
        sb.append(LJ);
        sb.append(", pendingPopupModel != null: ");
        if (LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        LuckyDogLogger.i("LuckyDogResourceManager", StringBuilderCache.release(sb));
        if (LJ && LIZJ != null) {
            LJ = false;
            ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
            if (luckyDogSDKImpl != null) {
                luckyDogSDKImpl.dialogEnqueueShow(LIZJ);
            }
            LuckyDogSDKApiManager.getInstance().LJIILIIL("LuckyDogResourceManager.onDogPluginReady");
        }
    }

    public static boolean LIZJ(String str) {
        LuckyDogLogger.i("LuckyDogResourceManager", O.C("isLuckyDogResourceSchema() on call; schema = ", str));
        if (!TextUtils.isEmpty(str)) {
            try {
                Uri uri = Uri.parse(str);
                if (uri == null || !Intrinsics.areEqual("luckydog", uri.getHost())) {
                    return false;
                }
                if (!Intrinsics.areEqual("/resource", uri.getPath())) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.res2.LuckyDogResourceManager", "isLuckyDogResourceSchema", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e("LuckyDogResourceManager", th.getMessage());
            }
        }
        return false;
    }

    public static void LJI(PopupModel popupModel) throws JSONException {
        if (popupModel == null) {
            LuckyDogLogger.i("LuckyDogResourceManager", "showResourcePopup popupModel == null");
            return;
        }
        LuckyDogLogger.i("LuckyDogResourceManager", "showResourcePopup show");
        popupModel.LJ(DialogProperty.Priority.Highest.value);
        LuckyDogEventHelper.sendPopupReceiveEvent(popupModel.getPopupId(), popupModel.getTitle(), popupModel.getPopupKey(), "resource_launch", 0);
        long popupId = popupModel.getPopupId();
        LuckyDialogConstants.PopupType popupType = LuckyDialogConstants.PopupType.RESOURCE_POP;
        LuckyDogSDKApiManager.LJIIJ(popupId, popupType.getType(), "showResourcePopup show", "showResourcePopup show", true);
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            luckyDogSDKImpl.dialogEnqueueShow(popupModel);
            LuckyDogSDKApiManager.getInstance().LJIILIIL("LuckyDogResourceManager.showResourcePopup");
            return;
        }
        LuckyDogLogger.i("LuckyDogResourceManager", "showResourcePopup isPopupPendingByDogPlugin");
        LuckyDogSDKApiManager.LJIIJ(popupModel.getPopupId(), popupType.getType(), "showResourcePopup show plugin not ready", "plugin_not_ready", false);
        C204938150z.LJIIIZ(popupModel.getPopupId(), popupModel.getTitle(), popupModel.getPopupKey(), "resource_launch", "plugin_not_ready", false);
        LJ = true;
        LIZJ = popupModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C204944151f.LIZIZ(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(X.C968790bD0 r11) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C204944151f.LJ(X.0bD0):void");
    }

    public static void LJIIIIZZ(ILuckyDogResourceRequestApi iLuckyDogResourceRequestApi, Map map) {
        if (SharePrefHelper.getInstance().getPref("enable_retry_request_resource", Boolean.FALSE) && !LIZIZ) {
            LuckyDogLogger.i("LuckyDogResourceManager", "tryRetryRequest");
            LIZIZ = true;
            LJFF(iLuckyDogResourceRequestApi, map);
            return;
        }
        LuckyDogSDKApiManager.getInstance().LJIILIIL("LuckyDogResourceManager.tryRetryRequest");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.151j, java.lang.Runnable] */
    public static void LJII(final int i, final String str) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str2 = "";
        objectRef.element = "";
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = "";
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("luckydog_resource_launch_from");
                T t2 = queryParameter;
                if (queryParameter == null) {
                    t2 = "";
                }
                objectRef.element = t2;
                String queryParameter2 = uri.getQueryParameter("luckydog_resource_id");
                T t3 = queryParameter2;
                if (queryParameter2 == null) {
                    t3 = "";
                }
                objectRef2.element = t3;
                String queryParameter3 = uri.getQueryParameter("luckydog_resource_custom_qkv");
                T t4 = str2;
                if (queryParameter3 != null) {
                    t4 = queryParameter3;
                }
                objectRef3.element = t4;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.res2.LuckyDogResourceManager", "tryRequestResource", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogResourceManager", th.getMessage());
        }
        LIZIZ = false;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ?? r4 = new Runnable() { // from class: X.151j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LinkedHashMap linkedHashMap;
                Uri uri2;
                Set<String> queryParameterNames;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryRequestResource time diff-");
                sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                LuckyDogALog.i("LuckyDogResourceManager", StringBuilderCache.release(sb));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("launch_mode", Integer.valueOf(i));
                linkedHashMap2.put("launch_from", objectRef.element);
                linkedHashMap2.put("launch_resource_id", objectRef2.element);
                linkedHashMap2.put("launch_custom_qkv", objectRef3.element);
                C152H c152h = C204944151f.LIZ;
                String str3 = str;
                if (TextUtils.isEmpty(str3)) {
                    LuckyDogLogger.i("LuckyDogResourceManager", "getAllParamsFromSchema url is empty");
                    linkedHashMap = new LinkedHashMap();
                } else {
                    try {
                        uri2 = Uri.parse(str3);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.ta.res2.LuckyDogResourceManager", "getAllParamsFromSchema", "java/lang/Exception", ProfileManager.VERSION);
                        LuckyDogLogger.e("LuckyDogResourceManager", "getAllParamsFromSchema error: " + e.getMessage());
                    }
                    if (uri2 != null && (queryParameterNames = uri2.getQueryParameterNames()) != null && (!queryParameterNames.isEmpty())) {
                        linkedHashMap = new LinkedHashMap();
                        for (String str4 : queryParameterNames) {
                            if (str4 != null) {
                                String queryParameter4 = uri2.getQueryParameter(str4);
                                if (queryParameter4 == null) {
                                    queryParameter4 = "";
                                }
                                linkedHashMap.put(str4, queryParameter4);
                            }
                        }
                    } else {
                        linkedHashMap = new LinkedHashMap();
                    }
                }
                linkedHashMap2.put("launch_schema_params", linkedHashMap);
                ILuckyDogResourceRequestApi requestApi = (ILuckyDogResourceRequestApi) NetUtil.LIZIZ("https://polaris.zijieapi.com/").create(ILuckyDogResourceRequestApi.class);
                C152H c152h2 = C204944151f.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(requestApi, "requestApi");
                C204944151f.LJFF(requestApi, linkedHashMap2);
            }
        };
        ILuckyCatService iLuckyCatService = (ILuckyCatService) UgServiceMgr.get(ILuckyCatService.class);
        if (iLuckyCatService == 0) {
            LuckyDogALog.i("LuckyDogResourceManager", "luckycatService == null");
            LuckyDogApiConfigManager.INSTANCE.execute(r4);
        } else {
            LuckyDogALog.i("LuckyDogResourceManager", "luckycatService.submitCPURunnable");
            iLuckyCatService.LJJJJLL(r4);
        }
    }

    public static void LJFF(ILuckyDogResourceRequestApi iLuckyDogResourceRequestApi, Map map) {
        JsonObject jsonObject;
        try {
            SsResponse<C151X<JsonObject>> ssResponseExecute = iLuckyDogResourceRequestApi.getResourceLaunch(map).execute();
            boolean z = true;
            Object objValueOf = null;
            if (ssResponseExecute != null && ssResponseExecute.isSuccessful() && ssResponseExecute.body() != null) {
                C151X<JsonObject> c151xBody = ssResponseExecute.body();
                if (c151xBody != null && c151xBody.LIZ == 0 && (jsonObject = c151xBody.LJ) != null) {
                    String string = jsonObject.toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "body.data.toString()");
                    AnonymousClass1520 anonymousClass1520 = (AnonymousClass1520) new Gson().fromJson(string, AnonymousClass1520.class);
                    String strLIZLLL = anonymousClass1520.LIZLLL();
                    if (strLIZLLL != null) {
                        int iHashCode = strLIZLLL.hashCode();
                        if (iHashCode != 106852524) {
                            if (iHashCode == 1449033559 && strLIZLLL.equals("redirectto")) {
                                LJ(anonymousClass1520.LIZJ());
                                return;
                            }
                        } else if (strLIZLLL.equals("popup")) {
                            LJI(anonymousClass1520.LIZIZ());
                            return;
                        }
                    }
                    LuckyDogSDKApiManager.getInstance().LJIILIIL("LuckyDogResourceManager.requestLaunchResource");
                    return;
                }
                StringBuilder sb = new StringBuilder("update resource fail, errorNo = ");
                if (c151xBody != null) {
                    objValueOf = Integer.valueOf(c151xBody.LIZ);
                }
                sb.append(objValueOf);
                sb.append(", data is null? ");
                if (c151xBody != null && c151xBody.LJ != null) {
                    z = false;
                }
                sb.append(z);
                LuckyDogLogger.i("LuckyDogResourceManager", sb.toString());
                LJIIIIZZ(iLuckyDogResourceRequestApi, map);
                return;
            }
            StringBuilder sb2 = new StringBuilder("update resource fail, resp success? ");
            if (ssResponseExecute != null) {
                objValueOf = Boolean.valueOf(ssResponseExecute.isSuccessful());
            }
            sb2.append(objValueOf);
            sb2.append(", body is null? ");
            if (ssResponseExecute != null && ssResponseExecute.body() != null) {
                z = false;
            }
            sb2.append(z);
            LuckyDogLogger.i("LuckyDogResourceManager", sb2.toString());
            LJIIIIZZ(iLuckyDogResourceRequestApi, map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.ta.res2.LuckyDogResourceManager", "requestLaunchResource", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogResourceManager", "update resource fail, exception : " + e.getMessage());
            LJIIIIZZ(iLuckyDogResourceRequestApi, map);
        }
    }
}
