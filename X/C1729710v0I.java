package X;

import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.username.IMUserNameUseSettings;
import com.ss.android.ugc.aweme.im.sdk.username.ImMonitorUserNameModel;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v0I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729710v0I {
    public static final C1729710v0I LIZ = new C1729710v0I();
    public static final Map<String, Integer> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("app_push.name", 7), TuplesKt.to("app_push.name.friend_online", 3), TuplesKt.to("bottom_card.content_hint.birthday", 3), TuplesKt.to("contact.name", 3), TuplesKt.to("contact.name.apply", 3), TuplesKt.to("contact.name.comment_reply", 3), TuplesKt.to("contact.name.join", 1), TuplesKt.to("input.content", 5), TuplesKt.to("group.alias.default", 5), TuplesKt.to("input.content_hint", 3), TuplesKt.to("member.name", 7), TuplesKt.to("member.name.at", 7), TuplesKt.to("member.name.interact", 7), TuplesKt.to("member.name.red_packet", 7), TuplesKt.to("member.name.silent", 7), TuplesKt.to("message_card.author.live", 1), TuplesKt.to("message_card.content.invite", 3), TuplesKt.to("message_card.content.welcome", 5), TuplesKt.to("message.content.comment_reply", 3), TuplesKt.to("message.content_hint.read", 7), TuplesKt.to("message.name", 7), TuplesKt.to("message.notice", 7), TuplesKt.to("message.notice.recall", 7), TuplesKt.to("message.notice.silent", 7), TuplesKt.to("message.ref_name", 7), TuplesKt.to("message.ref_name.forceoriginal", 1), TuplesKt.to("detail.content_hint", 7), TuplesKt.to("session_box.content.stranger", 1), TuplesKt.to("session_box.content.stranger_v2", 3), TuplesKt.to("session.content", 7), TuplesKt.to("session.content.airborne", 1), TuplesKt.to("session.content.apply", 3), TuplesKt.to("session.content.interact", 7), TuplesKt.to("session.name", 3), TuplesKt.to("session.name.stranger", 1), TuplesKt.to("session.name.stranger_v2", 3), TuplesKt.to("title.content.chat", 3), TuplesKt.to("title.content.record_video", 3), TuplesKt.to("title.content.red_packet", 7), TuplesKt.to("title.content.transfer_money", 7), TuplesKt.to("title.content.share_detail", 7), TuplesKt.to("message_card.name", 3), TuplesKt.to("contact.name.add", 7), TuplesKt.to("contact.name.default", 3), TuplesKt.to("member.name.default", 7), TuplesKt.to("contact.name.interact", 3), TuplesKt.to("session.name.stick_on_top", 7), TuplesKt.to("familiar_feed.name", 3), TuplesKt.to("toast.name", 3), TuplesKt.to("familiar_feed.name.interaction_reply", 3));

    public static int LIZ(String scene) {
        ImMonitorUserNameModel imMonitorUserNameModel;
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        IMUserNameUseSettings.LIZ.getClass();
        if (scene.length() > 0 && (imMonitorUserNameModel = (ImMonitorUserNameModel) IMUserNameUseSettings.LIZIZ.getValue()) != null && (listLIZ = imMonitorUserNameModel.LIZ()) != null && listLIZ.contains(scene)) {
            return 1;
        }
        Integer num = LIZIZ.get(scene);
        if (num != null) {
            return num.intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene ");
        sb.append(scene);
        sb.append(" not found in userNameSceneInfo");
        Logger.throwException(new IllegalArgumentException(StringBuilderCache.release(sb)));
        return 1;
    }
}
