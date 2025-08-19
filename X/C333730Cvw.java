package X;

import android.app.Activity;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333730Cvw {
    public static void LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!C337140D3l.LJFF() && BusinessSample.getAB_OPTIMIZE_ANCHOR_V4_FIRST_FRAME()) {
            InflateTransaction inflateTransactionAsyncInflate = ShoppingAsyncInflater.Companion.get(activity).asyncInflate();
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0c58, 6);
            InflateTransaction inflateTransactionAddTarget = inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0cbc);
            inflateTransactionAddTarget.addTarget(R.layout.__res_0x7f0d0cb2, 6);
            inflateTransactionAddTarget.commit();
        }
    }
}
