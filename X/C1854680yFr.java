package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings.IncentiveChatSelectGroupPanelSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yFr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854680yFr implements InterfaceC1747650vTE {
    public static final C1854680yFr LIZ = new C1854680yFr();

    public static String LIZJ(int i, Map params) {
        String strLJIILL;
        Intrinsics.checkNotNullParameter(params, "params");
        C1854690yFs c1854690yFs = C1855400yH1.LIZ.LIZLLL;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        return "";
                    }
                    if (c1854690yFs == null || (strLJIILL = c1854690yFs.LIZIZ()) == null) {
                        strLJIILL = "sslocal://polaris/proxy?scene_key=group_invite_panel&ug_activity_id=incentive_chat";
                    }
                } else if (c1854690yFs == null || (strLJIILL = c1854690yFs.LJI()) == null) {
                    strLJIILL = "sslocal://polaris/proxy?scene_key=invite_panel&ug_activity_id=incentive_chat";
                }
            } else if (c1854690yFs == null || (strLJIILL = c1854690yFs.LIZ()) == null) {
                strLJIILL = "sslocal://polaris/proxy?scene_key=education_panel&ug_activity_id=incentive_chat";
            }
        } else if (c1854690yFs == null || (strLJIILL = c1854690yFs.LJIILL()) == null) {
            strLJIILL = "sslocal://polaris/proxy?scene_key=task_panel&ug_activity_id=incentive_chat";
        }
        Uri.Builder builderBuildUpon = Uri.parse(strLJIILL).buildUpon();
        for (Map.Entry entry : params.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.InterfaceC1747650vTE
    public final void LIZIZ(int i, Map<String, String> params) {
        String strLJIILL;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        C1854690yFs uIConfig = c1855070yGU.LJI().getUIConfig();
        switch (i) {
            case 0:
                if (uIConfig == null || (strLJIILL = uIConfig.LJIILL()) == null) {
                    strLJIILL = "sslocal://polaris/proxy?scene_key=task_panel&ug_activity_id=incentive_chat";
                    break;
                }
                break;
            case 1:
                if (uIConfig == null || (strLJIILL = uIConfig.LIZ()) == null) {
                    strLJIILL = "sslocal://polaris/proxy?scene_key=education_panel&ug_activity_id=incentive_chat";
                    break;
                }
                break;
            case 2:
                if (uIConfig == null || (strLJIILL = uIConfig.LJI()) == null) {
                    strLJIILL = "sslocal://polaris/proxy?scene_key=invite_panel&ug_activity_id=incentive_chat";
                    break;
                }
                break;
            case 3:
                if (uIConfig == null || (strLJIILL = uIConfig.LJIIZILJ()) == null) {
                    strLJIILL = "sslocal://polaris/proxy?scene_key=wallet_profit&ug_activity_id=incentive_chat";
                    break;
                }
                break;
            case 4:
                if (uIConfig == null || (strLJIILL = uIConfig.LIZIZ()) == null) {
                    strLJIILL = "sslocal://polaris/proxy?scene_key=group_invite_panel&ug_activity_id=incentive_chat";
                    break;
                }
                break;
            case 5:
                if (uIConfig == null || (strLJIILL = uIConfig.LJII()) == null) {
                    strLJIILL = "sslocal://polaris/proxy?scene_key=leading_invite_panel&ug_activity_id=incentive_chat";
                    break;
                }
                break;
            case 6:
                if (uIConfig == null || (strLJIILL = uIConfig.LJIIIIZZ()) == null) {
                    strLJIILL = "sslocal://polaris/proxy?scene_key=challenge_panel&ug_activity_id=incentive_chat";
                    break;
                }
                break;
            default:
                return;
        }
        Uri.Builder builderBuildUpon = Uri.parse(strLJIILL).buildUpon();
        if (i == 2) {
            boolean zLJIILL = c1855070yGU.LIZJ().LJIILL(null, false);
            String str2 = ProfileManager.VERSION;
            if (!zLJIILL) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            builderBuildUpon.appendQueryParameter("show_group_chat", str);
            if (!IncentiveChatSelectGroupPanelSettings.INSTANCE.getEnableF2FCreateGroup()) {
                str2 = "0";
            }
            builderBuildUpon.appendQueryParameter("has_face_to_face_entry", str2);
        }
        for (Map.Entry entry : ((LinkedHashMap) params).entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        builderBuildUpon.appendQueryParameter("skip_app_hot", "true");
        builderBuildUpon.appendQueryParameter("device_platform", "android");
        builderBuildUpon.appendQueryParameter("click_time", String.valueOf(System.currentTimeMillis()));
        builderBuildUpon.appendQueryParameter("server_time", String.valueOf(TimeUtils.getServerTimeMillis()));
        C1726060uuP.LIZIZ(builderBuildUpon.build().toString(), "jump_to_incentive_chat");
    }

    @Override // X.InterfaceC1747650vTE
    public final String LIZ(String conversationId, long j, ChatRelation chatRelation, PitayaTaskInfo pitayaTaskInfo, Map<String, String> map) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1854690yFs c1854690yFs = C1855400yH1.LIZ.LIZLLL;
        if (c1854690yFs == null || (strLIZIZ = c1854690yFs.LIZIZ()) == null) {
            strLIZIZ = "sslocal://polaris/proxy?scene_key=group_invite_panel&ug_activity_id=incentive_chat";
        }
        Uri.Builder builderBuildUpon = Uri.parse(strLIZIZ).buildUpon();
        builderBuildUpon.appendQueryParameter("conversation_id", conversationId);
        String strValueOf = String.valueOf(j);
        if (strValueOf == null) {
            strValueOf = "";
        }
        builderBuildUpon.appendQueryParameter("conversation_short_id", strValueOf);
        builderBuildUpon.appendQueryParameter("device_platform", "android");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        if (chatRelation != null) {
            builderBuildUpon.appendQueryParameter("relation_id", chatRelation.getRelationId());
        }
        if (pitayaTaskInfo != null) {
            builderBuildUpon.appendQueryParameter("taskId", pitayaTaskInfo.getTaskId());
            builderBuildUpon.appendQueryParameter("taskToken", pitayaTaskInfo.getTaskToken());
            builderBuildUpon.appendQueryParameter("taskGroup", pitayaTaskInfo.getTaskGroupId());
            builderBuildUpon.appendQueryParameter("taskScene", pitayaTaskInfo.getScene());
            builderBuildUpon.appendQueryParameter("tokenEnterFrom", pitayaTaskInfo.getTokenEnterFrom());
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
