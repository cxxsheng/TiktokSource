package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422830GbG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity activity, IFlowResultCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Creation creation = CreationDslKt.creation(AFLambdaS362S0000000_9.get$arr$(208));
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS232S0300000_9(activity, callback, creation, 23));
    }
}
