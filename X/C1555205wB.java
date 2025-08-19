package X;

import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05wB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1555205wB {
    public final C1555405wD LIZ;
    public final C1555805wH LIZIZ;

    public C1555205wB() {
        C1555405wD c1555405wD;
        C1555105wA value = LiveInfraSettingKeys.LIVE_INTERACTION_FRAMEWORK_MONITOR_CONFIG.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C1555105wA c1555105wA = value;
        if (c1555105wA.LIZ()) {
            c1555405wD = new C1555405wD();
        } else {
            c1555405wD = null;
        }
        this.LIZ = c1555405wD;
        this.LIZIZ = c1555105wA.LIZIZ() ? new C1555805wH(c1555105wA) : null;
    }
}
