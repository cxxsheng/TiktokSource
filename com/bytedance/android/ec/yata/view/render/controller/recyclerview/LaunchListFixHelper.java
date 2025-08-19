package com.bytedance.android.ec.yata.view.render.controller.recyclerview;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayDeque;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

/* loaded from: classes53.dex */
public final class LaunchListFixHelper {
    public RecyclerView LIZ;
    public final ArrayDeque<Function0<Unit>> LIZIZ = new ArrayDeque<>();
    public boolean LIZJ;
    public final YaTaInstance LIZLLL;

    public final void LIZ() {
        YaTaInstance yaTaInstance = this.LIZLLL;
        if (yaTaInstance.LJI) {
            return;
        }
        this.LIZJ = true;
        yaTaInstance.LJIILIIL().post(new Runnable() { // from class: com.bytedance.android.ec.yata.view.render.controller.recyclerview.LaunchListFixHelper$knockTask$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZIZ.isEmpty()) {
                    YaTaLog.INSTANCE.d("LaunchListFixHelper", AFLambdaS303S0000000_7.get$arr$(223));
                    this.a.LIZJ = false;
                    return;
                }
                RecyclerView recyclerView = this.a.LIZ;
                if (recyclerView != null && recyclerView.isComputingLayout()) {
                    YaTaLog.INSTANCE.d("LaunchListFixHelper", AFLambdaS303S0000000_7.get$arr$(224));
                    this.a.LIZ();
                    return;
                }
                YaTaLog.INSTANCE.d("LaunchListFixHelper", AFLambdaS303S0000000_7.get$arr$(225));
                while (!this.a.LIZIZ.isEmpty()) {
                    Function0<Unit> function0Poll = this.a.LIZIZ.poll();
                    if (function0Poll != null) {
                        function0Poll.invoke();
                    }
                }
                this.a.LIZ();
            }
        });
    }

    public LaunchListFixHelper(YaTaInstance yaTaInstance) {
        this.LIZLLL = yaTaInstance;
    }
}
