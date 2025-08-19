package X;

import com.bytedance.android.live.core.setting.SettingKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12hN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19866212hN {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final long LIZ() {
        return C19866512hQ.LIZ.getValue().LIZJ();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        return C19866512hQ.LIZ.getValue().LIZ();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZJ() && C19866512hQ.LIZ.getValue().LIZIZ() == 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        if (LIZJ() && C19866512hQ.LIZ.getValue().LIZIZ() != 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ() {
        Boolean value = new SettingKey<Boolean>() { // from class: X.082f
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }
}
