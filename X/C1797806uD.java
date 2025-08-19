package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06uD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1797806uD {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ() {
        return C1798006uF.LIZ.getValue().LIZJ();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.06uE
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }
}
