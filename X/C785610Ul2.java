package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;

/* renamed from: X.0Ul2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785610Ul2 extends SSettingKey<C785570Uky> {
    public static final C785610Ul2 LIZ = new C785610Ul2();

    public C785610Ul2() {
        super("live_game_aam_delay_config", "去SEI化IM消息对齐画面默认配置", new C785570Uky(ImSdkSlowDbOpCostLimitSettings.DEFAULT, 1000L, 7000L), new C785570Uky(ImSdkSlowDbOpCostLimitSettings.DEFAULT, 1000L, 7000L));
    }
}
