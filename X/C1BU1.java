package X;

import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.1BU1, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BU1 extends AbstractC2209791BTy {
    public final InterfaceC202449143g LIZLLL;

    @Override // X.AbstractC2209791BTy
    public void LJIIIIZZ() {
        InterfaceC202449143g interfaceC202449143g = this.LIZLLL;
        if (interfaceC202449143g != null) {
            interfaceC202449143g.onReleaseAndScrollBack();
        }
    }

    @Override // X.AbstractC2209791BTy
    public void LJII() {
        InterfaceC1057950dWo searchEntranceAbility = SearchEntranceService.INSTANCE.getSearchEntranceAbility();
        if (searchEntranceAbility != null) {
            searchEntranceAbility.LJLJJI();
        }
        InterfaceC202449143g interfaceC202449143g = this.LIZLLL;
        if (interfaceC202449143g != null) {
            interfaceC202449143g.onReleaseAndRefresh();
        }
        EventBusWrapper.post(new C854630XXu(true, 3, 4, 0));
    }

    public C1BU1(InterfaceC202449143g interfaceC202449143g) {
        this.LIZLLL = interfaceC202449143g;
    }

    @Override // X.AbstractC2209791BTy
    public void LIZLLL(float f, float f2) {
        InterfaceC202449143g interfaceC202449143g = this.LIZLLL;
        if (interfaceC202449143g != null) {
            interfaceC202449143g.onOverScroll(f, f2);
        }
    }
}
