package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Oqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C636350Oqs {
    @JvmStatic
    public static final boolean LIZ() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Oqr
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }
}
