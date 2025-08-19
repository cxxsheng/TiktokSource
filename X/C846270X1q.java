package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeSendBottomDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846270X1q {
    public static Keva LIZ() {
        Keva value = GoldLikeSendBottomDialog.keva$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    public static Boolean LIZIZ() {
        return Boolean.valueOf(LIZ().getBoolean("should_show_dialog", true));
    }
}
