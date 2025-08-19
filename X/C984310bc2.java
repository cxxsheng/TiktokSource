package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bc2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984310bc2 extends AbstractC982660bZN implements InterfaceC982860bZh {
    public boolean h;

    @Override // X.InterfaceC982860bZh
    public final void LJIILIIL(NearbyC2CardData cardData, int i, int i2) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
    }

    @Override // X.InterfaceC982860bZh
    public final void LJIJJ(String str) {
    }

    @Override // X.InterfaceC982860bZh
    public final void LJIJJLI(NearbyC2FeedData<NearbyC2CardData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC982860bZh
    public final void LJIL(boolean z, boolean z2) {
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJIFFI(NearbyC2CardData cardData, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJII(String str, ArrayList<InterfaceC984500bcL> changeCardData) {
        Intrinsics.checkNotNullParameter(changeCardData, "changeCardData");
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJIIZ(List<NearbyC2CardData> oldCardList, NearbyC2FeedData<NearbyC2CardData> data) {
        Intrinsics.checkNotNullParameter(oldCardList, "oldCardList");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJIJ(String str, ArrayList<InterfaceC984500bcL> changeCardData) {
        Intrinsics.checkNotNullParameter(changeCardData, "changeCardData");
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJIJIL() {
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJIL(String str, ArrayList<InterfaceC984500bcL> changeCardData) {
        Intrinsics.checkNotNullParameter(changeCardData, "changeCardData");
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJIZ(NearbyC2FeedData<NearbyC2CardData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJJJ(List<? extends InterfaceC984500bcL> predicates) {
        Intrinsics.checkNotNullParameter(predicates, "predicates");
    }

    @Override // X.InterfaceC982860bZh
    public final C0LRS LJJJJL() {
        return null;
    }

    @Override // X.InterfaceC982860bZh
    public final C0LRS LJJJJZ() {
        return null;
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJJLIIL(NearbyC2FeedData<NearbyC2CardData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJL(InterfaceC779410Ub2 predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJLI(NearbyC2CardData cardData, String str, String str2) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
    }

    @Override // X.InterfaceC982860bZh
    public final void LJJLIIIIJ(NearbyC2CardData cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
    }

    @Override // X.InterfaceC982860bZh
    public final boolean LJJJI() {
        return this.h;
    }

    @Override // X.InterfaceC982860bZh
    public final void LJIIIZ(boolean z) {
        this.h = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C984310bc2(C982670bZO feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.InterfaceC982860bZh
    public final void LJIIJ(List<NearbyC2CardData> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C0LQH.LIZIZ(list);
    }
}
