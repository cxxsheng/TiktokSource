package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareVsLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ury, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724550ury {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JSONObject params, Message message, BaseContent baseContent) {
        String strValueOf;
        Map<String, String> map;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            String queryParameter = "";
            if (baseContent instanceof ShareMiniAppContent) {
                String contentType = ((ShareMiniAppContent) baseContent).getContentType();
                if (contentType == null) {
                    contentType = "";
                }
                params.put("content_type", contentType);
            }
            if (baseContent instanceof EmojiContent) {
                if (baseContent.getType() != 505) {
                    if (baseContent.getType() == 506) {
                        params.put("lite_emoji_id", ((EmojiContent) baseContent).getLightId());
                    } else if (baseContent.getType() == 507) {
                        String strValueOf2 = String.valueOf(((EmojiContent) baseContent).getImageId());
                        if (strValueOf2 == null) {
                            strValueOf2 = "";
                        }
                        params.put("lite_emoji_id", strValueOf2);
                    }
                } else {
                    params.put("lite_emoji_id", "heart_old");
                }
            }
            C1724660us9 c1724660us9LIZ = C1743660vMn.LIZ(message);
            if ((baseContent instanceof ShareVsLiveContent) && (c1724660us9LIZ instanceof C1724620us5) && (map2 = ((C1724620us5) c1724660us9LIZ).LJIJI) != null) {
                params.put(PushMessageHelper.MESSAGE_TYPE, "vs");
                params.put("enter_from", "vs");
                params.put("vs_episode_stage", map2.get("vs_episode_stage"));
                params.put("vs_episode_type", map2.get("vs_episode_type"));
                params.put("vs_episode_sub_type", map2.get("vs_episode_sub_type"));
                params.put("vs_play_status", map2.get("vs_play_status"));
            }
            if ((c1724660us9LIZ instanceof C1724620us5) && (baseContent instanceof EmojiContent) && (map = ((C1724620us5) c1724660us9LIZ).LJIJI) != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    params.put(entry.getKey(), entry.getValue());
                }
            }
            if (message.getConversationType() != IMEnum.ConversationType.SINGLE_CHAT) {
                if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                    params.put("relation_tag", GeckoXAdapter.INVALID_BUCKET_ID);
                }
            } else {
                String conversationId = message.getConversationId();
                long jLJ = C1754620veT.LJ(conversationId);
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = String.valueOf(jLJ);
                c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(conversationId);
                c0ff8.LIZ.LJ = "SendMsgReportFlavorHelper-fillParams";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
                if (iMUserLJJIFFI != null) {
                    if (Intrinsics.areEqual(iMUserLJJIFFI.getUid(), PlatformAbility.LIZIZ.getAccount().getCurUserId())) {
                        strValueOf = "0";
                    } else {
                        strValueOf = String.valueOf(iMUserLJJIFFI.getFollowStatus());
                    }
                    params.put("relation_tag", strValueOf);
                }
            }
            params.put("message_id", String.valueOf(message.getMsgId()));
            if ((baseContent instanceof ShareWebContent) && Intrinsics.areEqual(((ShareWebContent) baseContent).getMsgTrack(), "share_coupon")) {
                params.put(PushMessageHelper.MESSAGE_TYPE, "share_coupon");
                try {
                    queryParameter = Uri.parse(((ShareWebContent) baseContent).getUrl()).getQueryParameter("item_id");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.sen19", "fil1p", "java/lang/Exception", ProfileManager.VERSION);
                }
                params.put("activity_id", queryParameter);
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.ut.sen19", "fil1p", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e2);
        }
    }
}
