package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.types.switchcamera.SwitchCamHandler$uiHandler$2;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RFT, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RFT implements InterfaceC700170RRs, C0ROB {
    public final InterfaceC687550QrG a;
    public final Lazy b;

    @Override // X.InterfaceC700170RRs
    public final int getPriority() {
        return C700190RRu.LIZ();
    }

    public C0RFT(InterfaceC690560Qw7 cameraApiComponent) {
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        this.a = cameraApiComponent;
        this.b = LazyKt__LazyJVMKt.lazy((SwitchCamHandler$uiHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.sticker.types.switchcamera.SwitchCamHandler$uiHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SwitchCamHandler$uiHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    @Override // X.InterfaceC700170RRs
    public final StickerHandleResponse LJJIJLIJ(C0RFV chain, C0R8K session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.LIZ(session);
    }

    @Override // X.C0ROB
    public final void onMessageReceived(int i, final int i2, int i3, String str) {
        if (i == 71) {
            ((Handler) this.b.getValue()).post(new Runnable() { // from class: X.0QsH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i4 = i2;
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 == 3) {
                                this.a.RD(false, C1496380ovx.LIZ("bpea-camera_tools_record_effect_request_switch"), null, false);
                                return;
                            }
                            return;
                        } else {
                            InterfaceC687550QrG interfaceC687550QrG = this.a;
                            C685620Qo9 c685620Qo9LIZIZ = C685620Qo9.LIZIZ();
                            Intrinsics.checkNotNullExpressionValue(c685620Qo9LIZIZ, "toRear(...)");
                            interfaceC687550QrG.rX(c685620Qo9LIZIZ, C1496380ovx.LIZ("bpea-camera_tools_record_effect_request_switch"), false);
                            return;
                        }
                    }
                    InterfaceC687550QrG interfaceC687550QrG2 = this.a;
                    C685620Qo9 c685620Qo9LIZ = C685620Qo9.LIZ();
                    Intrinsics.checkNotNullExpressionValue(c685620Qo9LIZ, "toFront(...)");
                    interfaceC687550QrG2.rX(c685620Qo9LIZ, C1496380ovx.LIZ("bpea-camera_tools_record_effect_request_switch"), false);
                }
            });
        }
    }
}
