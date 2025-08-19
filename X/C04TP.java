package X;

import com.bytedance.android.live.core.setting.SettingKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04TP, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04TP {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        C04TO c04to = new SettingKey<Integer>() { // from class: X.04TO
        };
        Integer value = c04to.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.intValue() == 1) {
            return true;
        }
        Integer value2 = c04to.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        if (value2.intValue() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(boolean z, boolean z2) {
        if (LIZIZ() && !z && z2) {
            return true;
        }
        return false;
    }
}
