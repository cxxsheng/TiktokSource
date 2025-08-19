package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.legoImp.task.block.strategy.StrategyNitaAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F9C, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F9C extends AbstractC1262030ipy {
    public long LIZIZ = -1;
    public boolean LIZJ;

    @Override // X.AbstractC1262030ipy
    public final void LIZ(C1263970it6 profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Lazy lazy = StrategyNitaAB.LIZIZ;
        long jLIZ = ((C1F9D) lazy.getValue()).LIZ();
        long jLIZJ = ((C1F9D) lazy.getValue()).LIZJ();
        if ((this.LIZIZ <= 0 || SystemClock.elapsedRealtime() - this.LIZIZ >= jLIZJ * 1000) && !this.LIZJ) {
            Nita.INSTANCE.getClass();
            Nita.LJFF = true;
            profile.LIZ(2);
            LegoExecutor.INSTANCE.getLegoHandler().postDelayed(new Runnable() { // from class: X.1F6m
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Nita.INSTANCE.getClass();
                    Nita.LJFF = false;
                    this.a.LIZJ = false;
                }
            }, jLIZ);
            this.LIZJ = true;
            this.LIZIZ = SystemClock.elapsedRealtime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NitaStrategy-start: ");
            sb.append(this.LIZIZ);
            StringBuilderCache.release(sb);
        }
    }
}
