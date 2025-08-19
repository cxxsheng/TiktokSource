package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.poi.toolkit.lifedataboard.LifeDataBoardServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Qm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20814916Qm implements InterfaceC1509010pGK {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public String LJFF;
    public final TransmitHandler LJI;

    public final void LIZIZ() {
        ILifeDataBoardService iLifeDataBoardServiceLJIIJ = LifeDataBoardServiceImpl.LJIIJ();
        if (iLifeDataBoardServiceLJIIJ != null) {
            iLifeDataBoardServiceLJIIJ.LIZ(this, this.LIZJ, this.LIZ);
            iLifeDataBoardServiceLJIIJ.LIZIZ(this.LIZJ, this.LIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsubscribeKey domain=");
            sb.append(this.LIZ);
            sb.append(", componentId=");
            sb.append(this.LIZIZ);
            ALog.i("BackInterceptManager", StringBuilderCache.release(sb));
        }
    }

    public final void LIZJ(C20815116Qo c20815116Qo) {
        int iLIZIZ;
        if (c20815116Qo.LIZIZ() < 0) {
            iLIZIZ = 0;
        } else {
            iLIZIZ = c20815116Qo.LIZIZ();
        }
        this.LIZLLL = iLIZIZ;
        this.LJ = c20815116Qo.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterceptControl valueUpdate 2 priority=");
        sb.append(this.LIZLLL);
        sb.append(", should=");
        sb.append(this.LJ);
        ALog.d("BackInterceptManager", StringBuilderCache.release(sb));
    }

    public C20814916Qm(String domain, String componentId) {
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

    @Override // X.InterfaceC1509010pGK
    public final void LIZ(String domain, Object obj, String key, Object obj2) {
        final C20815116Qo c20815116Qo;
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterceptControl valueUpdate 1 domain=");
        sb.append(domain);
        sb.append(", key=");
        sb.append(key);
        sb.append(", controlValue=");
        sb.append(obj);
        ALog.d("BackInterceptManager", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(domain, this.LIZ) || !Intrinsics.areEqual(key, this.LIZJ) || !(obj instanceof String) || (c20815116Qo = (C20815116Qo) C02A9.LIZ((String) obj, C20815116Qo.class)) == null || Intrinsics.areEqual(c20815116Qo.LIZLLL(), this.LJFF)) {
            return;
        }
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZJ(c20815116Qo);
        } else {
            this.LJI.post(new Runnable() { // from class: X.16Qv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(c20815116Qo);
                }
            });
        }
    }
}
