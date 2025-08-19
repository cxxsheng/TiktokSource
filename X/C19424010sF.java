package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.ugc.aweme.TCVideoRedPacketStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.10sF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19424010sF {
    public static long LIZ = -1;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZIZ(Integer num, String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action", action);
        eventMapBuilderNewBuilder.appendParam("enter_method", "jsb");
        if (num != null) {
            eventMapBuilderNewBuilder.appendParam("result", num.intValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pineapple_rp_monitor_follow", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pineapple.RPMob", "com.ss.android.ugc.aweme.pineapple.RPMob", "monitorFollowEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "0");
    }

    public static void LIZ(boolean z, Aweme aweme, String enterFrom, FeedParam feedParam, Integer num) {
        String str;
        String str2;
        String imConversationId;
        String imChatType;
        String str3;
        String str4;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("redpacket_for", "usual");
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        String aid = aweme.getAid();
        String str5 = "";
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        String str6 = "0";
        if (!C10W6.LJJ(aweme.getAuthorUid())) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_author", str);
        eventMapBuilderNewBuilder.appendParam("params_for_activity", "ug_activity");
        TCVideoRedPacketStruct tCVideoRedPacketStruct = aweme.videoRedPacketInfo;
        if (tCVideoRedPacketStruct != null) {
            String str7 = tCVideoRedPacketStruct.videoRedPacketId;
            boolean zEndsWith$default = false;
            if (str7 != null && (zEndsWith$default = StringsKt__StringsJVMKt.endsWith$default(str7, "_mg", false, 2, null))) {
                str6 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_mg_redpacket", str6);
            String str8 = tCVideoRedPacketStruct.videoRedPacketId;
            if (str8 == null) {
                str8 = "";
            }
            eventMapBuilderNewBuilder.appendParam("redpacket_id", str8);
            if (zEndsWith$default) {
                str4 = "mg_sf_redpacket";
            } else {
                str4 = "regular_redpacket";
            }
            eventMapBuilderNewBuilder.appendParam("button_type", str4);
            if (zEndsWith$default) {
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                if (C19L1.LJ(aweme)) {
                    AnchorInfo anchorInfo = aweme.getAnchorInfo();
                    if (anchorInfo != null) {
                        try {
                            JSONObject jSONObjectOptJSONObject = new JSONObject(anchorInfo.getExtra()).optJSONObject(MiPushMessage.KEY_EXTRA);
                            if (jSONObjectOptJSONObject == null) {
                                jSONObjectOptJSONObject = new JSONObject();
                            }
                            JSONObject jSONObject = new JSONObject(jSONObjectOptJSONObject.optString("track_data", ""));
                            Iterator<String> itKeys = jSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                eventMapBuilderNewBuilder.appendParam(next, jSONObject.optString(next, ""));
                            }
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin1.rpm", "apmicgap", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                    }
                    eventMapBuilderNewBuilder.appendParam("launch_from", enterFrom);
                    eventMapBuilderNewBuilder.appendParam("location", "in_video_tag");
                }
            }
        }
        if (num != null) {
            num.intValue();
            int iIntValue = num.intValue();
            if (iIntValue != 1) {
                if (iIntValue != 4) {
                    if (iIntValue != 5) {
                        str3 = "not_accepted";
                    } else {
                        str3 = "expired";
                    }
                } else {
                    str3 = "empty";
                }
            } else {
                str3 = "have_accepted";
            }
            eventMapBuilderNewBuilder.appendParam("button_title", str3);
        }
        if (Intrinsics.areEqual(enterFrom, "chat")) {
            if (feedParam == null || (imConversationId = feedParam.getImConversationId()) == null) {
                imConversationId = "";
            }
            eventMapBuilderNewBuilder.appendParam("conversation_id", imConversationId);
            if (feedParam != null && (imChatType = feedParam.getImChatType()) != null) {
                str5 = imChatType;
            }
            eventMapBuilderNewBuilder.appendParam("chat_type", str5);
        }
        if (z) {
            str2 = "button_entrance_show";
        } else {
            str2 = "button_entrance_click";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pineapple.RPMob", "com.ss.android.ugc.aweme.pineapple.RPMob", "mobBtnEvent", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/param/FeedParam;Ljava/lang/Integer;)V", "0");
    }
}
