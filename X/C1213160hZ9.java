package X;

import com.ss.android.ugc.aweme.search.smart.common.mob.SearchSmartPitayaTrace;
import com.ss.android.ugc.aweme.search.smart.common.utils.SearchSmartTools;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hZ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213160hZ9 extends AbstractC1213220hZF<C1213000hYt> {
    public final InterfaceC1213200hZD LIZ;

    public C1213160hZ9(InterfaceC1213200hZD interfaceC1213200hZD) {
        this.LIZ = interfaceC1213200hZD;
    }

    @Override // X.AbstractC1213220hZF
    public final void LIZ(C1213190hZC<C1213000hYt> chain, InterfaceC1213230hZG<C1213190hZC<C1213000hYt>> interfaceC1213230hZG) {
        JSONObject jSONObjectLJI;
        Intrinsics.checkNotNullParameter(chain, "chain");
        SearchSmartPitayaTrace searchSmartPitayaTrace = chain.LIZ.LJIIL;
        searchSmartPitayaTrace.getClass();
        searchSmartPitayaTrace.LJIIJJI = System.currentTimeMillis();
        InterfaceC1213200hZD interfaceC1213200hZD = this.LIZ;
        if (interfaceC1213200hZD != null && (jSONObjectLJI = interfaceC1213200hZD.LJI(chain.LIZ)) != null) {
            C1213000hYt c1213000hYt = chain.LIZ;
            c1213000hYt.LJIIIZ = jSONObjectLJI;
            SearchSmartPitayaTrace searchSmartPitayaTrace2 = c1213000hYt.LJIIL;
            searchSmartPitayaTrace2.getClass();
            searchSmartPitayaTrace2.LJIIL = System.currentTimeMillis();
            searchSmartPitayaTrace2.LIZIZ = "input_translation_success";
            SearchSmartTools.LIZIZ("input_translation_success", true, false);
            chain.LIZ(interfaceC1213230hZG);
            return;
        }
        SearchSmartPitayaTrace searchSmartPitayaTrace3 = chain.LIZ.LJIIL;
        searchSmartPitayaTrace3.getClass();
        searchSmartPitayaTrace3.LJIIL = System.currentTimeMillis();
        searchSmartPitayaTrace3.LIZIZ = "input_translation_failed";
        SearchSmartTools.LIZIZ("input_translation_failed", true, false);
        if (interfaceC1213230hZG == null) {
            return;
        }
        interfaceC1213230hZG.onFailed(SearchSmartPitayaTrace.ErrorCode.INPUT_TRANSLATION_FAILED.getErrorId(), "currentItemList is NullOrEmpty", chain);
    }
}
