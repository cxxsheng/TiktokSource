package X;

import Y.AOSubscribeS373S0200000_33;
import Y.AOSubscribeS776S0100000_33;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.service.RelationService;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tlx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682380tlx implements InterfaceC1682360tlv {
    @Override // X.InterfaceC1682360tlv
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC1682360tlv
    public final void LJ() {
    }

    @Override // X.InterfaceC1682360tlv
    public final String getBusinessId() {
        return BusinessIdModel.IM_GREET_MIX_CARD.getBusinessId();
    }

    @Override // X.InterfaceC1682360tlv
    public final boolean LIZJ() {
        return RelationService.INSTANCE.familiarFeedInsertRecommendUserCardManager().LIZLLL();
    }

    @Override // X.InterfaceC1682360tlv
    public final boolean LIZLLL(Aweme aweme) {
        return C1682390tly.LIZJ(aweme);
    }

    @Override // X.InterfaceC1682360tlv
    public final Observable<C1682330tls> LIZ(C1682350tlu insertContext, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(insertContext, "insertContext");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        boolean z = false;
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            IMLog.i("FamiliarFeedCardInsertManager", "【打招呼】不满足个性化推荐");
        } else if (!RelationService.INSTANCE.familiarFeedInsertRecommendUserCardManager().LIZLLL()) {
            IMLog.i("FamiliarFeedCardInsertManager", "【打招呼】不满足联合頻控，没坑位了");
        } else {
            FamiliarFeedCardInsertManager familiarFeedCardInsertManager = FamiliarFeedCardInsertManager.LIZ;
            int iLIZ = FamiliarFeedCardInsertManager.LIZ(getBusinessId());
            IMProxy.get().getFeedService().LJIIJ();
            if (!C2247371Cqy.LIZ.LJIILIIL(iLIZ)) {
                IMLog.i("FamiliarFeedCardInsertManager", "【打招呼】不满足IM侧提供的頻控");
            } else {
                z = true;
            }
        }
        if (!z) {
            IMLog.LIZJ("不满足频控");
            Observable<C1682330tls> observableCreate = Observable.create(new AOSubscribeS776S0100000_33(this, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
        Observable<C1682330tls> observableCreate2 = Observable.create(new AOSubscribeS373S0200000_33(feedContext, this, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        return observableCreate2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x003d, code lost:
    
        r5 = r2;
     */
    @Override // X.InterfaceC1682360tlv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJFF(int r11, java.util.List r12, boolean r13) {
        /*
            r10 = this;
            java.lang.String r0 = "awemeList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            X.0tm2 r0 = X.C1682440tm3.LIZ
            int r7 = r0.LJ()
            r4 = 1
            int r7 = r7 - r4
            int r3 = r0.LIZ()
            int r3 = r3 - r4
            int r3 = r3 * r11
            r8 = r12
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            int r2 = r8.size()
            java.util.Iterator r9 = r8.iterator()
            r6 = 0
            r5 = 0
        L20:
            boolean r0 = r9.hasNext()
            r1 = -1
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r9.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            int r0 = r0.getSource()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C1023980ce1.LIZ(r0)
            if (r0 == 0) goto L5a
            if (r5 != r1) goto L3e
        L3d:
            r5 = r2
        L3e:
            if (r5 != 0) goto L5d
            int r4 = X.C1682390tly.LIZIZ(r10, r12, r2, r7, r13)
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager r0 = com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInsertIndex: 全是历史，insertIndex="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZIZ(r0)
            return r4
        L5a:
            int r5 = r5 + 1
            goto L20
        L5d:
            java.util.List r1 = r8.subList(r6, r5)
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L88
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L88
        L6e:
            int r4 = X.C1682390tly.LIZIZ(r10, r12, r2, r3, r13)
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager r0 = com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInsertIndex: 未读全是未关注熟人，insertIndex="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZIZ(r0)
            return r4
        L88:
            java.util.Iterator r1 = r1.iterator()
        L8c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            boolean r0 = X.C1682390tly.LIZJ(r0)
            if (r0 != 0) goto L8c
            if (r5 == r2) goto La1
            r4 = 0
        La1:
            int r4 = X.C1682390tly.LIZIZ(r10, r12, r5, r3, r4)
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager r0 = com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInsertIndex: 策略2&有未读，insertIndex="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = "  indexOfHistory = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " insertIndexOfUnread = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " listSize = "
            r1.append(r0)
            r1.append(r2)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedCardInsertManager.LIZIZ(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1682380tlx.LJFF(int, java.util.List, boolean):int");
    }

    @Override // X.InterfaceC1682360tlv
    public final int LJI(List list, int i, boolean z, int i2) {
        return C1682390tly.LIZIZ(this, list, i, i2, z);
    }
}
