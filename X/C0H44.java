package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.util.concurrent.Future;

/* renamed from: X.0H44, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H44 extends C0H46 {
    public InetAddress LJFF;
    public boolean LJI;
    public Future LJII;

    @Override // X.C0H46
    public final void LIZIZ() {
        this.LIZIZ = true;
        Future future = this.LJII;
        if (future != null) {
            future.cancel(true);
            this.LJII = null;
        }
    }

    @Override // X.C0H46
    public final void LIZ() {
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        Future future = this.LJII;
        if (future != null) {
            future.cancel(true);
            this.LJII = null;
        }
    }

    @Override // X.C0H46
    public final void LIZLLL() {
        try {
            this.LJII = C1C7B.LIZ(new Runnable() { // from class: X.0H42
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 315
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0H42.run():void");
                }
            }, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ne.loc51", "st", "java/lang/Exception", ProfileManager.VERSION);
            LIZJ(new Error("kTTVideoErrorDomainLocalDNS", -9968, e.getMessage()));
        }
        postDelayed(new Runnable(this) { // from class: X.0H43
            public CallbackRunnable _d_p;
            public final WeakReference<C0H44> a;

            @Override // java.lang.Runnable
            public final void run() {
                C0H44 c0h44 = this.a.get();
                if (c0h44 == null) {
                    return;
                }
                synchronized (C0H44.class) {
                    if (!c0h44.LJI) {
                        c0h44.LJI = true;
                        c0h44.LIZJ(new Error("kTTVideoErrorDomainLocalDNS", -10000));
                    }
                }
            }

            {
                this.a = new WeakReference<>(this);
            }
        }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public C0H44(String str) {
        super(str);
        TTVideoEngineLog.i("LocalDNS", "DNS use LocalDNS");
    }
}
