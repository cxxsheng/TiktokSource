package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Qj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20814616Qj implements InterfaceC1508950pGE {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public int LIZLLL;
    public Map<String, ? extends Object> LJ;
    public final String LJFF;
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
            interfaceC1912620zlJLJIIIIZZ.i("RefreshParamsManager", StringBuilderCache.release(sb));
        }
    }

    public final void LIZJ(C776340UQr c776340UQr) {
        int iLIZIZ;
        if (c776340UQr.LIZIZ() < 0) {
            iLIZIZ = 0;
        } else {
            iLIZIZ = c776340UQr.LIZIZ();
        }
        Map<String, ? extends Object> mapLIZJ = c776340UQr.LIZJ();
        this.LIZLLL = iLIZIZ;
        this.LJ = mapLIZJ;
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ParamsControl valueUpdate domain=");
            sb.append(this.LIZ);
            sb.append(", key=");
            sb.append(this.LIZJ);
            sb.append(", priority=");
            sb.append(iLIZIZ);
            interfaceC1912620zlJLJIIIIZZ.d("RefreshParamsManager", StringBuilderCache.release(sb));
        }
    }

    public C20814616Qj(String domain, String componentId) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.LIZ = domain;
        this.LIZIZ = componentId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("params_control_");
        sb.append(componentId);
        this.LIZJ = StringBuilderCache.release(sb);
        this.LJFF = "";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ParamsControl_<init>_mainHandler");
        this.LJI = transmitHandler;
    }

    @Override // X.InterfaceC1508950pGE
    public final void LIZ(String domain, Object obj, String key, Object obj2) {
        final C776340UQr c776340UQr;
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ParamsControl valueUpdate domain=");
            sb.append(domain);
            sb.append(", key=");
            sb.append(key);
            interfaceC1912620zlJLJIIIIZZ.d("RefreshParamsManager", StringBuilderCache.release(sb));
        }
        if (!Intrinsics.areEqual(domain, this.LIZ) || !Intrinsics.areEqual(key, this.LIZJ) || !(obj instanceof String) || (c776340UQr = (C776340UQr) C02A9.LIZ((String) obj, C776340UQr.class)) == null || Intrinsics.areEqual(c776340UQr.LIZLLL(), this.LJFF)) {
            return;
        }
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZJ(c776340UQr);
        } else {
            this.LJI.post(new Runnable() { // from class: X.16Qt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(c776340UQr);
                }
            });
        }
    }
}
