package X;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0WCH, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WCH implements C0WCE {
    public static final /* synthetic */ KProperty[] LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(105));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 233));
    public final C0WCE LIZJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C0WCH.class), "thread", "getThread()Landroid/os/HandlerThread;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C0WCH.class), "handler", "getHandler()Landroid/os/Handler;");
        Reflection.property1(propertyReference1Impl2);
        LIZLLL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.C0WCE
    public final void prepare() {
    }

    @Override // X.C0WCE
    public final void destroy() {
        try {
            Lazy lazy = this.LIZ;
            KProperty[] kPropertyArr = LIZLLL;
            ((HandlerThread) lazy.getValue()).quitSafely();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.xb.BridgeScheduleStrategy$BackgroundThreadStrategy", "des", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public C0WCH(C823190WAw c823190WAw) {
        this.LIZJ = c823190WAw;
    }

    @Override // X.C0WCE
    public final void LIZ(final String str, final Function0<Unit> function0) {
        Object objCreateFailure;
        try {
            Lazy lazy = this.LIZIZ;
            KProperty[] kPropertyArr = LIZLLL;
            Handler handler = (Handler) lazy.getValue();
            if (handler == null) {
                Intrinsics.throwNpe();
            }
            objCreateFailure = Boolean.valueOf(handler.post(new Runnable() { // from class: X.0WAg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" run on background thread");
                    C1160410gC4.LIZJ("BridgeThreadStrategy", StringBuilderCache.release(sb));
                }
            }));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.xb.BridgeScheduleStrategy$BackgroundThreadStrategy", "sch3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("schedule ");
            sb.append(str);
            sb.append(" failed, do fallback, err = ");
            sb.append(thM1869exceptionOrNullimpl);
            C1160410gC4.LIZJ("BridgeThreadStrategy", StringBuilderCache.release(sb));
            this.LIZJ.LIZ(str, function0);
        }
    }
}
