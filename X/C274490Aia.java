package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0Aia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274490Aia extends SSettingKey<Integer> {
    public static final C274490Aia LIZ = new C274490Aia();

    public C274490Aia() {
        super("live_ai_load_more_inhibition", "首个直播间loadMore回调抑制端智能配置", 0, 0, "0:不支持端智能接入", "1:支持端智能接入,不使用策略判断", "2:支持端智能接入,使用策略判断");
    }
}
