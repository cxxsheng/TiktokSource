package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uu3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725840uu3<State extends State> extends C1725830uu2<State> {
    public static final TransmitHandler LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PostThen_<clinit>_mHandler");
        LIZJ = transmitHandler;
    }

    @Override // X.C1725830uu2, X.InterfaceC1713350uZu
    public final void LIZ(final Function2<? super State, ? super State, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LIZJ.post(new Runnable() { // from class: X.0uu5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.0uu2*/.LIZ(block);
            }
        });
    }

    public C1725840uu3(State state, State state2) {
        super(state, state2);
    }
}
