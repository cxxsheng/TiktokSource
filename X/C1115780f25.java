package X;

import android.app.Activity;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0f25, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115780f25 {
    public static final void LIZ(final DuxToastV2 duxToastV2, final Activity activity, final String toastString, final int i) {
        Intrinsics.checkNotNullParameter(duxToastV2, "<this>");
        Intrinsics.checkNotNullParameter(toastString, "toastString");
        if (activity != null) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.03hS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    duxToastV2.LJFF(activity, new DuxToastContent.DuxToastTextContent(toastString), new C954403hT(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), new DuxToastCenterLocation(0, 0), i, false, false, false);
                }
            });
        } else {
            BdpLogger.e("FeedDirectPlayInner", "showFeedInnerToast fail, context is null");
        }
    }
}
