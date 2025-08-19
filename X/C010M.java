package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.internal.Intrinsics;

@ABKey("shoot_position_new_emoji_exp")
/* renamed from: X.010M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010M {
    public static String LIZIZ() {
        String stringValue = ABManager.getInstance().getStringValue(true, "shoot_position_new_emoji_exp", 31744, "0");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    public static String LIZ() {
        if (Intrinsics.areEqual(LIZIZ(), ProfileManager.VERSION)) {
            return "[求机位1]";
        }
        if (Intrinsics.areEqual(LIZIZ(), "2")) {
            return "[求机位2]";
        }
        if (Intrinsics.areEqual(LIZIZ(), "3")) {
            return "[求机位3]";
        }
        return "[求机位-黄脸]";
    }
}
