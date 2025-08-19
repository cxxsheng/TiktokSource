package X;

import Y.AObjectS130S0300000_26;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.search.smart.common.mob.SearchSmartPitayaTrace;
import com.ss.android.ugc.aweme.search.smart.rerank.CheckStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hZ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213140hZ7 extends AbstractC1213220hZF<C1213000hYt> {
    public final InterfaceC1213200hZD LIZ;

    public C1213140hZ7(InterfaceC1213200hZD interfaceC1213200hZD) {
        this.LIZ = interfaceC1213200hZD;
    }

    @Override // X.AbstractC1213220hZF
    public final void LIZ(C1213190hZC<C1213000hYt> chain, InterfaceC1213230hZG<C1213190hZC<C1213000hYt>> interfaceC1213230hZG) {
        InterfaceC1213200hZD interfaceC1213200hZD;
        Intrinsics.checkNotNullParameter(chain, "chain");
        SearchSmartPitayaTrace searchSmartPitayaTrace = chain.LIZ.LJIIL;
        searchSmartPitayaTrace.getClass();
        searchSmartPitayaTrace.LJIIIZ = System.currentTimeMillis();
        InterfaceC1213200hZD interfaceC1213200hZD2 = this.LIZ;
        CheckStatus checkStatusLJFF = null;
        if (interfaceC1213200hZD2 != null) {
            checkStatusLJFF = interfaceC1213200hZD2.LJFF(chain.LIZ);
        }
        if (checkStatusLJFF == CheckStatus.FORBIDDEN_BY_INTERVAL) {
            chain.LIZ.LJIIL.LIZJ(false);
            if (interfaceC1213230hZG != null) {
                interfaceC1213230hZG.onFailed(SearchSmartPitayaTrace.ErrorCode.FREQUENCY_INVALID.getErrorId(), "forbidden by interval", chain);
                return;
            }
            return;
        }
        if (checkStatusLJFF == CheckStatus.FORBIDDEN_BY_NOT_LOGIN) {
            chain.LIZ.LJIIL.LIZJ(false);
            if (interfaceC1213230hZG == null) {
                return;
            }
            interfaceC1213230hZG.onFailed(SearchSmartPitayaTrace.ErrorCode.NOT_LOGIN_INVALID.getErrorId(), "forbidden by not login", chain);
            return;
        }
        if (checkStatusLJFF == CheckStatus.WAITE_ALLOW) {
            InterfaceC1213200hZD interfaceC1213200hZD3 = this.LIZ;
            if (interfaceC1213200hZD3 != null && interfaceC1213200hZD3.LIZLLL() != null && (interfaceC1213200hZD = this.LIZ) != null && interfaceC1213200hZD.getLifeCycleOwner() != null) {
                C1213020hYv c1213020hYvLIZLLL = this.LIZ.LIZLLL();
                if (c1213020hYvLIZLLL == null) {
                    return;
                }
                LifecycleOwner lifecycleOwner = this.LIZ.getLifeCycleOwner();
                Intrinsics.checkNotNull(lifecycleOwner);
                AObjectS130S0300000_26 aObjectS130S0300000_26 = new AObjectS130S0300000_26(chain, this, interfaceC1213230hZG, 2);
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                c1213020hYvLIZLLL.LIZ = new C1213010hYu(lifecycleOwner, aObjectS130S0300000_26, c1213020hYvLIZLLL);
                return;
            }
            chain.LIZ.LJIIL.LIZJ(false);
            if (interfaceC1213230hZG == null) {
                return;
            }
            interfaceC1213230hZG.onFailed(SearchSmartPitayaTrace.ErrorCode.FREQUENCY_INVALID.getErrorId(), "forbidden by interceptor with no observer", chain);
            return;
        }
        chain.LIZ.LJIIL.LIZJ(true);
        chain.LIZ(interfaceC1213230hZG);
    }
}
