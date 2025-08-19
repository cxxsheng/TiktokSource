package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("incentive_chat")
/* renamed from: X.0xzq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844750xzq {
    public static final String[] LIZ = {"wechat", "qq", "weibo", "copy"};
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"wechat", "scan", "qrcode"});

    @Group
    public static final C1844740xzp LIZJ;

    public static C1844740xzp LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1844740xzp c1844740xzp = LIZJ;
            C1844740xzp c1844740xzp2 = (C1844740xzp) settingsManager.getValueSafely("incentive_chat", C1844740xzp.class, c1844740xzp);
            if (c1844740xzp2 != null) {
                return c1844740xzp2;
            }
            return c1844740xzp;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.api.set1.inc32", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZJ;
        }
    }

    static {
        String[] strArr = LIZ;
        String[] strArr2 = LIZ;
        Boolean bool = Boolean.TRUE;
        C1844770xzs c1844770xzs = new C1844770xzs("分享口令给好友", "好友复制后打开【抖音】", "好友接受邀请，你获得现金奖励");
        C1844760xzr c1844760xzr = new C1844760xzr("分享口令给好友", "好友复制后打开【抖音】", "群聊活动开启，你获得现金奖励");
        Boolean bool2 = Boolean.FALSE;
        Boolean bool3 = Boolean.TRUE;
        Boolean bool4 = Boolean.TRUE;
        String[] strArr3 = LIZ;
        LIZJ = new C1844740xzp(strArr2, null, bool, "邀请你聊天开红包", "邀请你进群聊天开红包", null, null, c1844770xzs, c1844760xzr, "暂无邀请名额", bool2, "复制口令，邀请朋友聊天", "建群并复制口令，邀请朋友聊天", bool3, "当前未登录，需登录后使用功能", bool4, 20, Boolean.TRUE, "建群并复制口令成功，去粘贴给朋友吧", "已复制口令，去粘贴给朋友吧", Boolean.FALSE, null, null, null, null, "邀请成功立得奖励", "聊 7 天最高得 10 元", "https://p3-aweme-im-img.byteimg.com/tos-cn-i-7lppr0tkux/im_incentive_chat_private_invite_panel_bg_img/im_incentive_chat_private_invite_panel_bg_img.png~tplv-7lppr0tkux-image.image");
    }
}
