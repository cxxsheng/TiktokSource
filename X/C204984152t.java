package X;

import android.app.Activity;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDialogConstants;
import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import com.bytedance.ug.sdk.luckydog.window.notification.InAppNotificationModel;
import com.bytedance.ug.sdk.luckydog.window.notification.LuckyDogNotificationManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.152t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204984152t {
    public static final C204984152t LIZ = new C204984152t();

    static {
        new CopyOnWriteArrayList();
    }

    public static long LIZIZ() {
        TimeManager timeManagerInst = TimeManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
        long currentTimeStamp = timeManagerInst.getCurrentTimeStamp();
        if (currentTimeStamp == 0) {
            currentTimeStamp = System.currentTimeMillis();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentTime = ");
        sb.append(currentTimeStamp);
        LuckyDogLogger.i("FeedbackUtils", StringBuilderCache.release(sb));
        return currentTimeStamp;
    }

    public static boolean LIZJ(long j) {
        if (j == -1 || LIZIZ() <= j) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, android.graphics.Bitmap] */
    public static void LIZLLL(JSONObject jSONObject) throws JSONException {
        final int i;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("feedback_toast");
        if (jSONObjectOptJSONObject != null) {
            String title = jSONObjectOptJSONObject.optString("text", "");
            String subtitle = jSONObjectOptJSONObject.optString("sub_text", "");
            final ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            Intrinsics.checkExpressionValueIsNotNull(title, "title");
            concurrentHashMap.put(MiPushMessage.KEY_TITLE, title);
            Intrinsics.checkExpressionValueIsNotNull(subtitle, "subtitle");
            concurrentHashMap.put("subtitle", subtitle);
            String strOptString = jSONObjectOptJSONObject.optString("toast_key", "");
            AnonymousClass1535.LJIIIIZZ(title, strOptString);
            if (LIZJ(jSONObjectOptJSONObject.optLong("ts_expire_ms", 0L))) {
                LuckyDogLogger.i("FeedbackUtils", "toast 过期");
                return;
            }
            if (jSONObjectOptJSONObject.optInt("duration", 3) <= 3) {
                i = 0;
            } else {
                i = 1;
            }
            String strOptString2 = jSONObjectOptJSONObject.optString("pic_url", "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showFeedbackToast title = ");
            sb.append(title);
            sb.append(" subtitle = ");
            sb.append(subtitle);
            LuckyDogLogger.i("FeedbackUtils", StringBuilderCache.release(sb));
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = null;
            if (strOptString2 != null && strOptString2.length() != 0) {
                Activity activityLIZJ = AnonymousClass1534.LIZJ();
                Intrinsics.checkExpressionValueIsNotNull(activityLIZJ, "WindowPollUtils.getValidTopActivity()");
                objectRef.element = BitmapFactory.decodeResource(activityLIZJ.getResources(), R.drawable.__res_0x7f084493);
            }
            if (title.length() != 0) {
                AnonymousClass1535.LJIIIZ(title, strOptString);
                if (strOptString2 != null && strOptString2.length() != 0) {
                    ImagePreloadManager.getInstance().fetchImage(strOptString2, true, new ImagePreloadManager.Callback() { // from class: X.0gER
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
                        public final void onError() {
                            LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
                            Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKConfigManager, "LuckyDogSDKConfigManager.getInstance()");
                            luckyDogSDKConfigManager.getClass();
                            ToastUtil.showSymbolToast(LuckyDogSDKConfigManager.LIZIZ(), (ConcurrentHashMap<String, String>) concurrentHashMap, (Bitmap) objectRef.element, i);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
                        public final void onSuccess(String str) {
                            if (str != null && str.length() != 0) {
                                Ref.ObjectRef objectRef2 = objectRef;
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
                                T t2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null) {
                                    t2 = objectRef.element;
                                }
                                objectRef2.element = t2;
                            }
                            LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
                            Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKConfigManager, "LuckyDogSDKConfigManager.getInstance()");
                            luckyDogSDKConfigManager.getClass();
                            ToastUtil.showSymbolToast(LuckyDogSDKConfigManager.LIZIZ(), (ConcurrentHashMap<String, String>) concurrentHashMap, (Bitmap) objectRef.element, i);
                        }
                    });
                    return;
                }
                LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKConfigManager, "LuckyDogSDKConfigManager.getInstance()");
                luckyDogSDKConfigManager.getClass();
                ToastUtil.showSymbolToast(LuckyDogSDKConfigManager.LIZIZ(), (ConcurrentHashMap<String, String>) concurrentHashMap, (Bitmap) objectRef.element, i);
            }
        }
    }

    public static void LJ(JSONObject jSONObject) throws JSONException {
        Object objCreateFailure;
        ArrayList arrayList;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("feedback_notification");
        if (jSONObjectOptJSONObject != null) {
            try {
                objCreateFailure = (InAppNotificationModel) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), InAppNotificationModel.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.fee2.FeedbackUtils", "snot2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            InAppNotificationModel inAppNotificationModel = (InAppNotificationModel) objCreateFailure;
            if (inAppNotificationModel != null) {
                AnonymousClass1535.LIZLLL(inAppNotificationModel.notificationId, inAppNotificationModel.title, inAppNotificationModel.pushKey);
                LuckyDogLogger.i("FeedbackUtils", "showNotification call, notificationId = " + inAppNotificationModel.notificationId);
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("pos_url");
                if (jSONArrayOptJSONArray != null) {
                    Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), jSONArrayOptJSONArray.toString(), new TypeToken<ArrayList<String>>() { // from class: X.089m
                    }.getType());
                    Intrinsics.checkExpressionValueIsNotNull(objFromJson, "Gson().fromJson(optJSONA…yList<String>>() {}.type)");
                    arrayList = (ArrayList) objFromJson;
                } else {
                    arrayList = new ArrayList();
                }
                Activity activityLIZJ = AnonymousClass1534.LIZJ();
                if (!LIZJ(inAppNotificationModel.expireTimeMs) && LIZ(activityLIZJ, inAppNotificationModel.allowList, arrayList)) {
                    LuckyDogNotificationManager.LIZ(inAppNotificationModel);
                    return;
                }
                LuckyDogLogger.i("FeedbackUtils", "notification can't show not in allow_list or expire hasExpire = " + LIZJ(inAppNotificationModel.expireTimeMs));
            }
        }
    }

    public static void LJI(JSONObject jSONObject) throws JSONException {
        Object objCreateFailure;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("feedback_sidebar");
        if (jSONObjectOptJSONObject != null) {
            try {
                objCreateFailure = (C204928150p) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), C204928150p.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.fee2.FeedbackUtils", "showSidebar", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            C204928150p c204928150p = (C204928150p) objCreateFailure;
            if (c204928150p != null) {
                String strLJ = c204928150p.LJ();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("sidebar_key", strLJ);
                    LuckyDogAppLog.onAppLogEvent("luckydog_task_sidebar_receive", jSONObject2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "sendSideBarReceiveEvent", "org/json/JSONException", ProfileManager.VERSION);
                    LuckyDogLogger.e("WindowEventHelper", e.getLocalizedMessage(), e);
                }
                LuckyDogLogger.i("FeedbackUtils", "showSidebar call ");
                String strLIZJ = c204928150p.LIZJ();
                ArrayList arrayList = new ArrayList();
                if (strLIZJ != null && strLIZJ.length() != 0) {
                    arrayList.add(strLIZJ);
                    Activity activityLIZJ = AnonymousClass1534.LIZJ();
                    if (!LIZJ(c204928150p.LJII()) && LIZ(activityLIZJ, new ArrayList(), arrayList)) {
                        C204924150l c204924150l = C204924150l.c;
                        if (activityLIZJ == null) {
                            Intrinsics.throwNpe();
                        }
                        c204924150l.getClass();
                        C204924150l.LIZJ(activityLIZJ, c204928150p);
                        return;
                    }
                    if (LIZJ(c204928150p.LJII())) {
                        AnonymousClass1535.LJII(c204928150p.LJ(), "expire", false);
                        LuckyDogLogger.i("FeedbackUtils", "sidebar can't show expire");
                        return;
                    } else {
                        AnonymousClass1535.LJII(c204928150p.LJ(), "not allow", false);
                        LuckyDogLogger.i("FeedbackUtils", "sidebar can't show mot allow");
                        return;
                    }
                }
                AnonymousClass1535.LJII(c204928150p.LJ(), "pos_url is empty", false);
                LuckyDogLogger.i("FeedbackUtils", "pos_url is empty");
            }
        }
    }

    public static void LJFF(JSONObject jSONObject) throws JSONException {
        Object objCreateFailure;
        boolean z;
        ComponentName componentName;
        boolean z2;
        String lynxSchema;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("feedback_popup");
        if (jSONObjectOptJSONObject != null) {
            try {
                objCreateFailure = (PopupModel) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), PopupModel.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.fee2.FeedbackUtils", "showPopup", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            String className = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            PopupModel popupModel = (PopupModel) objCreateFailure;
            if (popupModel != null) {
                LuckyDogEventHelper.sendPopupReceiveEvent(popupModel.getPopupId(), popupModel.getTitle(), popupModel.getPopupKey(), "feedback", 0);
                long popupId = popupModel.getPopupId();
                LuckyDialogConstants.PopupType popupType = LuckyDialogConstants.PopupType.FEEDBACK_POP;
                C151E.LJFF(popupId, popupType.getType(), "feedback showPopup call", "feedback showPopup call", true);
                Activity activityLIZJ = AnonymousClass1534.LIZJ();
                if (!LIZJ(popupModel.getTsExpireMs()) && LIZ(activityLIZJ, popupModel.getAllowList(), popupModel.getPosUrl())) {
                    String lynxSchema2 = popupModel.getLynxSchema();
                    if (TextUtils.isEmpty(lynxSchema2)) {
                        LuckyDogLogger.i("FeedbackUtils", "resetPopSchema schema is empty");
                        lynxSchema = "";
                    } else {
                        Uri uriBuild = Uri.parse(lynxSchema2);
                        String queryParameter = uriBuild.getQueryParameter("buriedInfo");
                        if (queryParameter != null) {
                            new JSONObject();
                            try {
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(queryParameter).put("feedback_popup_key", popupModel.getPopupKey()));
                                Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "buriedInfo.put(\"feedback…odel.popupKey).toString()");
                                if (uriBuild.isHierarchical()) {
                                    LuckyDogLogger.i("FeedbackUtils", "removeQueryParameterSafely call");
                                    Uri.Builder builderClearQuery = uriBuild.buildUpon().clearQuery();
                                    Intrinsics.checkExpressionValueIsNotNull(builderClearQuery, "this.buildUpon().clearQuery()");
                                    for (String str : uriBuild.getQueryParameterNames()) {
                                        if (!Intrinsics.areEqual(str, "buriedInfo")) {
                                            Iterator<String> it = uriBuild.getQueryParameters(str).iterator();
                                            while (it.hasNext()) {
                                                builderClearQuery.appendQueryParameter(str, it.next());
                                            }
                                        }
                                    }
                                    uriBuild = builderClearQuery.build();
                                    Intrinsics.checkExpressionValueIsNotNull(uriBuild, "builder.build()");
                                }
                                lynxSchema = uriBuild.buildUpon().appendQueryParameter("buriedInfo", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).toString();
                                Intrinsics.checkExpressionValueIsNotNull(lynxSchema, "uri.buildUpon().appendQu…newBuriedInfo).toString()");
                                LuckyDogLogger.i("FeedbackUtils", "resetPopSchema res = " + lynxSchema);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.fee2.FeedbackUtils", "resetPopSchema", "java/lang/Exception", ProfileManager.VERSION);
                                LuckyDogLogger.e("FeedbackUtils", "resetPopSchema error buriedInfoData = ".concat(queryParameter));
                                lynxSchema = popupModel.getLynxSchema();
                            }
                        } else {
                            lynxSchema = popupModel.getLynxSchema();
                        }
                    }
                    popupModel.setLynxSchema(lynxSchema);
                    popupModel.setPopupType(3);
                    popupModel.setIsFeedbackPop(true);
                    C204985152u.LIZJ(popupModel);
                    return;
                }
                if (LIZJ(popupModel.getTsExpireMs())) {
                    LuckyDogEventHelper.popupRemoveBeforeEnqueueEvent(popupModel.getPopupId(), popupModel.getTitle(), popupModel.getPopupKey(), "feedback_expire");
                    long popupId2 = popupModel.getPopupId();
                    String title = popupModel.getTitle();
                    String popupKey = popupModel.getPopupKey();
                    if (popupModel.getIsForce() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C204938150z.LJI(popupId2, title, popupKey, "feedback", "feedback_expired", z2);
                    C151E.LJFF(popupModel.getPopupId(), popupType.getType(), "feedback showPopup popup can't show expire", "current = " + LIZIZ() + ", tsExpireMs = " + popupModel.getTsExpireMs(), false);
                    return;
                }
                LuckyDogEventHelper.popupRemoveBeforeEnqueueEvent(popupModel.getPopupId(), popupModel.getTitle(), popupModel.getPopupKey(), "feedback_not_in_allow_list");
                long popupId3 = popupModel.getPopupId();
                String title2 = popupModel.getTitle();
                String popupKey2 = popupModel.getPopupKey();
                if (popupModel.getIsForce() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                C204938150z.LJI(popupId3, title2, popupKey2, "feedback", "feedback_not_in_allow_list", z);
                long popupId4 = popupModel.getPopupId();
                String type = popupType.getType();
                StringBuilder sb = new StringBuilder("topActivity = ");
                if (activityLIZJ != null && (componentName = activityLIZJ.getComponentName()) != null) {
                    className = componentName.getClassName();
                }
                sb.append(className);
                sb.append(", allowlist = ");
                sb.append(popupModel.getAllowList());
                sb.append(" posUrl = ");
                sb.append(popupModel.getPosUrl());
                C151E.LJFF(popupId4, type, "feedback popup can't show not in allow_list", sb.toString(), false);
            }
        }
    }

    public static boolean LIZ(Activity activity, ArrayList arrayList, ArrayList arrayList2) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        String currentUrl;
        if (activity != null && !activity.isFinishing()) {
            Integer numValueOf4 = null;
            String className = null;
            if ((arrayList == null || arrayList.size() == 0) && (arrayList2 == null || arrayList2.size() == 0)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canShow: allowList'size = ");
                if (arrayList != null) {
                    numValueOf = Integer.valueOf(arrayList.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" , posUrl'size = ");
                if (arrayList2 != null) {
                    numValueOf4 = Integer.valueOf(arrayList2.size());
                }
                sb.append(numValueOf4);
                sb.append(' ');
                LuckyDogLogger.i("FeedbackUtils", StringBuilderCache.release(sb));
                return true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canShow: allowList'size = ");
            if (arrayList != null) {
                numValueOf2 = Integer.valueOf(arrayList.size());
            } else {
                numValueOf2 = null;
            }
            sb2.append(numValueOf2);
            sb2.append(" , allowList =  ");
            sb2.append(arrayList);
            sb2.append(' ');
            LuckyDogLogger.i("FeedbackUtils", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("canShow: posUrl'size = ");
            if (arrayList2 != null) {
                numValueOf3 = Integer.valueOf(arrayList2.size());
            } else {
                numValueOf3 = null;
            }
            sb3.append(numValueOf3);
            sb3.append(" , posUrl =  ");
            sb3.append(arrayList2);
            sb3.append(' ');
            LuckyDogLogger.i("FeedbackUtils", StringBuilderCache.release(sb3));
            ComponentName componentName = activity.getComponentName();
            if (componentName != null) {
                className = componentName.getClassName();
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("activity_name = ");
            sb4.append(className);
            sb4.append(", topActivity is finish = ");
            sb4.append(activity.isFinishing());
            LuckyDogLogger.i("FeedbackUtils", StringBuilderCache.release(sb4));
            if (!activity.isFinishing() && arrayList != null && arrayList.size() != 0 && CollectionsKt___CollectionsKt.contains(arrayList, className)) {
                LuckyDogLogger.i("FeedbackUtils", "canShow: in allowList");
                return true;
            }
            ILuckyDogAdapterCatConfig iLuckyDogAdapterCatConfig = C1146870fqE.LIZ.LIZLLL;
            if (iLuckyDogAdapterCatConfig != null) {
                currentUrl = iLuckyDogAdapterCatConfig.getCurrentLuckyCatUrl(activity);
            } else {
                currentUrl = "";
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("current_url = ");
            sb5.append(currentUrl);
            LuckyDogLogger.i("FeedbackUtils", StringBuilderCache.release(sb5));
            Intrinsics.checkExpressionValueIsNotNull(currentUrl, "currentUrl");
            if (currentUrl.length() <= 0 || arrayList2 == null || arrayList2.size() == 0 || !arrayList2.contains(currentUrl)) {
                return false;
            }
            LuckyDogLogger.i("FeedbackUtils", "canShow: in posUrl");
            return true;
        }
        LuckyDogLogger.i("FeedbackUtils", "topActivity is null or finished");
        return false;
    }
}
