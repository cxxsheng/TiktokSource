package X;

import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Oqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C636250Oqi {
    public static boolean LIZ() {
        if (C1621630sBy.LJIL() < UtilityKotlinExtentionsKt.LJIIJ(700)) {
            Boolean value = new SSettingKey<Boolean>() { // from class: X.0Oqh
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
