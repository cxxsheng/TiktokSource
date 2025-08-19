package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatRequest;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import io.reactivex.Observable;

/* renamed from: X.0xzC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844350xzC {
    public static final IncentiveChatRequest LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        sb.append(platformAbility.getApplication().LJIIIZ());
        LIZ = (IncentiveChatRequest) platformAbility.getNetwork().LIZ(IncentiveChatRequest.class, StringBuilderCache.release(sb));
    }

    public static Observable LIZ(int i, String str, String str2, String str3) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("enter_from", str3);
        if (str == null) {
            str = "";
        }
        jsonObject.addProperty("conversation_short_id", str);
        if (str2 == null) {
            str2 = "";
        }
        jsonObject.addProperty("conversation_id", str2);
        jsonObject.addProperty("invite_type", Integer.valueOf(i));
        jsonObject.addProperty("inviter_device_platform", "android");
        return LIZ.sendGroupInvite(jsonObject);
    }

    public static Observable LIZIZ(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, PitayaTaskInfo pitayaTaskInfo) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("enter_from", str3);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("enter_from", str3);
        jsonObject2.addProperty("enter_from_first", str4);
        jsonObject2.addProperty("enter_from_second", str5);
        jsonObject.add("point_event", jsonObject2);
        if (pitayaTaskInfo != null) {
            String taskToken = pitayaTaskInfo.getTaskToken();
            if (taskToken == null) {
                taskToken = "";
            }
            jsonObject.addProperty("mango_token", taskToken);
            if (!TextUtils.isEmpty(pitayaTaskInfo.getTaskToken())) {
                String tokenEnterFrom = pitayaTaskInfo.getTokenEnterFrom();
                if (tokenEnterFrom == null) {
                    tokenEnterFrom = "";
                }
                jsonObject.addProperty("token_enter_from", tokenEnterFrom);
            }
            String taskGroupId = pitayaTaskInfo.getTaskGroupId();
            if (taskGroupId == null) {
                taskGroupId = "";
            }
            jsonObject.addProperty("mango_group", taskGroupId);
            String taskId = pitayaTaskInfo.getTaskId();
            if (taskId == null) {
                taskId = "";
            }
            jsonObject.addProperty("mango_task_id", taskId);
        }
        if (str == null) {
            str = "";
        }
        jsonObject.addProperty("inviter_uid", str);
        if (str2 == null) {
            str2 = "";
        }
        jsonObject.addProperty("invitee_uid", str2);
        jsonObject.addProperty("invite_type", Integer.valueOf(i));
        jsonObject.addProperty("inviter_device_platform", str6);
        jsonObject.addProperty("click_time", String.valueOf(C1737530vCu.LIZ()));
        if (str7 != null) {
            jsonObject.addProperty("sec_activity_info", str7);
        }
        return LIZ.sendPrivateInvite(jsonObject);
    }
}
