package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20814816Ql implements InterfaceC1508950pGE {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public String LJFF;
    public final TransmitHandler LJI;

    public final void LIZIZ() {
        C1508910pGA.LJIIIIZZ(this, this.LIZJ, this.LIZ);
        C1508910pGA.LIZIZ(this.LIZJ, this.LIZ);
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsubscribeKey domain=");
            sb.append(this.LIZ);
            sb.append(", componentId=");
            sb.append(this.LIZIZ);
            interfaceC1912620zlJLJIIIIZZ.i("BackInterceptManager", StringBuilderCache.release(sb));
        }
    }

    public final void LIZJ(C20815016Qn c20815016Qn) {
        int iLIZIZ;
        if (c20815016Qn.LIZIZ() < 0) {
            iLIZIZ = 0;
        } else {
            iLIZIZ = c20815016Qn.LIZIZ();
        }
        this.LIZLLL = iLIZIZ;
        this.LJ = c20815016Qn.LIZJ();
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InterceptControl valueUpdate 2 priority=");
            sb.append(this.LIZLLL);
            sb.append(", should=");
            sb.append(this.LJ);
            interfaceC1912620zlJLJIIIIZZ.d("BackInterceptManager", StringBuilderCache.release(sb));
        }
    }

    public C20814816Ql(String domain, String componentId) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.LIZ = domain;
        this.LIZIZ = componentId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("intercept_control_");
        sb.append(componentId);
        this.LIZJ = StringBuilderCache.release(sb);
        this.LJFF = "";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InterceptControl_<init>_mainHandler");
        this.LJI = transmitHandler;
    }

    @Override // X.InterfaceC1508950pGE
    public final void LIZ(String domain, Object obj, String key, Object obj2) {
        final C20815016Qn c20815016Qn;
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InterceptControl valueUpdate 1 domain=");
            sb.append(domain);
            sb.append(", key=");
            sb.append(key);
            sb.append(", controlValue=");
            sb.append(obj);
            interfaceC1912620zlJLJIIIIZZ.d("BackInterceptManager", StringBuilderCache.release(sb));
        }
        if (!Intrinsics.areEqual(domain, this.LIZ) || !Intrinsics.areEqual(key, this.LIZJ) || !(obj instanceof String) || (c20815016Qn = (C20815016Qn) C02A9.LIZ((String) obj, C20815016Qn.class)) == null || Intrinsics.areEqual(c20815016Qn.LIZLLL(), this.LJFF)) {
            return;
        }
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZJ(c20815016Qn);
        } else {
            this.LJI.post(new Runnable() { // from class: X.16Qu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(c20815016Qn);
                }
            });
        }
    }
}
