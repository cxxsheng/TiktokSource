package X;

import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class RunnableC2214261Bef implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ String b;

    public RunnableC2214261Bef(long j, String str) {
        this.a = j;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C083X.LIZLLL.getClass();
        if (C083X.LIZJ == null) {
            synchronized (C083X.class) {
                if (C083X.LIZJ == null) {
                    C083X.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
                }
            }
        }
        ExecutorService executorService = C083X.LIZJ;
        if (executorService == null) {
            Intrinsics.throwNpe();
        }
        executorService.submit(new Runnable() { // from class: X.1Bee
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objInvoke;
                try {
                    Function3<Long, Long, String, Object> uploadALog = BtmHostDependManager.INSTANCE.getUploadALog();
                    if (uploadALog != null) {
                        long j = 1000;
                        objInvoke = uploadALog.invoke(Long.valueOf(this.a.a / j), Long.valueOf(System.currentTimeMillis() / j), this.a.b);
                    } else {
                        objInvoke = null;
                    }
                    Result.m1866constructorimpl(objInvoke);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.eco.bc.tr.im.typ.ALogUploader$upload$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }
}
