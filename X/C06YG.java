package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06YG, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06YG {
    public static boolean LIZ() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.06YH
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }
}
