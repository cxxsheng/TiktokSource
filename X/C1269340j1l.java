package X;

import android.app.Application;
import android.app.NotificationManager;
import android.os.FileObserver;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import leakcanary.internal.AndroidHeapDumper;

/* renamed from: X.0j1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269340j1l {
    public volatile boolean LIZ;
    public int LIZIZ;
    public FileObserver LIZJ;
    public final Function0<Unit> LIZLLL = new ALambdaS858S0100000_27(this, 241);
    public final Function0<Unit> LJ = new ALambdaS858S0100000_27(this, ReportExperiment.MASK_REPORT);
    public volatile long LJFF = -1;
    public final Application LJI;
    public final Handler LJII;
    public final C1269220j1Z LJIIIIZZ;
    public final InterfaceC1269430j1u LJIIIZ;
    public final Function0<C1269310j1i> LJIIJ;

    public final NotificationManager LIZIZ() {
        Object systemService = this.LJI.getSystemService("notification");
        if (systemService != null) {
            return (NotificationManager) systemService;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ab, code lost:
    
        if (r9 < X.C1269200j1X.LIZ.LJ) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0j1r] */
    /* JADX WARN: Type inference failed for: r2v17, types: [X.0j1r] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r17) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1269340j1l.LIZ(java.lang.String):void");
    }

    public final void LIZJ(long j, final String str) {
        if (this.LIZ) {
            InterfaceC1269410j1s interfaceC1269410j1s = C1269180j1V.LIZ;
            if (interfaceC1269410j1s != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Already scheduled retained check, ignoring (");
                sb.append(str);
                sb.append(')');
                interfaceC1269410j1s.d(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        this.LIZ = true;
        this.LJII.postDelayed(new Runnable() { // from class: X.0j1k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException, IOException {
                this.a.LIZ = false;
                this.a.LIZ(str);
            }
        }, j);
    }

    public C1269340j1l(Application application, TransmitHandler transmitHandler, C1269220j1Z c1269220j1Z, AndroidHeapDumper androidHeapDumper, Function0 function0) {
        this.LJI = application;
        this.LJII = transmitHandler;
        this.LJIIIIZZ = c1269220j1Z;
        this.LJIIIZ = androidHeapDumper;
        this.LJIIJ = function0;
    }
}
