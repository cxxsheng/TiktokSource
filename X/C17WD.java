package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.message.model.ILiveplaysHonorInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.17WD, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17WD extends C17WF {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long d;
    public final /* synthetic */ Function1<C17RV, Unit> e;

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("session stop, id ");
        sb.append(this.d);
        ALogger.i("GameHonorEffectWidget", StringBuilderCache.release(sb));
        this.e.invoke(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17WD(long j, ILiveplaysHonorInfo iLiveplaysHonorInfo, C17NF c17nf, Function1 function1) {
        super(j, iLiveplaysHonorInfo, c17nf);
        this.d = j;
        this.e = function1;
    }
}
