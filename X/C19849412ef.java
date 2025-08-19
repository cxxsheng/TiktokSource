package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ixigua.downloader.DownloadService;
import com.ixigua.downloader.pojo.Task;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19849412ef {
    public final ArrayList<Task> LIZ = new ArrayList<>();
    public volatile boolean LIZIZ;

    public C19849412ef() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "DownloadServiceHandler_<init>_handler");
        new Runnable() { // from class: X.12ee
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.LIZIZ) {
                    C19849412ef c19849412ef = this.a;
                    C19849712ei c19849712eiLIZLLL = C19849712ei.LIZLLL();
                    Intrinsics.checkExpressionValueIsNotNull(c19849712eiLIZLLL, "DownloadManager.inst()");
                    Context context = c19849712eiLIZLLL.LIZ;
                    Intrinsics.checkExpressionValueIsNotNull(context, "DownloadManager.inst().context");
                    c19849412ef.getClass();
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, new Intent(context, (Class<?>) DownloadService.class));
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        };
    }

    public final void LIZ() {
        synchronized (this.LIZ) {
            Iterator<Task> it = this.LIZ.iterator();
            while (it.hasNext()) {
                C19849512eg.LIZ.LJFF(it.next());
            }
            this.LIZ.clear();
        }
    }
}
