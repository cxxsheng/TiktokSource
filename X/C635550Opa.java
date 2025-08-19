package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Opa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C635550Opa {
    @JvmStatic
    public static boolean LIZ() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OpZ
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }
}
