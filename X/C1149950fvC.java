package X;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149950fvC {
    public static final IIMService LIZ;

    static {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        Intrinsics.checkNotNullExpressionValue(iIMServiceCreateIIMServicebyMonsterPlugin, "getService(...)");
        LIZ = iIMServiceCreateIIMServicebyMonsterPlugin;
    }

    public static boolean LIZ(Activity activity) {
        if (activity == null) {
            activity = ActivityStack.getTopActivity();
        }
        if (activity == null) {
            return false;
        }
        String localClassName = activity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "live.LivePlayActivity", false, 2, (Object) null)) {
            String localClassName2 = activity.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName2, "getLocalClassName(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "live.LivePlayActivityV2", false, 2, (Object) null)) {
                String localClassName3 = activity.getLocalClassName();
                Intrinsics.checkNotNullExpressionValue(localClassName3, "getLocalClassName(...)");
                if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName3, (CharSequence) "detail.ui.DetailActivity", false, 2, (Object) null)) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static boolean LIZIZ(Activity activity) {
        if (activity == null) {
            activity = ActivityStack.getTopActivity();
        }
        if (activity == null) {
            return false;
        }
        boolean zIsLiveRoomCartShow = C1027220cjF.LIZIZ().isLiveRoomCartShow();
        String localClassName = activity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "live.LivePlayActivity", false, 2, (Object) null)) {
            String localClassName2 = activity.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName2, "getLocalClassName(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "live.LivePlayActivityV2", false, 2, (Object) null)) {
                return false;
            }
        }
        if (!zIsLiveRoomCartShow) {
            return false;
        }
        return true;
    }

    public static String LJFF(Activity activity) {
        String innerPushEnterFrom;
        String innerPushEnterFrom2;
        IIMService iIMService = LIZ;
        IIMMainProxy imMainProxy = iIMService.getImMainProxy();
        if (imMainProxy != null) {
            innerPushEnterFrom = imMainProxy.getInnerPushEnterFrom();
        } else {
            innerPushEnterFrom = null;
        }
        if (Intrinsics.areEqual(innerPushEnterFrom, "homepage_hot")) {
            return "feed";
        }
        IIMMainProxy imMainProxy2 = iIMService.getImMainProxy();
        if (imMainProxy2 != null) {
            innerPushEnterFrom2 = imMainProxy2.getInnerPushEnterFrom();
        } else {
            innerPushEnterFrom2 = null;
        }
        if (Intrinsics.areEqual(innerPushEnterFrom2, "homepage_follow")) {
            return "follow";
        }
        if (LIZ(activity) && C1027220cjF.LIZIZ().isLiveRoomCartShow()) {
            return "live_business";
        }
        if (LIZ(activity) && !C1027220cjF.LIZIZ().isLiveRoomCartShow()) {
            return "live_other";
        }
        if (activity == null && (activity = ActivityStack.getTopActivity()) == null) {
            return "other";
        }
        String localClassName = activity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "live.LiveDummyActivity", false, 2, (Object) null)) {
            return "other";
        }
        return "mall";
    }

    public static boolean LJ(Activity activity, InnerPushMessage innerPushMessage) {
        String extraStr;
        JSONObject jSONObject;
        if (LIZIZ(activity) && innerPushMessage != null && (extraStr = innerPushMessage.getExtraStr()) != null) {
            try {
                jSONObject = new JSONObject(extraStr);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pus.ShoppingPushHelper", "checkIsLiveShoppingPigeonMessage", "org/json/JSONException", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            if (Intrinsics.areEqual(jSONObject.optString("ecommerce_type"), "pigeon_push")) {
                return true;
            }
        }
        return false;
    }

    public static String LIZJ(Activity activity, InnerPushContent innerPushContent) {
        InnerPushMessage message;
        String schema;
        String queryParameter;
        boolean z;
        String string;
        List<String> listEmptyList;
        ILiveRoomService iLiveRoomServiceRoomService;
        Room currentRoomFromRoomContext;
        ILiveRoomService iLiveRoomServiceRoomService2;
        Room currentRoomFromRoomContext2;
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        String ownerUserIdString = null;
        if (innerPushContent != null) {
            message = innerPushContent.getMessage();
        } else {
            message = null;
        }
        String str = "";
        if (!LJ(activity, message)) {
            return "";
        }
        if (activity == null) {
            activity = ActivityStack.getTopActivity();
        }
        if (activity != null && LIZIZ(activity) && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManagerExt.getOrNull(ILiveVideoFloatWindowService.class)) != null) {
            InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
            innerFloatExtra.setRequestPage("ecom_consulting");
            iLiveVideoFloatWindowService.startShowFloatInNextLifecycle(activity, innerFloatExtra);
        }
        if (innerPushContent != null) {
            schema = innerPushContent.getSchema();
        } else {
            schema = null;
        }
        Uri uriBuild = Uri.parse(schema);
        if (uriBuild != null) {
            try {
                queryParameter = uriBuild.getQueryParameter("url");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pus.ShoppingPushHelper", "safgqpar1", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (queryParameter == null) {
                queryParameter = "";
            }
        } else {
            queryParameter = null;
        }
        if (queryParameter != null && queryParameter.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject.put("enter_from", "ecom_live_push");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (iLiveRoomServiceRoomService2 = liveService.roomService()) != null && (currentRoomFromRoomContext2 = iLiveRoomServiceRoomService2.getCurrentRoomFromRoomContext()) != null) {
            string = Long.valueOf(currentRoomFromRoomContext2.getRoomId()).toString();
        } else {
            string = null;
        }
        ILiveService liveService2 = TTLiveService.getLiveService();
        if (liveService2 != null && (iLiveRoomServiceRoomService = liveService2.roomService()) != null && (currentRoomFromRoomContext = iLiveRoomServiceRoomService.getCurrentRoomFromRoomContext()) != null) {
            ownerUserIdString = currentRoomFromRoomContext.getOwnerUserIdString();
        }
        jSONObject.put("room_id", string);
        jSONObject.put("anchor_id", ownerUserIdString);
        builderBuildUpon.appendQueryParameter("ecom_send_message_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        String string2 = builderBuildUpon.build().toString();
        if (uriBuild != null) {
            try {
                String queryParameter2 = uriBuild.getQueryParameter("url");
                if (queryParameter2 != null) {
                    str = queryParameter2;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.pus.ShoppingPushHelper", "safgqpar1", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!TextUtils.isEmpty(str)) {
                Uri.Builder builderBuildUpon2 = uriBuild.buildUpon();
                Intrinsics.checkNotNullExpressionValue(builderBuildUpon2, "buildUpon(...)");
                builderBuildUpon2.clearQuery();
                for (String str2 : uriBuild.getQueryParameterNames()) {
                    if (!Intrinsics.areEqual(str2, "url")) {
                        Intrinsics.checkNotNull(str2);
                        try {
                            listEmptyList = uriBuild.getQueryParameters(str2);
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.pus.ShoppingPushHelper", "safeGetQueryParameters", "java/lang/Exception", ProfileManager.VERSION);
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        Iterator<String> it = listEmptyList.iterator();
                        while (it.hasNext()) {
                            builderBuildUpon2.appendQueryParameter(str2, it.next());
                        }
                    } else {
                        builderBuildUpon2.appendQueryParameter(str2, string2);
                    }
                }
                uriBuild = builderBuildUpon2.build();
            }
        }
        String string3 = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return string3;
    }

    public static void LIZLLL(InnerPushMessage innerPushMessage, String actionType, String pushWidgetType) throws JSONException {
        String string;
        ILiveRoomService iLiveRoomServiceRoomService;
        Room currentRoomFromRoomContext;
        ILiveRoomService iLiveRoomServiceRoomService2;
        Room currentRoomFromRoomContext2;
        String string2;
        ILiveRoomService iLiveRoomServiceRoomService3;
        Room currentRoomFromRoomContext3;
        ILiveRoomService iLiveRoomServiceRoomService4;
        Room currentRoomFromRoomContext4;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(pushWidgetType, "pushWidgetType");
        String ownerUserIdString = null;
        if (!LJ(null, innerPushMessage)) {
            return;
        }
        if (Intrinsics.areEqual(actionType, "show")) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject.put("consultation_type", "shop");
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && (iLiveRoomServiceRoomService4 = liveService.roomService()) != null && (currentRoomFromRoomContext4 = iLiveRoomServiceRoomService4.getCurrentRoomFromRoomContext()) != null) {
                string2 = Long.valueOf(currentRoomFromRoomContext4.getRoomId()).toString();
            } else {
                string2 = null;
            }
            ILiveService liveService2 = TTLiveService.getLiveService();
            if (liveService2 != null && (iLiveRoomServiceRoomService3 = liveService2.roomService()) != null && (currentRoomFromRoomContext3 = iLiveRoomServiceRoomService3.getCurrentRoomFromRoomContext()) != null) {
                ownerUserIdString = currentRoomFromRoomContext3.getOwnerUserIdString();
            }
            jSONObject.put("room_id", string2);
            jSONObject.put("anchor_id", ownerUserIdString);
            jSONObject.put("from_user_id", "");
            jSONObject.put("pigeon_inner_push_widget_type", pushWidgetType);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_ecom_live_push", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.push.ShoppingPushHelper", "com.ss.android.ugc.aweme.commerce.sdk.push.ShoppingPushHelper", "mobShowLivePushLog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            return;
        }
        if (!Intrinsics.areEqual(actionType, "click")) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject2.put("consultation_type", "shop");
        ILiveService liveService3 = TTLiveService.getLiveService();
        if (liveService3 != null && (iLiveRoomServiceRoomService2 = liveService3.roomService()) != null && (currentRoomFromRoomContext2 = iLiveRoomServiceRoomService2.getCurrentRoomFromRoomContext()) != null) {
            string = Long.valueOf(currentRoomFromRoomContext2.getRoomId()).toString();
        } else {
            string = null;
        }
        ILiveService liveService4 = TTLiveService.getLiveService();
        if (liveService4 != null && (iLiveRoomServiceRoomService = liveService4.roomService()) != null && (currentRoomFromRoomContext = iLiveRoomServiceRoomService.getCurrentRoomFromRoomContext()) != null) {
            ownerUserIdString = currentRoomFromRoomContext.getOwnerUserIdString();
        }
        jSONObject2.put("room_id", string);
        jSONObject2.put("anchor_id", ownerUserIdString);
        jSONObject2.put("from_user_id", "");
        jSONObject2.put("pigeon_inner_push_widget_type", pushWidgetType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_ecom_live_push", jSONObject2, "com.ss.android.ugc.aweme.commerce.sdk.push.ShoppingPushHelper", "com.ss.android.ugc.aweme.commerce.sdk.push.ShoppingPushHelper", "mobClickLivePushLog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
