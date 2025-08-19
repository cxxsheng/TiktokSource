package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.custommade.NewCustomInstallActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19596311ew implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NewCustomInstallActivity a;

    public RunnableC19596311ew(NewCustomInstallActivity newCustomInstallActivity) {
        this.a = newCustomInstallActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NewCustomInstallActivity newCustomInstallActivity = this.a;
        newCustomInstallActivity.getClass();
        C19596511ey c19596511eyLIZ = C19596411ex.LIZ(newCustomInstallActivity.getTaskId(), newCustomInstallActivity);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("topPackage:");
        sb.append(c19596511eyLIZ.LIZ);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        newCustomInstallActivity.h = Intrinsics.areEqual(c19596511eyLIZ.LIZ, newCustomInstallActivity.getPackageName());
    }
}
