package X;

import android.net.Uri;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AbsShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0uTX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709400uTX {
    public static final boolean LJIIL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (message.getMsgType() != 7 || baseContentLIZ == null || baseContentLIZ.getType() != 715) {
            return false;
        }
        return true;
    }

    public static final Pair<String, String> LJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() == 110 && C1731290v2q.LIZJ(message) == 110155) {
            JSONObject jSONObjectLIZLLL = LIZLLL(message);
            String strOptString = jSONObjectLIZLLL.optString("product_id");
            String str = "";
            if (strOptString == null) {
                strOptString = "";
            }
            String strOptString2 = jSONObjectLIZLLL.optString("author_id");
            if (strOptString2 != null) {
                str = strOptString2;
            }
            return new Pair<>(strOptString, str);
        }
        return null;
    }

    public static final HashMap<String, String> LJFF(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        String aiExt = C576640Mcl.LIZ(message).getAiExt();
        if (aiExt != null) {
            try {
                return LJIILIIL(new JSONObject(new JSONObject(aiExt).optString("log_map")));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ut.for63", "glma", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
                return null;
            }
        }
        return null;
    }

    public static final Pair<String, String> LJI(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() == 110 && C1731290v2q.LIZJ(message) == 110157) {
            JSONObject jSONObjectLIZLLL = LIZLLL(message);
            String strOptString = jSONObjectLIZLLL.optString("mp_id");
            String str = "";
            if (strOptString == null) {
                strOptString = "";
            }
            String strOptString2 = jSONObjectLIZLLL.optString("mp_name");
            if (strOptString2 != null) {
                str = strOptString2;
            }
            return new Pair<>(strOptString, str);
        }
        return null;
    }

    public static final String LJIIIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.isSelf()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("im-format-");
            sb.append(message.getMsgId());
            return StringBuilderCache.release(sb);
        }
        String str = message.getExt().get("a:avatar_req_id");
        if (str != null) {
            return str;
        }
        return "";
    }

    public static final String LJIIJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getMsgType() == 110 && C1731290v2q.LIZJ(message) == 110156) {
            String strOptString = LIZLLL(message).optString("service_card_type");
            if (strOptString == null) {
                return "";
            }
            return strOptString;
        }
        return null;
    }

    public static final boolean LJIIJJI(Message message) {
        String aiExt;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (C1709040uSx.LIZLLL(message) && (aiExt = C576640Mcl.LIZ(message).getAiExt()) != null) {
            try {
                return Intrinsics.areEqual(new JSONObject(aiExt).optString("model_name"), "deepseek");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ut.for63", "isDeepSeekResponse", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        }
        return false;
    }

    public static final HashMap<String, String> LJIILIIL(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.get(next).toString());
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045 A[PHI: r0
      0x0045: PHI (r0v6 java.lang.String) = (r0v5 java.lang.String), (r0v14 java.lang.String) binds: [B:18:0x0042, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(com.bytedance.im.core.model.Message r4) {
        /*
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r3 = r4.getMsgType()
            r0 = 8
            r1 = 1
            java.lang.String r2 = ""
            if (r3 == r0) goto L34
            r0 = 27
            if (r3 != r0) goto L33
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r4, r0, r1)
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent) r0
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r0 = r0.getOriginUrl()
            if (r0 == 0) goto L33
            java.util.List r1 = r0.getOriginUrlList()
            if (r1 == 0) goto L33
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L45
        L33:
            return r2
        L34:
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r4, r0, r1)
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent) r0
            if (r0 == 0) goto L33
            java.lang.String r0 = r0.getItemId()
            if (r0 != 0) goto L45
            return r2
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1709400uTX.LIZ(com.bytedance.im.core.model.Message):java.lang.String");
    }

    public static final Map<String, String> LIZJ(Message message) {
        String localKV;
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(message, "message");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        if (conversationLJII == null || (localKV = conversationLJII.getLocalKV("btm")) == null) {
            localKV = "";
        }
        try {
            mapEmptyMap = (Map) new Gson().fromJson(localKV, new TypeToken<Map<String, ? extends String>>() { // from class: X.088i
            }.getType());
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ut.for63", "strtma", "java/lang/Throwable", ProfileManager.VERSION);
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        return MapsKt__MapsKt.toMap(mapEmptyMap);
    }

    public static final JSONObject LIZLLL(Message message) {
        String str;
        ImDynamicPatch imDynamicPatch;
        Intrinsics.checkNotNullParameter(message, "message");
        ImBulletViewContent imBulletViewContent = (ImBulletViewContent) CommonExtKt.LJJJZ(message, ImBulletViewContent.class, true);
        if (imBulletViewContent == null || (imDynamicPatch = imBulletViewContent.getImDynamicPatch()) == null || (str = imDynamicPatch.raw_data) == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "whole_card"), "extra_info"), "log_info");
            Intrinsics.checkNotNull(jSONObject);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ut.for63", "getBulletLogInfo", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static final String LJII(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        boolean zAreEqual = Intrinsics.areEqual(message.getLocalExt().get("user_natural_speak"), ProfileManager.VERSION);
        boolean zAreEqual2 = Intrinsics.areEqual(message.getLocalExt().get("user_input_text"), ProfileManager.VERSION);
        boolean zAreEqual3 = Intrinsics.areEqual(message.getLocalExt().get("ai_guidance_send_msg"), ProfileManager.VERSION);
        boolean zAreEqual4 = Intrinsics.areEqual(message.getLocalExt().get("format_skill_send_msg"), ProfileManager.VERSION);
        boolean zAreEqual5 = Intrinsics.areEqual(message.getLocalExt().get("ext_format_topic_send_msg"), ProfileManager.VERSION);
        if (zAreEqual4) {
            String str = message.getLocalExt().get("format_skill_send_msg_method");
            if (str == null) {
                return "";
            }
            return str;
        }
        if (zAreEqual) {
            return "user_natural_speak";
        }
        if (zAreEqual2) {
            return "user_input_text";
        }
        if (zAreEqual5) {
            return MiPushMessage.KEY_TOPIC;
        }
        if (StringExtKt.isNotNullOrEmpty(message.getExt().get("a:format_query_from"))) {
            return "auto_send";
        }
        if (message.isSelf() && (message.getMsgType() == 27 || message.getMsgType() == 30)) {
            return "upload";
        }
        if (zAreEqual3) {
            return "guide_question";
        }
        if (Intrinsics.areEqual(message.getLocalExt().get("persona_button"), ProfileManager.VERSION)) {
            return "persona_button";
        }
        if (!C1709040uSx.LIZLLL(message)) {
            return "";
        }
        return "format_digital_human";
    }

    public static final String LJIIIIZZ(Message message) {
        String str;
        String url;
        Intrinsics.checkNotNullParameter(message, "<this>");
        int msgType = message.getMsgType();
        if (msgType != 5) {
            boolean z = true;
            if (msgType != 17) {
                if (msgType != 30) {
                    if (msgType != 110) {
                        if (msgType != 155) {
                            if (msgType != 7) {
                                if (msgType == 8) {
                                    return UGCMonitor.TYPE_VIDEO;
                                }
                                if (msgType != 26) {
                                    if (msgType == 27) {
                                        return "pic";
                                    }
                                } else {
                                    AbsShareWebContent absShareWebContent = (AbsShareWebContent) CommonExtKt.LJJJZ(message, ShareWebContent.class, true);
                                    if (C1731290v2q.LIZJ(message) == 2618) {
                                        Integer intOrNull = null;
                                        if (absShareWebContent == null) {
                                            url = null;
                                        } else {
                                            try {
                                                url = absShareWebContent.getUrl();
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ut.for63", "getReportMessageType", "java/lang/Exception", ProfileManager.VERSION);
                                                return "";
                                            }
                                        }
                                        Uri uri = Uri.parse(url);
                                        Intrinsics.checkNotNull(uri);
                                        String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "task_type");
                                        if (queryParameterSafely != null) {
                                            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameterSafely);
                                        }
                                        int type = FormatLivePlayInfo.TaskType.ScriptInteract.getType();
                                        if (intOrNull != null && intOrNull.intValue() == type) {
                                            return "production_play_script_card";
                                        }
                                        int type2 = FormatLivePlayInfo.TaskType.TopicInteract.getType();
                                        if (intOrNull != null && intOrNull.intValue() == type2) {
                                            return "production_topic_card";
                                        }
                                        int type3 = FormatLivePlayInfo.TaskType.E_Commerce.getType();
                                        if (intOrNull != null) {
                                            if (intOrNull.intValue() == type3) {
                                                return "production_commerce_card";
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (C1731290v2q.LIZJ(message) == 775) {
                                    return "scene_status_guidance";
                                }
                                if (C1731290v2q.LIZJ(message) == 715) {
                                    return "format_card";
                                }
                                return "text";
                            }
                        } else {
                            return "plog";
                        }
                    } else {
                        switch (C1731290v2q.LIZJ(message)) {
                            case 110155:
                                return "product_card";
                            case 110156:
                                return "service_card";
                            case 110157:
                                return "micro_app_card";
                        }
                    }
                    return "";
                }
                if (!message.isSelf()) {
                    return UGCMonitor.TYPE_VIDEO;
                }
                return "upload_video";
            }
            AudioContent audioContent = (AudioContent) CommonExtKt.LJJJZ(message, AudioContent.class, true);
            if (audioContent == null || !audioContent.isAINewVoice()) {
                z = false;
            }
            if (!z || (str = audioContent.audioContentType) == null) {
                return "audio";
            }
            return str;
        }
        return "emoji";
    }

    public static final String LIZIZ(Message message, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (StringExtKt.isNotNullOrEmpty(str)) {
            if (str == null) {
                return "";
            }
            return str;
        }
        int msgType = message.getMsgType();
        if (msgType != 8) {
            if (msgType != 27) {
                return "";
            }
            return "pic";
        }
        return UGCMonitor.TYPE_VIDEO;
    }
}
