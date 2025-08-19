package X;

import com.bytedance.android.gamecp.host_api.service.aircompress.AirCompressModel;
import com.bytedance.android.gamecp_business_api.aircompress.IAirCompressService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.12b5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19827212b5 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IAirCompressService a;
    public final /* synthetic */ AirCompressModel b;

    public RunnableC19827212b5(IAirCompressService iAirCompressService, AirCompressModel airCompressModel) {
        this.a = iAirCompressService;
        this.b = airCompressModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IAirCompressService iAirCompressService = this.a;
        if (iAirCompressService != null) {
            iAirCompressService.startPatch(this.b);
        }
    }
}
