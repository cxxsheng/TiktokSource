package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.avframework.opengl.RenderVideoSink;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0CFH, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CFH {
    public static final TransmitHandler LIZ;
    public static RenderVideoSink LIZIZ;
    public static final C0CFG LIZJ;
    public static final boolean LIZLLL;
    public static final long LJ;
    public static volatile boolean LJFF;

    static {
        ReadOnlyProperty readOnlyProperty = C0Q6W.LJJIIJZLJL;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        LIZLLL = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[27])).booleanValue();
        long jLongValue = ((Number) C0Q6W.LJJIIZ.getValue(null, kPropertyArr[28])).longValue();
        LJ = jLongValue;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("TriggerLayer");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "SingleViewTriggerManager_<clinit>_workThreadHandler");
        LIZ = transmitHandler;
        if (jLongValue < 15) {
            LJ = 15L;
        } else if (jLongValue > 30) {
            LJ = 30L;
        }
        LIZJ = C0CFG.a;
    }
}
