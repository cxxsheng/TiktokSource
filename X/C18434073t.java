package X;

import com.bytedance.android.live.core.setting.LIVE_AUDIENCE_DEVICE_OVERALL_SCORE;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.073t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18434073t implements AnonymousClass0745, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.AnonymousClass0745
    public final float getDeviceScore() {
        Float value = LIVE_AUDIENCE_DEVICE_OVERALL_SCORE.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.floatValue();
    }
}
