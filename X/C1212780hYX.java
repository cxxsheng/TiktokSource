package X;

import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchGeneralOutFeedClientAiModule;
import java.util.List;

/* renamed from: X.0hYX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212780hYX implements InterfaceC1212950hYo {
    public final /* synthetic */ SearchGeneralOutFeedClientAiModule LIZ;
    public final /* synthetic */ String LIZIZ;

    @Override // X.InterfaceC1212950hYo
    public final C887420Ykr LIZIZ() {
        return this.LIZ.d;
    }

    @Override // X.InterfaceC1212950hYo
    public final MultiColumnViewModel LIZLLL() {
        return this.LIZ.n;
    }

    @Override // X.InterfaceC1212950hYo
    public final List<Object> LJ() {
        return this.LIZ.f9528m;
    }

    @Override // X.InterfaceC1212950hYo
    public final long LJFF() {
        return this.LIZ.k;
    }

    @Override // X.InterfaceC1212950hYo
    public final C0ZHL getModuleContext() {
        return this.LIZ.B0();
    }

    @Override // X.InterfaceC1212950hYo
    public final C898510Z6o LIZ() {
        AbstractC887860YlZ<Object> abstractC887860YlZ = this.LIZ.h;
        if (abstractC887860YlZ != null) {
            return abstractC887860YlZ.h();
        }
        return null;
    }

    @Override // X.InterfaceC1212950hYo
    public final C1212880hYh LIZJ() {
        String strLJFF;
        String str = this.LIZIZ;
        String strJ0 = this.LIZ.J0();
        C0ZHL c0zhlB0 = this.LIZ.B0();
        String strLJIIIIZZ = null;
        if (c0zhlB0 != null) {
            strLJFF = C897930Z4i.LJFF(c0zhlB0);
        } else {
            strLJFF = null;
        }
        C0ZHL c0zhlB02 = this.LIZ.B0();
        if (c0zhlB02 != null) {
            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB02);
        }
        return new C1212880hYh(str, strJ0, strLJFF, strLJIIIIZZ);
    }

    public C1212780hYX(SearchGeneralOutFeedClientAiModule searchGeneralOutFeedClientAiModule, String str) {
        this.LIZ = searchGeneralOutFeedClientAiModule;
        this.LIZIZ = str;
    }
}
