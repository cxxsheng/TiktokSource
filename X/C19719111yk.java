package X;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.installstatus.InstallStatusMonitor;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19719111yk {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final InterfaceC19596711f0 LIZ;
    public final C19719211yl LIZIZ;
    public final int LIZJ;
    public final Context LIZLLL;
    public final String LJ;
    public C19596511ey LJFF;
    public final Lazy LJI;
    public final StringBuilder LJII;
    public final StringBuilder LJIIIIZZ;
    public long LJIIIZ;
    public int LJIIJ;

    public final boolean LIZJ(C19596511ey c19596511ey) {
        String str;
        C19596511ey c19596511ey2 = this.LJFF;
        String str2 = null;
        if (c19596511ey2 != null) {
            str = c19596511ey2.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, c19596511ey.LIZ)) {
            C19596511ey c19596511ey3 = this.LJFF;
            if (c19596511ey3 != null) {
                str2 = c19596511ey3.LIZIZ;
            }
            if (Intrinsics.areEqual(str2, c19596511ey.LIZIZ)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void LIZ(C19596511ey c19596511ey) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c19596511ey.LIZ);
        sb.append('/');
        sb.append(c19596511ey.LIZIZ);
        GameCPLogger.LIZ("InstallStatusChecker", StringBuilderCache.release(sb));
        this.LJIIJ++;
        if (this.LIZIZ.LIZLLL() < this.LJIIJ) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.LJIIIZ == 0) {
            this.LJIIIZ = jElapsedRealtime;
        }
        StringBuilder sb2 = this.LJII;
        sb2.append(c19596511ey.LIZ);
        sb2.append("/");
        sb2.append(c19596511ey.LIZIZ);
        sb2.append("|");
        StringBuilder sb3 = this.LJIIIIZZ;
        sb3.append(jElapsedRealtime - this.LJIIIZ);
        sb3.append("|");
        this.LJIIIZ = jElapsedRealtime;
    }

    public final void LIZIZ(boolean z) {
        C19596511ey c19596511eyLIZ = C19596411ex.LIZ(this.LIZJ, this.LIZLLL);
        C19596511ey c19596511ey = this.LJFF;
        if (c19596511ey == null) {
            this.LJFF = c19596511eyLIZ;
            LIZ(c19596511eyLIZ);
            this.LIZ.LJ(this.LJII, this.LJIIIIZZ, this.LJIIJ);
            return;
        }
        if (z) {
            Intrinsics.checkNotNull(c19596511ey);
            if (Intrinsics.areEqual(c19596511ey.LIZ, this.LJ)) {
                this.LIZ.LIZLLL(this.LJIIJ, this.LJII.toString(), this.LJIIIIZZ.toString());
                return;
            }
        }
        if (!LIZJ(c19596511eyLIZ)) {
            this.LIZ.LJ(this.LJII, this.LJIIIIZZ, this.LJIIJ);
            return;
        }
        this.LJFF = c19596511eyLIZ;
        LIZ(c19596511eyLIZ);
        if (z) {
            C19596511ey c19596511ey2 = this.LJFF;
            Intrinsics.checkNotNull(c19596511ey2);
            if (Intrinsics.areEqual(c19596511ey2.LIZ, this.LJ)) {
                this.LIZ.LIZLLL(this.LJIIJ, this.LJII.toString(), this.LJIIIIZZ.toString());
                return;
            }
        }
        if (((InterfaceC19719611yp) this.LJI.getValue()).LIZ(c19596511eyLIZ, this.LJII, this.LJIIIIZZ, this.LJIIJ)) {
            return;
        }
        this.LIZ.LJ(this.LJII, this.LJIIIIZZ, this.LJIIJ);
    }

    public C19719111yk(InstallStatusMonitor listener, C19719211yl config, int i) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = listener;
        this.LIZIZ = config;
        this.LIZJ = i;
        Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
        this.LIZLLL = appContext;
        this.LJ = appContext.getPackageName();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 50));
        this.LJII = new StringBuilder();
        this.LJIIIIZZ = new StringBuilder();
    }
}
