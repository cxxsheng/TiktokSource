package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0au5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957060au5 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        Boolean value = new SettingKey<Boolean>() { // from class: X.0auH
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public static boolean LIZIZ() {
        if (PadConfigUtils.LIZJ()) {
            Boolean value = new SettingKey<Boolean>() { // from class: X.07zz
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (value.booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
