package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432500Gqr {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity activity, C1281390jLC snapshot, String schema) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.setSnapshot(snapshot);
        asyncServiceAsyncSpi.execute(new ALambdaS135S1100000_9(schema, activity, 10));
    }
}
