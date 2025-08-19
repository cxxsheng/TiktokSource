package X;

import Y.AOSubscribeS776S0100000_33;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tm1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682420tm1 implements InterfaceC1682360tlv {
    @Override // X.InterfaceC1682360tlv
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC1682360tlv
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1682360tlv
    public final void LJ() {
    }

    @Override // X.InterfaceC1682360tlv
    public final String getBusinessId() {
        return BusinessIdModel.CONTACTS_BIG_CARD.getBusinessId();
    }

    @Override // X.InterfaceC1682360tlv
    public final boolean LIZLLL(Aweme aweme) {
        return C1682390tly.LIZJ(aweme);
    }

    @Override // X.InterfaceC1682360tlv
    public final Observable<C1682330tls> LIZ(C1682350tlu insertContext, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(insertContext, "insertContext");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Observable<C1682330tls> observableCreate = Observable.create(new AOSubscribeS776S0100000_33(this, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // X.InterfaceC1682360tlv
    public final int LJFF(int i, List list, boolean z) {
        return C1682390tly.LIZ(this, list, z, i);
    }

    @Override // X.InterfaceC1682360tlv
    public final int LJI(List list, int i, boolean z, int i2) {
        return C1682390tly.LIZIZ(this, list, i, i2, z);
    }
}
