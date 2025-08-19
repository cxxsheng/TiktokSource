package X;

import android.app.Activity;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastLocation;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.03hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C956303hm {
    public static final void LIZ(String str, int i) {
        DuxToastLocation duxToastCenterLocation;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return;
        }
        if (i == 48) {
            duxToastCenterLocation = new DuxToastTopLocation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 88, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 1, 0);
        } else {
            duxToastCenterLocation = new DuxToastCenterLocation(0, 0);
        }
        DuxToastV2.INSTANCE.LJFF(topActivity, new DuxToastContent.DuxToastTextContent(str), null, duxToastCenterLocation, 3000, false, false, false);
    }
}
