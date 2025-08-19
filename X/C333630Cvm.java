package X;

import android.app.Activity;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333630Cvm {
    public static final C333630Cvm LIZ = new C333630Cvm();

    public static void LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!C337140D3l.LJFF() && BusinessSample.getAB_OPTIMIZE_ANCHOR_V4_FIRST_FRAME()) {
            ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
            companion.get(activity).asyncInflate().addTarget(C323230Cf0.LIZ()).addTarget(R.layout.__res_0x7f0d0ce1).addTarget(R.layout.__res_0x7f0d0cc0).addTarget(R.layout.__res_0x7f0d3403).commit();
            companion.get(activity).asyncInflate().addTarget(R.layout.__res_0x7f0d0d53).addTarget(R.layout.__res_0x7f0d3402).addTarget(R.layout.__res_0x7f0d0cbc).commit();
            C321090CbY.LIZ.getClass();
            if (BusinessSample.getIESEC_HEAD_COMPONENT_OPT()) {
                companion.get(activity).asyncInflate().addTarget(R.layout.__res_0x7f0d0cce).addTarget(R.layout.__res_0x7f0d0cca).addTarget(R.layout.__res_0x7f0d0ccb).commit();
            }
            companion.get(activity).asyncInflate().addTarget(R.layout.__res_0x7f0d33fa).addTarget(R.layout.__res_0x7f0d33fe).addTarget(R.layout.__res_0x7f0d3400).addTarget(R.layout.__res_0x7f0d3406).commit();
            InflateTransaction inflateTransactionAsyncInflate = companion.get(activity).asyncInflate();
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d3403, 24);
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0ce4, 4);
            inflateTransactionAsyncInflate.commit();
            InflateTransaction inflateTransactionAddTarget = companion.get(activity).asyncInflate().addTarget(R.layout.__res_0x7f0d0ce6).addTarget(R.layout.__res_0x7f0d0d50);
            inflateTransactionAddTarget.addTarget(R.layout.__res_0x7f0d0cd1, 6);
            inflateTransactionAddTarget.commit();
        }
    }
}
