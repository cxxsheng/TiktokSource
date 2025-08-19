package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1147504Uc {
    public static int LIZ;

    @JvmStatic
    public static final int LIZ() {
        if (LIZ == 0) {
            C1147404Ub c1147404Ub = new SSettingKey<Integer>() { // from class: X.04Ub
            };
            int iIntValue = 50;
            if (c1147404Ub.getValue().intValue() > 50) {
                Integer value = c1147404Ub.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                iIntValue = value.intValue();
            }
            LIZ = iIntValue;
        }
        return LIZ;
    }
}
