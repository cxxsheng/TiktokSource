package X;

import android.os.SystemClock;
import com.bytedance.router.OpenResultCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0erK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109110erK implements OpenResultCallback {
    public final String LIZ;
    public final InterfaceC1109120erL LIZIZ;
    public final long LIZJ;

    @Override // com.bytedance.router.OpenResultCallback
    public final void onActionResult(Object obj) {
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onIntercept(String str) {
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onMatched(String str) {
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onMissed(String str) {
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onSuccess() {
        this.LIZIZ.LIZ(this.LIZ, Long.valueOf(SystemClock.uptimeMillis() - this.LIZJ), true);
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onFail(String str, String str2) {
        this.LIZIZ.LIZ(this.LIZ, null, false);
    }

    public C1109110erK(String scheme, InterfaceC1109120erL clickResultListener) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(clickResultListener, "clickResultListener");
        this.LIZ = scheme;
        this.LIZIZ = clickResultListener;
        this.LIZJ = jUptimeMillis;
    }
}
