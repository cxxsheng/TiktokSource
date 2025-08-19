package X;

import android.net.Uri;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts$GetContent;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;

/* renamed from: X.0w5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771670w5y {
    public final AppCompatActivity LIZ;
    public final ActivityResultLauncher<String> LIZIZ;
    public CancellableContinuationImpl LIZJ;

    public C1771670w5y(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        ActivityResultContracts$GetContent activityResultContracts$GetContent = new ActivityResultContracts$GetContent();
        ActivityResultCallback activityResultCallback = new ActivityResultCallback() { // from class: X.0w5x
            public AsyncContext _async_context;

            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                Uri uri = (Uri) obj;
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(uri);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Uri uri) {
                if (uri != null) {
                    C1771680w5z c1771680w5z = new C1771680w5z(uri, this.LIZ.LIZ.getContentResolver().getType(uri));
                    CancellableContinuationImpl cancellableContinuationImpl = this.LIZ.LIZJ;
                    if (cancellableContinuationImpl != null) {
                        C1759350vm6 c1759350vm6 = new C1759350vm6(c1771680w5z);
                        Result.m1866constructorimpl(c1759350vm6);
                        cancellableContinuationImpl.resumeWith(c1759350vm6);
                    }
                } else {
                    CancellableContinuationImpl cancellableContinuationImpl2 = this.LIZ.LIZJ;
                    if (cancellableContinuationImpl2 != null) {
                        C1759340vm5 c1759340vm5 = C1759340vm5.LIZ;
                        Result.m1866constructorimpl(c1759340vm5);
                        cancellableContinuationImpl2.resumeWith(c1759340vm5);
                    }
                }
                this.LIZ.LIZJ = null;
            }
        };
        CallbackContextCarrier.captureAndSet(activityResultCallback);
        ActivityResultLauncher<String> activityResultLauncherRegisterForActivityResult = activity.registerForActivityResult(activityResultContracts$GetContent, activityResultCallback);
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.LIZIZ = activityResultLauncherRegisterForActivityResult;
    }
}
