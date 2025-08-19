package X;

import com.bytedance.android.live.core.setting.SettingKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r1O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576630r1O {
    public static final boolean LIZ;
    public static final long LIZIZ;

    static {
        Boolean value = new SettingKey<Boolean>() { // from class: X.0r1P
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.booleanValue();
        LIZIZ = 500L;
    }
}
