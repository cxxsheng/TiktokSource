package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qcP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561140qcP<ArgumentType> {
    public final InterfaceC1561150qcQ LIZ;
    public final Function1<List<? extends ArgumentType>, Unit> LIZIZ;
    public final TransmitHandler LIZJ;
    public final ArrayList<ArgumentType> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1561140qcP(InterfaceC1561150qcQ configService, Function1<? super List<? extends ArgumentType>, Unit> onInvoke) {
        Intrinsics.checkNotNullParameter(configService, "configService");
        Intrinsics.checkNotNullParameter(onInvoke, "onInvoke");
        this.LIZ = configService;
        this.LIZIZ = onInvoke;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InvocationMerger_<init>_handler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = new ArrayList<>();
    }
}
