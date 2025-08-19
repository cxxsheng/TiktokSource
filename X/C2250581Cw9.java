package X;

import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.OpenExceptionCallback;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.OpenStatusCallback;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;

/* renamed from: X.1Cw9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2250581Cw9 implements OpenResultCallback, OpenStatusCallback, OpenExceptionCallback {
    @Override // com.bytedance.router.OpenResultCallback
    public void onSuccess() {
        CJHelper.LIZJ().i("NfcDefaultRouteOpenCallback", "onSuccess");
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onActionResult(Object obj) {
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActionResult: result=");
        sb.append(obj);
        aLogServiceLIZJ.i("NfcDefaultRouteOpenCallback", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onIntercept(String str) {
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIntercept: url=");
        sb.append(str);
        aLogServiceLIZJ.i("NfcDefaultRouteOpenCallback", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onMatched(String str) {
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMatched: url=");
        sb.append(str);
        aLogServiceLIZJ.i("NfcDefaultRouteOpenCallback", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onMissed(String str) {
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMissed: url=");
        sb.append(str);
        aLogServiceLIZJ.i("NfcDefaultRouteOpenCallback", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.router.OpenStatusCallback
    public final void onStart(String str) {
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart: url=");
        sb.append(str);
        aLogServiceLIZJ.i("NfcDefaultRouteOpenCallback", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.router.OpenResultCallback
    public void onFail(String str, String str2) {
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFail: url=");
        sb.append(str);
        sb.append(", error=");
        sb.append(str2);
        aLogServiceLIZJ.i("NfcDefaultRouteOpenCallback", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.router.OpenExceptionCallback
    public final void onFailWithException(String str, String str2, Exception exc) {
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailWithException: url=");
        sb.append(str);
        sb.append(", error=");
        sb.append(str2);
        sb.append(", e=");
        sb.append(exc);
        aLogServiceLIZJ.i("NfcDefaultRouteOpenCallback", StringBuilderCache.release(sb));
    }
}
