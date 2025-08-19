package X;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nQ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438210nQ8 {
    public static final void LIZ(Activity activity, Intent intent, Function3 onActivityResult) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(onActivityResult, "onActivityResult");
        if (EnableLargeTransaction.LIZ()) {
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("large_transaction_async_task");
            FragmentC1476210oPQ fragmentC1476210oPQ = new FragmentC1476210oPQ();
            fragmentC1476210oPQ.a = intent;
            Bundle bundle = new Bundle();
            bundle.putInt("extra_request_code", 10001);
            fragmentC1476210oPQ.setArguments(bundle);
            fragmentC1476210oPQ.b = onActivityResult;
            if (fragmentFindFragmentByTag != null) {
                activity.getFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(activity.getFragmentManager().beginTransaction(), fragmentC1476210oPQ, "large_transaction_async_task").commitAllowingStateLoss();
            return;
        }
        C1434690nKS.LIZ(activity, intent, 10001, onActivityResult);
    }
}
