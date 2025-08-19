package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.abtest.RedPacketExpiredSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.msgfilter.RedPacketInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v2v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731340v2v {
    public static final boolean LIZLLL(Conversation conversation) {
        if (conversation == null || !conversation.isInStrangerBox()) {
            return false;
        }
        IPrivateConfig.LIZ.getClass();
        if (!C1754710vec.LIZ(10000)) {
            return false;
        }
        return true;
    }

    public static final RedPacketInfo LIZIZ(Conversation conversation) {
        String str;
        Map<String, String> localExt = conversation.getLocalExt();
        if (localExt != null) {
            str = localExt.get("a:s_un_read_red_packet_msg");
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                return (RedPacketInfo) GsonUtil.LJ(RedPacketInfo.class, str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.con41", "gunrearedpac2ms", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
        return null;
    }

    public static final boolean LIZJ(Conversation conversation) {
        String str;
        long jLongValue;
        Long createTime;
        if (conversation == null) {
            return false;
        }
        Map<String, String> localExt = conversation.getLocalExt();
        if (localExt != null) {
            str = localExt.get("a:s_un_read_red_packet_msg");
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            RedPacketInfo redPacketInfo = (RedPacketInfo) GsonUtil.LJ(RedPacketInfo.class, str);
            if (redPacketInfo != null && (createTime = redPacketInfo.getCreateTime()) != null) {
                jLongValue = createTime.longValue();
            } else {
                jLongValue = 0;
            }
            if ((System.currentTimeMillis() + C1745330vPU.LIZ().LIZ()) - jLongValue > ((Number) RedPacketExpiredSetting.LIZ.getValue()).intValue() * 60 * 60 * 1000) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.con41", "haunrearedpac2ms", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return false;
        }
    }

    public static final void LIZ(Conversation conversation, String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (conversation == null) {
            return;
        }
        String str = conversation.getLocalExt().get("a:s_history_unread_group_owner_msg_status");
        if (!TextUtils.isEmpty(str) && Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            return;
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(new Pair("a:s_history_unread_group_owner_msg_status", ProfileManager.VERSION));
        if (!TextUtils.isEmpty(key)) {
            mapMutableMapOf.put(key, value);
        }
        ConversationExtKt.LLLI(conversation, mapMutableMapOf);
    }
}
