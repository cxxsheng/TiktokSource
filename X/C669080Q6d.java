package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.ThenKt;

/* renamed from: X.0Q6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C669080Q6d extends SSettingKey<String> {
    public static final C669080Q6d LIZ = new C669080Q6d();

    public C669080Q6d() {
        super("live_notice_tip_bg_url", "直播间公告简介图片", (String) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(LiveFlavorUtils.isDouyin), "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/roomnoticeguidance_1.png"), OtherwiseKt.otherwise(ThenKt.then(Boolean.FALSE, "https://lf3-webcastcdn-tos.huoshanstatic.com/obj/live-android/roomnoticeguidance_1.png"), "")), "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/roomnoticeguidance_1.png", false);
    }
}
