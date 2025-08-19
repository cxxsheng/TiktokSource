package X;

import Y.AOSubscribeS373S0200000_33;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.RelationService;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tlw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682370tlw implements InterfaceC1682360tlv {
    @Override // X.InterfaceC1682360tlv
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC1682360tlv
    public final void LJ() {
    }

    @Override // X.InterfaceC1682360tlv
    public final String getBusinessId() {
        return BusinessIdModel.RECOMMEND_USER_BIG_CARD_V2.getBusinessId();
    }

    @Override // X.InterfaceC1682360tlv
    public final boolean LIZJ() {
        return RelationService.INSTANCE.familiarFeedInsertRecommendUserCardManager().LJII();
    }

    @Override // X.InterfaceC1682360tlv
    public final boolean LIZLLL(Aweme aweme) {
        return C1682390tly.LIZJ(aweme);
    }

    @Override // X.InterfaceC1682360tlv
    public final Observable<C1682330tls> LIZ(C1682350tlu insertContext, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(insertContext, "insertContext");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Observable<C1682330tls> observableCreate = Observable.create(new AOSubscribeS373S0200000_33(insertContext, this, 1));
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
