package X;

import com.bytedance.android.live.core.setting.SettingKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286110B3e {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZIZ() && new SettingKey<Boolean>() { // from class: X.07zR
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        Boolean value = new SettingKey<Boolean>() { // from class: X.0B3f
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }
}
