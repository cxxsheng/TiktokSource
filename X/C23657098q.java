package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ml.video.channel.middleware.PreloadInnerMiddlewareKt$PreloadInnerFlowMiddleware$1$process$2;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.098q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23657098q implements InterfaceC934050aIy<C1701930uHU, C23655098o> {
    @Override // X.InterfaceC934050aIy
    public final Class<C23655098o> LIZ() {
        return C23655098o.class;
    }

    @Override // X.InterfaceC934050aIy
    public final Object LIZIZ(C0M4N c0m4n, Object obj, InterfaceC23656098p interfaceC23656098p, Continuation continuation) {
        C23655098o c23655098o = (C23655098o) interfaceC23656098p;
        if (c23655098o.LIZ == null) {
            return Unit.INSTANCE;
        }
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new PreloadInnerMiddlewareKt$PreloadInnerFlowMiddleware$1$process$2(c23655098o, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }
}
