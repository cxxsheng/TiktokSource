package X;

import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS27S2000000_20;

/* renamed from: X.0XRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC853120XRz implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C853050XRs a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public RunnableC853120XRz(C853050XRs c853050XRs, String str, String str2) {
        this.a = c853050XRs;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C853050XRs c853050XRs = this.a;
        String str = this.b;
        String str2 = this.c;
        c853050XRs.f2440m = null;
        HomeSideBarServiceProxy.INSTANCE.businessInHomeSideBar(str, new ALambdaS27S2000000_20(str, str2, 2));
    }
}
