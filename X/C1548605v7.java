package X;

import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05v7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1548605v7 {
    public static boolean LIZ() {
        if (LiveInfraSettingKeys.LIVE_VERTICAL_FASTGIFT_OFFLINE.getValue().booleanValue() && LiveInfraSettingKeys.LIVE_REGULAR_FASTGIFT_OFFLINE.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Boolean value = LiveInfraSettingKeys.LIVE_REGULAR_FASTGIFT_OFFLINE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public static boolean LIZJ() {
        Boolean value = LiveInfraSettingKeys.LIVE_VERTICAL_FASTGIFT_OFFLINE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }
}
