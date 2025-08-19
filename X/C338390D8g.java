package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.innerflow.di.CloseInnerFeedPageEvent;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorInnerFlowService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D8g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338390D8g implements IECAnchorInnerFlowService {
    public static final C338390D8g LIZ = new C338390D8g();
    public static final List<Function2<String, Float, Unit>> LIZIZ = new ArrayList();
    public static final List<Function1<String, Unit>> LIZJ = new ArrayList();
    public static final List<Function1<String, Unit>> LIZLLL = new ArrayList();
    public static final TransmitHandler LJ;
    public static final List<WeakReference<Object>> LJFF;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECAnchorInnerFlowService_<clinit>_mainHandler");
        LJ = transmitHandler;
        LJFF = new ArrayList();
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorInnerFlowService
    public final void tryCloseInnerPage(String str) {
        LJ.post(new Runnable() { // from class: X.0D8h
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventBusWrapper.post(new CloseInnerFeedPageEvent(true));
            }
        });
    }

    public static void LIZ(Function function, List list) {
        if (function != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(function, it.next())) {
                    it.remove();
                }
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorInnerFlowService
    public final void addFractionListener(Function2<? super String, ? super Float, Unit> listener, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) LIZIZ).add(listener);
        if (function1 != null) {
            ((ArrayList) LIZJ).add(function1);
        }
        if (function12 != null) {
            ((ArrayList) LIZLLL).add(function12);
        }
    }

    @Override // com.bytedance.android.shopping.api.anchorv3.IECAnchorInnerFlowService
    public final void removeFractionListener(Function2<? super String, ? super Float, Unit> listener, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZ(listener, LIZIZ);
        LIZ(function1, LIZJ);
        LIZ(function12, LIZLLL);
    }
}
