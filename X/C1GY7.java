package X;

import com.bytedance.android.monitor.webview.TTLiveWebViewMonitorDefault;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.1GY7, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1GY7 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RunnableC2338091GXk a;

    @Override // java.lang.Runnable
    public final void run() {
        C1GXR.LIZ(new C1GY6() { // from class: X.1GXl
            @Override // X.C1GY6
            public final String getContainerType() {
                return "web";
            }

            @Override // X.C1GY6
            public final String getEventType() {
                return "containerError";
            }

            @Override // X.C1GY6
            public final JSONObject getJsBase() {
                return null;
            }

            @Override // X.C1GY6
            public final JSONObject getJsInfo() {
                return null;
            }

            @Override // X.C1GY6
            public final C1549030qIs getContainerBase() {
                return this.LIZ.a.c;
            }

            @Override // X.C1GY6
            public final C1GYK getNativeInfo() {
                return new C1GYL();
            }

            @Override // X.C1GY6
            public final String getBiz() {
                return this.LIZ.a.b.LIZLLL;
            }

            @Override // X.C1GY6
            public final InterfaceC2338381GYn getContainerInfo() {
                return this.LIZ.a.b.LIZIZ();
            }

            @Override // X.C1GY6
            public final InterfaceC2338381GYn getNativeBase() {
                C2338051GXg c2338051GXg = new C2338051GXg();
                c2338051GXg.LJFF = this.LIZ.a.b.LIZJ;
                c2338051GXg.LIZJ = "web";
                return c2338051GXg;
            }
        }, new TTLiveWebViewMonitorDefault());
    }

    public C1GY7(RunnableC2338091GXk runnableC2338091GXk) {
        this.a = runnableC2338091GXk;
    }
}
