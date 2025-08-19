package X;

import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS27S2000000_20;

/* renamed from: X.0XRy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC853110XRy implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C853040XRr a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public RunnableC853110XRy(C853040XRr c853040XRr, String str, String str2) {
        this.a = c853040XRr;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C853040XRr c853040XRr = this.a;
        String str = this.b;
        String str2 = this.c;
        c853040XRr.l = null;
        HomeSideBarServiceProxy.INSTANCE.businessInHomeSideBar(str, new ALambdaS27S2000000_20(str, str2, 1));
    }
}
