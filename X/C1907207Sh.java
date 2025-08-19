package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.utils.ReplayDanmakuUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1907207Sh {
    public static C1908107Sq LIZ(C07SS message, C07SV danmakuSettingConfig) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(danmakuSettingConfig, "danmakuSettingConfig");
        if (!ReplayDanmakuUtilsKt.LIZLLL(message) && ReplayDanmakuUtilsKt.LIZ(message, danmakuSettingConfig) == -1) {
            return new C1908107Sq(C1621630sBy.LIZIZ(0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF000000"));
        }
        return new C1908107Sq(C1621630sBy.LIZIZ(0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF000000"));
    }
}
