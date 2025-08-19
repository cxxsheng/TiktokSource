package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C635910OqA {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        Boolean value = C635900Oq9.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public static boolean LIZIZ() {
        if (C635900Oq9.LIZ.getValue().booleanValue() && new SSettingKey<Boolean>() { // from class: X.0OqB
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return true;
        }
        return false;
    }
}
