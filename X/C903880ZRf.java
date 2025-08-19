package X;

import android.os.Handler;
import android.view.ViewGroup;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903880ZRf {
    public final Handler LIZ;
    public LivePlayerView LIZIZ;
    public ViewGroup LIZJ;
    public InterfaceC919400ZvL LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;
    public final RunnableC903860ZRd LJI;

    public static long LIZ() {
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L == null) {
            return -1L;
        }
        return ((Number) interfaceC925600a5L.getLiveSettingValue("live_no_stream_auto_fix_delay", -1L)).longValue();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0ZRd] */
    public C903880ZRf(TransmitHandler mMainHandler) {
        Intrinsics.checkNotNullParameter(mMainHandler, "mMainHandler");
        this.LIZ = mMainHandler;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(814));
        this.LJI = new Runnable() { // from class: X.0ZRd
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:78:0x010c  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 291
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC903860ZRd.run():void");
            }
        };
    }
}
