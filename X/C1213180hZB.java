package X;

import com.ss.android.ugc.aweme.search.smart.common.mob.SearchSmartPitayaTrace;
import com.ss.android.ugc.aweme.search.smart.common.utils.SearchSmartTools;

/* renamed from: X.0hZB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213180hZB implements C0Z7R {
    public final /* synthetic */ C1213190hZC<C1213000hYt> LIZ;
    public final /* synthetic */ InterfaceC1213230hZG<C1213190hZC<C1213000hYt>> LIZIZ;

    @Override // X.C0Z7R
    public final void onSuccess() {
        SearchSmartTools.LIZIZ("result success", true, false);
        SearchSmartPitayaTrace searchSmartPitayaTrace = this.LIZ.LIZ.LJIIL;
        searchSmartPitayaTrace.getClass();
        searchSmartPitayaTrace.LJIILLIIL = System.currentTimeMillis();
        searchSmartPitayaTrace.LIZIZ = "result_success";
        InterfaceC1213230hZG<C1213190hZC<C1213000hYt>> interfaceC1213230hZG = this.LIZIZ;
        if (interfaceC1213230hZG != null) {
            interfaceC1213230hZG.LIZ(this.LIZ);
        }
    }

    public C1213180hZB(C1213190hZC<C1213000hYt> c1213190hZC, InterfaceC1213230hZG<C1213190hZC<C1213000hYt>> interfaceC1213230hZG) {
        this.LIZ = c1213190hZC;
        this.LIZIZ = interfaceC1213230hZG;
    }

    @Override // X.C0Z7R
    public final void onFailed(int i, String str) {
        SearchSmartTools.LIZIZ("result failed", true, false);
        SearchSmartPitayaTrace searchSmartPitayaTrace = this.LIZ.LIZ.LJIIL;
        searchSmartPitayaTrace.getClass();
        searchSmartPitayaTrace.LJIILLIIL = System.currentTimeMillis();
        InterfaceC1213230hZG<C1213190hZC<C1213000hYt>> interfaceC1213230hZG = this.LIZIZ;
        if (interfaceC1213230hZG != null) {
            interfaceC1213230hZG.onFailed(i, str, this.LIZ);
        }
    }
}
