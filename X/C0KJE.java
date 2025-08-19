package X;

import Y.ACallableS19S1200000_12;
import android.content.Context;
import bolts.Task;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.Reason;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KJE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KJE implements InterfaceC1746250vQy {
    public final /* synthetic */ C0KF8 LIZ;
    public final /* synthetic */ Context LIZIZ;

    @Override // X.InterfaceC1746250vQy
    public final void LIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Task.call(new ACallableS19S1200000_12(this.LIZIZ, path, this.LIZ, 0), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.InterfaceC1746250vQy
    public final void LIZIZ(Reason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        final Context context = this.LIZIZ;
        Task.call(new Callable() { // from class: X.02KN
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ToastUtils toastUtils = ToastUtils.INSTANCE;
                Context context2 = context;
                String string = context2.getString(R.string.__res_0x7f113f8c);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                toastUtils.showToast(context2, string, 0);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reason = ");
        sb.append(reason.name());
        IMLog.i(StringBuilderCache.release(sb));
    }

    public C0KJE(C0KF8 c0kf8, Context context) {
        this.LIZ = c0kf8;
        this.LIZIZ = context;
    }
}
