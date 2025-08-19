package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.incentive_social.goldlike.GoldLikeSendDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bjh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300660Bjh {
    public static Keva LIZ() {
        Keva value = GoldLikeSendDialog.keva$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    public static Boolean LIZIZ() {
        if (GoldLikeSendDialog.shouldShowSendDialog == null) {
            GoldLikeSendDialog.shouldShowSendDialog = Boolean.valueOf(LIZ().getBoolean("should_show_dialog", true));
        }
        return GoldLikeSendDialog.shouldShowSendDialog;
    }
}
