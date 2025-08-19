package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.DividerCard;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ykq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887410Ykq {
    public final List<InterfaceC887440Ykt> LIZ;

    public C887410Ykq(SearchCommonCard<T> searchCommonCard) {
        ArrayList arrayList = new ArrayList();
        if (searchCommonCard.LJJLIIIJLLLLLLLZ().getEnableTopDivider()) {
            final C0ZHL c0zhlLJJLJ = searchCommonCard.LJJLJ();
            arrayList.add(new DividerCard(c0zhlLJJLJ) { // from class: X.0Yfj
                public final C0ZHL LJ;

                @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.DividerCard, X.InterfaceC887440Ykt
                public final String getViewTag() {
                    return "top_card_divider";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c0zhlLJJLJ);
                    Intrinsics.checkNotNullParameter(c0zhlLJJLJ, "mModuleContext");
                    this.LJ = c0zhlLJJLJ;
                }

                /* JADX WARN: Removed duplicated region for block: B:29:0x006b A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
                @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.DividerCard, X.InterfaceC887440Ykt
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LJII(java.lang.Object r7, int r8, com.ss.ugc.android.cachalot.core.model.FeedStructModel r9) {
                    /*
                        r6 = this;
                        java.lang.String r0 = "data"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        java.lang.String r0 = "feedStructModel"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        boolean r0 = X.C884250Yfk.LIZ()
                        r5 = 0
                        r3 = 0
                        if (r0 == 0) goto L84
                        X.0ZHL r0 = r6.LJ
                        X.0YAt r0 = r0.LIZLLL
                        java.util.List r0 = r0.LIZIZ()
                        java.util.Iterator r2 = r0.iterator()
                    L1e:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto L6f
                        java.lang.Object r1 = r2.next()
                        boolean r0 = r1 instanceof X.InterfaceC887880Ylb
                        if (r0 == 0) goto L1e
                    L2c:
                        boolean r0 = r1 instanceof X.InterfaceC887880Ylb
                        if (r0 != 0) goto L31
                        r1 = r3
                    L31:
                        X.0Ylb r1 = (X.InterfaceC887880Ylb) r1
                        r2 = 1
                        if (r1 == 0) goto L6c
                        X.0Z6o r0 = r1.h()
                        if (r0 == 0) goto L6c
                        java.util.List r0 = r0.getFlatList()
                        if (r0 == 0) goto L6c
                        int r8 = r8 - r2
                        java.lang.Object r4 = kotlin.collections.CollectionsKt.getOrNull(r0, r8)
                        com.ss.ugc.android.cachalot.core.model.FeedStructModel r4 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r4
                        if (r4 == 0) goto L6d
                        com.ss.ugc.android.cachalot.core.model.RenderInfoItem r0 = r4.getRenderInfoItem()
                        if (r0 == 0) goto L6d
                        com.google.gson.JsonObject r1 = r0.LIZ()
                        if (r1 == 0) goto L6d
                        java.lang.String r0 = "type"
                        com.google.gson.JsonPrimitive r0 = r1.getAsJsonPrimitive(r0)
                        if (r0 == 0) goto L6d
                        java.lang.String r1 = r0.getAsString()
                    L63:
                        java.lang.String r0 = "798393"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L71
                        return r2
                    L6c:
                        r4 = r3
                    L6d:
                        r1 = r3
                        goto L63
                    L6f:
                        r1 = r3
                        goto L2c
                    L71:
                        java.lang.String r0 = com.ss.android.ugc.aweme.discover.interest.viewmodel.SearchInterestChannelViewModel.p
                        if (r0 == 0) goto L84
                        if (r4 == 0) goto L84
                        java.lang.Integer r0 = r4.getLayoutType()
                        if (r0 == 0) goto L84
                        int r0 = r0.intValue()
                        if (r0 != r2) goto L84
                        return r5
                    L84:
                        boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1.LIZ()
                        if (r0 == 0) goto L9d
                        boolean r0 = X.C0Y1F.LIZJ(r9)
                    L8e:
                        if (r0 == 0) goto L9c
                        boolean r0 = r7 instanceof com.ss.android.ugc.aweme.search.model.card.ISearchData
                        if (r0 == 0) goto L9c
                        com.ss.android.ugc.aweme.search.model.card.ISearchData r7 = (com.ss.android.ugc.aweme.search.model.card.ISearchData) r7
                        if (r7 == 0) goto L9c
                        boolean r5 = r7.getNeedDoubleColumnUpperDivider()
                    L9c:
                        return r5
                    L9d:
                        X.0ZHL r0 = r6.LJ
                        X.0YAt r0 = r0.LIZLLL
                        java.util.List r0 = r0.LIZIZ()
                        java.util.Iterator r2 = r0.iterator()
                    La9:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto Lcb
                        java.lang.Object r1 = r2.next()
                        boolean r0 = r1 instanceof X.C0Y2B
                        if (r0 == 0) goto La9
                    Lb7:
                        boolean r0 = r1 instanceof X.C0Y2B
                        if (r0 != 0) goto Lbc
                        r1 = r3
                    Lbc:
                        X.0Y2B r1 = (X.C0Y2B) r1
                        if (r1 == 0) goto Lc4
                        java.lang.String r3 = r1.LLIFFJFJJ()
                    Lc4:
                        java.lang.String r0 = "dual"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                        goto L8e
                    Lcb:
                        r1 = r3
                        goto Lb7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C884240Yfj.LJII(java.lang.Object, int, com.ss.ugc.android.cachalot.core.model.FeedStructModel):boolean");
                }

                @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.DividerCard, X.InterfaceC887440Ykt
                public final void LJIIIIZZ(View view, Object data, int i, FeedStructModel feedStructModel) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(feedStructModel, "feedStructModel");
                    super.LJIIIIZZ(view, data, i, feedStructModel);
                    if (!C860140Xhx.LIZ()) {
                        ViewGroup.LayoutParams layoutParams = this.LIZLLL.getValue().getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) C850710XIs.LIZIZ(8);
                    }
                }
            });
        }
        this.LIZ = arrayList;
    }
}
