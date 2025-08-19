package X;

import android.app.Activity;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i2G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231210i2G {
    public static final DuxPopover LIZ(Activity activity, String text, boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(text, "text");
        if (activity != null) {
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            builder.setUseDefaultView(true);
            Resources resources = activity.getResources();
            if (z) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.ConstTextInverse);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextReverse);
            }
            builder.LJIJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
            Resources resources2 = activity.getResources();
            if (z) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, R.color.TextReverse);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, R.color.BGReverse);
            }
            builder.setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            builder.setNeedArrow(true);
            builder.setTextSize(ListenAwemeCommonExtKt.LIZLLL(14));
            builder.setBubbleText(text);
            builder.LJJIIJZLJL = true;
            builder.setOutSideTouchable(true);
            return builder.build();
        }
        return null;
    }
}
