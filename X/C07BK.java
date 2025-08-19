package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07BK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07BK {
    @JvmStatic
    public static final boolean LIZ() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.07BL
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }
}
