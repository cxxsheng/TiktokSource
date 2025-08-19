package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.livetrace.ILiveGameTraceMonitor;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.settings.PublishGamePromoteParamSettings;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.port.in.recommend.State;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.16Z1, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16Z1 {
    public static final C16Z1 LIZ = new C16Z1();

    public static boolean LIZIZ(Integer num) {
        if (num != null && num.intValue() == 3) {
            return true;
        }
        return false;
    }

    public static Map LIZ(String anchorContent) {
        Unit unit;
        Intrinsics.checkNotNullParameter(anchorContent, "anchorContent");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(anchorContent).optJSONObject(MiPushMessage.KEY_CONTENT);
            if (jSONObjectOptJSONObject != null) {
                LIZLLL(linkedHashMap, jSONObjectOptJSONObject);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.an.uti.gam21", "con1anccon74ma", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return linkedHashMap;
        }
    }

    public static Map LJFF(ExtensionMisc extensionMisc) {
        String publishTitleString;
        String titleTagString;
        String zipUri;
        String embeddingUri;
        String recommendTagString;
        String string;
        String str;
        State state;
        String string2;
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        if (!((Boolean) PublishGamePromoteParamSettings.LIZ.getValue()).booleanValue()) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IPublishService.IPublishDataContainer publishDataContainer = extensionMisc.getPublishDataContainer();
        String lowerCase = "";
        if (publishDataContainer == null || (publishTitleString = publishDataContainer.getPublishTitleString()) == null) {
            publishTitleString = "";
        }
        linkedHashMap.put("publish_title", publishTitleString);
        IPublishService.IPublishDataContainer publishDataContainer2 = extensionMisc.getPublishDataContainer();
        if (publishDataContainer2 == null || (titleTagString = publishDataContainer2.getTitleTagString()) == null) {
            titleTagString = "";
        }
        linkedHashMap.put("title_tags", titleTagString);
        IPublishService.IPublishDataContainer publishDataContainer3 = extensionMisc.getPublishDataContainer();
        if (publishDataContainer3 == null || (zipUri = publishDataContainer3.getZipUri()) == null) {
            zipUri = "";
        }
        linkedHashMap.put("zip_uri", zipUri);
        IPublishService.IPublishDataContainer publishDataContainer4 = extensionMisc.getPublishDataContainer();
        if (publishDataContainer4 == null || (embeddingUri = publishDataContainer4.getEmbeddingUri()) == null) {
            embeddingUri = "";
        }
        linkedHashMap.put("embedding_uri", embeddingUri);
        IPublishService.IPublishDataContainer publishDataContainer5 = extensionMisc.getPublishDataContainer();
        if (publishDataContainer5 == null || (recommendTagString = publishDataContainer5.getRecommendTagString()) == null) {
            recommendTagString = "";
        }
        linkedHashMap.put("recommend_tags", recommendTagString);
        IPublishService.IPublishDataContainer publishDataContainer6 = extensionMisc.getPublishDataContainer();
        if (publishDataContainer6 == null || (string = Integer.valueOf(publishDataContainer6.getItemType()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("item_type", string);
        C731250SfY uploadFrameResult = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService().getUploadFrameResult(new C0SHE(null, null, null, null, 255));
        if (uploadFrameResult != null && (state = uploadFrameResult.LJ) != null && (string2 = state.toString()) != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            lowerCase = string2.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        linkedHashMap.put("recommend_frame_state", lowerCase);
        if (Intrinsics.areEqual(extensionMisc.getFromDraft(), Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("from_draft", str);
        return linkedHashMap;
    }

    public static void LIZJ(String str, Map map) {
        try {
            LIZLLL(map, new JSONObject(str));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.an.uti.gam21", "fil1wmj", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZLLL(Map map, JSONObject jSONObject) {
        String string;
        try {
            JSONArray jSONArrayNames = jSONObject.names();
            if (jSONArrayNames != null && jSONArrayNames.length() > 0) {
                int length = jSONArrayNames.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayNames.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        Object objOpt = jSONObject.opt(strOptString);
                        if (objOpt instanceof String) {
                            string = (String) objOpt;
                        } else if (objOpt == null || (string = objOpt.toString()) == null) {
                            string = "";
                        }
                        map.put(strOptString, string);
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.an.uti.gam21", "fil1wmj", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static Map LJ(AVPublishContentType aVPublishContentType, ExtensionMisc extensionMisc) {
        Object obj;
        String str;
        State state;
        String string;
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String shootWay = extensionMisc.getMobParam().getShootWay();
        String lowerCase = "";
        if (shootWay == null) {
            shootWay = "";
        }
        linkedHashMap.put("shoot_way", shootWay);
        String creationId = extensionMisc.getMobParam().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        linkedHashMap.put("creation_id", creationId);
        linkedHashMap.put("group_id", extensionMisc.getAwemeId());
        String strLIZIZ = C1289670jYY.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getVideoId(...)");
        linkedHashMap.put("from_group_id", strLIZIZ);
        AVPublishContentType aVPublishContentType2 = AVPublishContentType.EditAweme;
        String str2 = ProfileManager.VERSION;
        if (aVPublishContentType != aVPublishContentType2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_reedit", obj);
        IPublishService.IPublishDataContainer publishDataContainer = extensionMisc.getPublishDataContainer();
        if (publishDataContainer != null && publishDataContainer.getItemType() == 2) {
            str = "graphics";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        linkedHashMap.put("media_type", str);
        C731250SfY uploadFrameResult = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService().getUploadFrameResult(new C0SHE(null, null, null, null, 255));
        if (uploadFrameResult != null && (state = uploadFrameResult.LJ) != null && (string = state.toString()) != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            lowerCase = string.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        linkedHashMap.put("recommend_frame_state", lowerCase);
        if (!Intrinsics.areEqual(extensionMisc.getFromDraft(), Boolean.TRUE)) {
            str2 = "0";
        }
        linkedHashMap.put("from_draft", str2);
        return linkedHashMap;
    }

    public static void LJIIJ(AnchorTransData anchorTransData, AnchorPublishStruct anchorPublishStruct) {
        if (anchorTransData != null && anchorPublishStruct != null) {
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String strLJII = anchorPublishStruct.LJII();
                if (strLJII != null) {
                    LIZJ(strLJII, linkedHashMap);
                }
                String id = anchorTransData.getId();
                if (id == null) {
                    id = "";
                }
                linkedHashMap.put("game_id", id);
                linkedHashMap.put("promote_scene", UGCMonitor.TYPE_VIDEO);
                linkedHashMap.put("business_type", String.valueOf(AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()));
                JSONObject jSONObjectOptJSONObject = new JSONObject(anchorTransData.getAnchorContent()).optJSONObject(MiPushMessage.KEY_CONTENT);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("game_name");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    linkedHashMap.put("game_name", strOptString);
                }
                Map<String, String> eventParams = anchorTransData.getEventParams();
                if (eventParams != null) {
                    for (Map.Entry<String, String> entry : eventParams.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                anchorTransData.setEventParams(linkedHashMap);
                Map<String, String> finishEventParams = anchorTransData.getFinishEventParams();
                if (finishEventParams != null) {
                    for (Map.Entry<String, String> entry2 : finishEventParams.entrySet()) {
                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                }
                anchorTransData.setFinishEventParams(linkedHashMap);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.an.uti.gam21", "segapro6pubd", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LJIIIIZZ(ExtensionMisc extensionMisc, AVPublishContentType aVPublishContentType, String entranceType) {
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("business_type", String.valueOf(AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()));
        linkedHashMap.put("enter_from", "video_post_page");
        linkedHashMap.put("entrance_type", entranceType);
        linkedHashMap.putAll(LJ(aVPublishContentType, extensionMisc));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("label_show", linkedHashMap, "com.ss.android.ugc.aweme.commercialize.anchor.util.GamePromotePublishHelper", "com.ss.android.ugc.aweme.commercialize.anchor.util.GamePromotePublishHelper", "mobLabelShow", "(Lcom/ss/android/ugc/aweme/services/publish/ExtensionMisc;Lcom/ss/android/ugc/aweme/services/publish/AVPublishContentType;Ljava/lang/String;)V", "0");
    }

    public final void LJII(ExtensionMisc extensionMisc, AVPublishContentType aVPublishContentType, AnchorPublishStruct anchorPublishStruct, String entranceType) {
        boolean z;
        BaseShortVideoContext editModel;
        EditReportModel editReportModel;
        String activityMobJson;
        String strLJII;
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "video_post_page");
        linkedHashMap.put("entrance_type", entranceType);
        linkedHashMap.putAll(LJ(aVPublishContentType, extensionMisc));
        if (anchorPublishStruct != null && (strLJII = anchorPublishStruct.LJII()) != null) {
            LIZJ(strLJII, linkedHashMap);
        }
        IExtensionEditModelDelegate modelDelegate = extensionMisc.getModelDelegate();
        if (modelDelegate != null && (editModel = modelDelegate.getEditModel()) != null && (editReportModel = editModel.getEditReportModel()) != null && (activityMobJson = editReportModel.getActivityMobJson()) != null) {
            LIZJ(activityMobJson, linkedHashMap);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("game_label_entrance_show", linkedHashMap, "com.ss.android.ugc.aweme.commercialize.anchor.util.GamePromotePublishHelper", "com.ss.android.ugc.aweme.commercialize.anchor.util.GamePromotePublishHelper", "mobLabelEntranceShow", "(Lcom/ss/android/ugc/aweme/services/publish/ExtensionMisc;Lcom/ss/android/ugc/aweme/services/publish/AVPublishContentType;Lcom/ss/android/ugc/aweme/commercialize/anchor/AnchorPublishStruct;Ljava/lang/String;)V", "0");
        String creationId = extensionMisc.getMobParam().getCreationId();
        if (aVPublishContentType == AVPublishContentType.EditAweme) {
            z = true;
        } else {
            z = false;
        }
        LJIIIZ("label_show", creationId, linkedHashMap, z, true);
    }

    public static void LJI(AnchorTransData data, ExtensionMisc extensionMisc, AVPublishContentType aVPublishContentType, AnchorPublishStruct anchorPublishStruct) {
        String uid;
        boolean z;
        String strLJII;
        BaseShortVideoContext editModel;
        EditReportModel editReportModel;
        String activityMobJson;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null || (uid = curUser.getUid()) == null) {
            uid = "";
        }
        linkedHashMap.put("author_id", uid);
        linkedHashMap.put("business_type", String.valueOf(data.getBusinessType()));
        linkedHashMap.putAll(LJ(aVPublishContentType, extensionMisc));
        IExtensionEditModelDelegate modelDelegate = extensionMisc.getModelDelegate();
        if (modelDelegate != null && (editModel = modelDelegate.getEditModel()) != null && (editReportModel = editModel.getEditReportModel()) != null && (activityMobJson = editReportModel.getActivityMobJson()) != null) {
            LIZJ(activityMobJson, linkedHashMap);
        }
        if (anchorPublishStruct != null && (strLJII = anchorPublishStruct.LJII()) != null) {
            LIZJ(strLJII, linkedHashMap);
        }
        linkedHashMap.putAll(LIZ(data.getAnchorContent()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_label_success", linkedHashMap, "com.ss.android.ugc.aweme.commercialize.anchor.util.GamePromotePublishHelper", "com.ss.android.ugc.aweme.commercialize.anchor.util.GamePromotePublishHelper", "mobLabelAddSuccess", "(Lcom/ss/android/ugc/aweme/services/publish/AnchorTransData;Lcom/ss/android/ugc/aweme/services/publish/ExtensionMisc;Lcom/ss/android/ugc/aweme/services/publish/AVPublishContentType;Lcom/ss/android/ugc/aweme/commercialize/anchor/AnchorPublishStruct;)V", "0");
        String creationId = extensionMisc.getMobParam().getCreationId();
        boolean z2 = true;
        if (aVPublishContentType == AVPublishContentType.EditAweme) {
            z = true;
        } else {
            z = false;
        }
        Integer source = data.getSource();
        if (source != null && source.intValue() == 3) {
            z2 = false;
        }
        LJIIIZ("add_label_success", creationId, linkedHashMap, z, z2);
    }

    public static void LJIIIZ(String step, String str, Map map, boolean z, boolean z2) {
        ILiveGameTraceMonitor gameTraceMonitor;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(step, "step");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.an.uti.gam21", "mogatra1e", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        Result.m1866constructorimpl(jSONObject2.put("is_reedit", str3));
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (gameTraceMonitor = liveService.getGameTraceMonitor()) != null) {
            if (z2) {
                str2 = "active_promote";
            } else {
                str2 = "passive_promote";
            }
            gameTraceMonitor.reportTraceEvent("video_promote", str2, step, str, null, null, jSONObject2, null, jSONObject);
        }
    }
}
