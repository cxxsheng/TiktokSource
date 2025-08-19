package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKResultCode;
import com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.calendar.model.CalendarErrorCode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.18Ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21310118Ky implements InterfaceC21308618Kj {
    public final /* synthetic */ RunnableC21309718Ku LIZ;

    public C21310118Ky(RunnableC21309718Ku runnableC21309718Ku) {
        this.LIZ = runnableC21309718Ku;
    }

    @Override // X.InterfaceC21308618Kj
    public final void LIZ(final boolean z, final SDKResultCode sDKResultCode, String str) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyCatRemoveCalendarEventXBridge$handle$1$5_callback");
        transmitHandler.post(new Runnable() { // from class: X.18Kx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (sDKResultCode == SDKResultCode.NoPermission) {
                    this.a.LIZ.b.onFailure(CalendarErrorCode.UnauthorizedAccess.getValue(), "no permissions");
                } else {
                    if (z) {
                        InterfaceC21309418Kr interfaceC21309418Kr = this.a.LIZ.b;
                        new C19917712pg();
                        interfaceC21309418Kr.onSuccess();
                        return;
                    }
                    this.a.LIZ.b.onFailure(CalendarErrorCode.Failed.getValue(), "delete failed.");
                }
            }
        });
    }
}
