package X;

import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639790OwQ implements C07VH, InterfaceC1638250scm {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1638250scm
    public final boolean H31() {
        C639820OwT c639820OwT = C639800OwR.LIZ;
        if (c639820OwT.LIZ && c639820OwT.LIZLLL) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1638250scm
    public final boolean Ry0() {
        return PerformanceTestSettings.TEST_DISABLE_VIDEO_GIFT.getValue().booleanValue();
    }

    @Override // X.InterfaceC1638250scm
    public final int gR0() {
        Integer value = PerformanceTestSettings.TEST_PK_MIX_CONFIG.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.intValue();
    }

    @Override // X.InterfaceC1638250scm
    public final boolean wK() {
        Boolean value = PerformanceTestSettings.TEST_DISABLE_NORMAL_GIFT.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }
}
