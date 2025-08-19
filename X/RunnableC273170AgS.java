package X;

import android.content.Context;
import com.bytedance.android.livehostapi.platform.IHostPerformanceHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AgS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class RunnableC273170AgS implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;

    public RunnableC273170AgS(Context context, int i) {
        this.a = context;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IHostPerformanceHelper iHostPerformanceHelperLJII;
        Context context = this.a;
        int i = this.b;
        ExecutorService executorService = C273590Ah8.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        C04QB hostService = TTLiveSDKContext.getHostService();
        if (hostService != null && (iHostPerformanceHelperLJII = ((C1486070ofK) hostService).LJII()) != null) {
            iHostPerformanceHelperLJII.doSetExtraGraphicBuffer(context, i);
        }
    }
}
