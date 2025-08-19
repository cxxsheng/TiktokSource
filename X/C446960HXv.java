package X;

import com.bytedance.alliance.services.impl.InstrumentationServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Observable;
import java.util.Observer;

/* renamed from: X.0HXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C446960HXv implements Observer {
    public final /* synthetic */ InstrumentationServiceImpl a;

    public C446960HXv(InstrumentationServiceImpl instrumentationServiceImpl) {
        this.a = instrumentationServiceImpl;
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        final boolean z = !((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update is foreground status,isForeGround:");
        sb.append(z);
        C0HTH.LIZ("InstrumentationServiceImpl", StringBuilderCache.release(sb));
        if (z) {
            C0HTH.LIZ("InstrumentationServiceImpl", "cur is from background to foreground,startMonitor");
            this.a.startMonitor();
        }
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HXw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InstrumentationServiceImpl instrumentationServiceImpl = this.b.a;
                instrumentationServiceImpl.mAppAliveInfoModel.LJJ(instrumentationServiceImpl.mMainProcessPid, z);
                ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(this.b.a.mContext).LLLLZLL(this.b.a.mAppAliveInfoModel);
            }
        });
    }
}
