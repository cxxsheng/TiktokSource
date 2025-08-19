package X;

import com.bytedance.android.live.core.setting.SettingKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r1M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576610r1M {
    public static final boolean LIZ;

    static {
        Boolean value = new SettingKey<Boolean>() { // from class: X.0r1N
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.booleanValue();
    }
}
