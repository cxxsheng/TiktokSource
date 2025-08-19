package X;

import com.bytedance.android.livesdk.config.LiveAnchorResolution;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0PM4, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PM4 extends SSettingKey<LiveAnchorResolution> {
    public static final C0PM4 LIZ = new C0PM4();

    public C0PM4() {
        super("live_anchor_clarity_dic", "主播卡顿引导展示前连续卡顿阈值", new LiveAnchorResolution(true, true, 15, 5, true), new LiveAnchorResolution(true, true, 15, 5, true));
    }
}
