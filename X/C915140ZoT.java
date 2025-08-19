package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.ThenKt;

/* renamed from: X.0ZoT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915140ZoT extends SSettingKey<String> {
    public static final C915140ZoT LIZ = new C915140ZoT();

    /* JADX WARN: Illegal instructions before constructor call */
    public C915140ZoT() {
        Object objThen = ThenKt.then(Boolean.valueOf(LiveFlavorUtils.isDouyin), "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_pk_bottom_bg_denoise2.png");
        Boolean bool = Boolean.FALSE;
        super("live_pk_denoise_bottom_bg_url", "降噪后的pk观众端底部背景图", (String) OtherwiseKt.otherwise(objThen, OtherwiseKt.otherwise(ThenKt.then(bool, "https://lf1-webcastcdn-tos.huoshanstatic.com/obj/live-android/ttlive_pk_bottom_bg_denoise2.png"), OtherwiseKt.otherwise(ThenKt.then(bool, "https://lf1-webcastcdn-tos.bdxiguastatic.com/obj/live-android/ttlive_pk_bottom_bg_denoise2.png"), "https://lf1-webcastcdn-tos.toutiaostatic.com/obj/live-android/ttlive_pk_bottom_bg_denoise2.png"))), "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_pk_bottom_bg_denoise2.png", false);
    }
}
