package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.rank.impl.search.utils.SearchTraceUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13H3, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13H3 implements C13GY<C13GW<C13H0>> {
    @Override // X.C13GY
    public final void onSuccess(C13GW<C13H0> c13gw) {
        C13GW<C13H0> result = c13gw;
        Intrinsics.checkNotNullParameter(result, "result");
        Lazy lazy = SearchTraceUtils.LIZ;
        C13H0 c13h0 = result.LIZ;
        SearchTraceUtils.LJ(c13h0, c13h0.LJIIIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C13GY
    public final void LIZ(Object obj, Throwable e) {
        C13GW chain = (C13GW) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(chain, "chain");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        Lazy lazy = SearchTraceUtils.LIZ;
        C13H0 c13h0 = (C13H0) chain.LIZ;
        String message = e.getMessage();
        if (message == null) {
            message = String.valueOf(e.getClass());
        }
        SearchTraceUtils.LIZJ(c13h0, message);
        e.getMessage();
    }
}
