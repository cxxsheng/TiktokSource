package X;

import com.ss.android.ugc.aweme.search.smart.common.mob.SearchSmartPitayaTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hZ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213150hZ8 extends AbstractC1213220hZF<C1213000hYt> {
    public final InterfaceC1213200hZD LIZ;

    public C1213150hZ8(InterfaceC1213200hZD interfaceC1213200hZD) {
        this.LIZ = interfaceC1213200hZD;
    }

    @Override // X.AbstractC1213220hZF
    public final void LIZ(C1213190hZC<C1213000hYt> chain, InterfaceC1213230hZG<C1213190hZC<C1213000hYt>> interfaceC1213230hZG) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1213000hYt c1213000hYt = chain.LIZ;
        if (c1213000hYt.LJIIIIZZ) {
            if (interfaceC1213230hZG != null) {
                interfaceC1213230hZG.onFailed(SearchSmartPitayaTrace.ErrorCode.REQUEST_CANCEL.getErrorId(), "cancel", chain);
                return;
            }
            return;
        }
        SearchSmartPitayaTrace searchSmartPitayaTrace = c1213000hYt.LJIIL;
        searchSmartPitayaTrace.getClass();
        searchSmartPitayaTrace.LJIILL = System.currentTimeMillis();
        C1213000hYt c1213000hYt2 = chain.LIZ;
        JSONObject jSONObject = c1213000hYt2.LJIIJ;
        if (jSONObject == null) {
            SearchSmartPitayaTrace searchSmartPitayaTrace2 = c1213000hYt2.LJIIL;
            searchSmartPitayaTrace2.getClass();
            searchSmartPitayaTrace2.LJIILLIIL = System.currentTimeMillis();
            searchSmartPitayaTrace2.LIZIZ = "result_failed";
            if (interfaceC1213230hZG != null) {
                interfaceC1213230hZG.onFailed(SearchSmartPitayaTrace.ErrorCode.REQUEST_FAILED.getErrorId(), "smartOutput is null", chain);
                return;
            }
            return;
        }
        InterfaceC1213200hZD interfaceC1213200hZD = this.LIZ;
        if (interfaceC1213200hZD == null) {
            return;
        }
        interfaceC1213200hZD.LJ(jSONObject, c1213000hYt2, new C1213180hZB(chain, interfaceC1213230hZG));
    }
}
