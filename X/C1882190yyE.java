package X;

import android.os.Bundle;
import com.bytedance.ies.powerpreload.retrofit.RetrofitTask;
import com.bytedance.ies.powerpreload.task.DataTask;
import com.bytedance.ies.powerpreload.task.Task;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yyE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882190yyE implements InterfaceC1882200yyF {
    public IRetrofitFactory LIZ;

    @Override // X.InterfaceC1882200yyF
    public final Task<InterfaceC1882230yyI> LIZ(final InterfaceC1882230yyI interfaceC1882230yyI, final C1882240yyJ c1882240yyJ, final Bundle bundle) {
        if (interfaceC1882230yyI instanceof InterfaceC1882210yyG) {
            if (this.LIZ != null) {
                InterfaceC1882210yyG interfaceC1882210yyG = (InterfaceC1882210yyG) interfaceC1882230yyI;
                IRetrofitFactory iRetrofitFactory = this.LIZ;
                if (iRetrofitFactory == null) {
                    Intrinsics.throwNpe();
                }
                return new RetrofitTask(interfaceC1882210yyG, c1882240yyJ, bundle, iRetrofitFactory);
            }
            return new Task<InterfaceC1882230yyI>(interfaceC1882230yyI, c1882240yyJ, bundle) { // from class: X.0yyB
                public CallbackRunnable _d_p;

                @Override // com.bytedance.ies.powerpreload.task.Task
                public final Object LIZIZ() {
                    return null;
                }
            };
        }
        if (interfaceC1882230yyI instanceof InterfaceC1882120yy7) {
            return new DataTask((InterfaceC1882120yy7) interfaceC1882230yyI, c1882240yyJ, bundle);
        }
        return new Task<InterfaceC1882230yyI>(interfaceC1882230yyI, c1882240yyJ, bundle) { // from class: X.0yyB
            public CallbackRunnable _d_p;

            @Override // com.bytedance.ies.powerpreload.task.Task
            public final Object LIZIZ() {
                return null;
            }
        };
    }
}
