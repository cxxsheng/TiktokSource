package X;

import android.content.Context;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DiB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350680DiB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (BuyNowPerformanceOpt.LJIIIZ()) {
            InflateTransaction inflateTransactionAsyncInflate = ShoppingAsyncInflater.Companion.get(context).asyncInflate();
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d05f1, 1, "步进器");
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d05f2, 2, "跑马灯");
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d05f0, 1, "倒计时");
            inflateTransactionAsyncInflate.commit();
        }
    }
}
