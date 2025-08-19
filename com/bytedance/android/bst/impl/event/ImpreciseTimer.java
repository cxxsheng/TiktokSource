package com.bytedance.android.bst.impl.event;

import androidx.core.os.HandlerCompat;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.ext.ExtKt;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public final class ImpreciseTimer {
    public boolean LIZ;
    public final Pipeline LIZIZ;
    public final long LIZJ;
    public final Function0<Unit> LIZLLL;

    public final void LIZ() {
        if (SettingsManager.LIZJ.LJI() == 1) {
            Pipeline pipeline = this.LIZIZ;
            long j = this.LIZJ;
            final ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(this, 23);
            if (pipeline.LJIJ) {
                HandlerCompat.postDelayed(pipeline.LJIIJ, new Runnable() { // from class: X.0lD8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        aLambdaS881S0100000_50.invoke();
                    }
                }, 0, j);
                return;
            }
            return;
        }
        ExtKt.LJFF(this.LIZJ, new ALambdaS881S0100000_50(this, 24));
    }

    public ImpreciseTimer(Pipeline pipeline, long j, Function0<Unit> function0) {
        this.LIZIZ = pipeline;
        this.LIZJ = j;
        this.LIZLLL = function0;
    }
}
