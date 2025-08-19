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
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20814716Qk implements InterfaceC1509010pGK {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public int LIZLLL;
    public Map<String, ? extends Object> LJ;
    public final String LJFF;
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
            ALog.i("RefreshParamsManager", StringBuilderCache.release(sb));
        }
    }

    public final void LIZJ(C776350UQs c776350UQs) {
        int iLIZIZ;
        if (c776350UQs.LIZIZ() < 0) {
            iLIZIZ = 0;
        } else {
            iLIZIZ = c776350UQs.LIZIZ();
        }
        Map<String, ? extends Object> mapLIZJ = c776350UQs.LIZJ();
        this.LIZLLL = iLIZIZ;
        this.LJ = mapLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParamsControl valueUpdate domain=");
        sb.append(this.LIZ);
        sb.append(", key=");
        sb.append(this.LIZJ);
        sb.append(", priority=");
        sb.append(iLIZIZ);
        ALog.d("RefreshParamsManager", StringBuilderCache.release(sb));
    }

    public C20814716Qk(String domain, String componentId) {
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

    @Override // X.InterfaceC1509010pGK
    public final void LIZ(String domain, Object obj, String key, Object obj2) {
        final C776350UQs c776350UQs;
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParamsControl valueUpdate domain=");
        sb.append(domain);
        sb.append(", key=");
        sb.append(key);
        ALog.d("RefreshParamsManager", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(domain, this.LIZ) || !Intrinsics.areEqual(key, this.LIZJ) || !(obj instanceof String) || (c776350UQs = (C776350UQs) C02A9.LIZ((String) obj, C776350UQs.class)) == null || Intrinsics.areEqual(c776350UQs.LIZLLL(), this.LJFF)) {
            return;
        }
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZJ(c776350UQs);
        } else {
            this.LJI.post(new Runnable() { // from class: X.16Qw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(c776350UQs);
                }
            });
        }
    }
}
