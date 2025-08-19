package X;

import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.ThrottleSessionSelector;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1861460yQn {
    public static final C898303Wg LIZ = new C898303Wg(CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC898203Wf[]{new InterfaceC898203Wf() { // from class: X.0yNm
        /* JADX WARN: Removed duplicated region for block: B:18:0x0071  */
        @Override // X.InterfaceC898203Wf
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.List<com.ss.android.ugc.aweme.im.service.rips.SessionInteract> LIZ(java.util.List<? extends com.ss.android.ugc.aweme.im.service.rips.SessionInteract> r8) {
            /*
                r7 = this;
                java.lang.String r0 = "sessionList"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "red dot select list size "
                r1.append(r0)
                int r0 = r8.size()
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot.LIZIZ
                java.lang.Object r0 = r0.getValue()
                X.0USh r0 = (X.C776760USh) r0
                int r0 = r0.LIZIZ()
                java.util.List r0 = kotlin.collections.CollectionsKt.take(r8, r0)
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Iterator r6 = r0.iterator()
            L35:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L9e
                java.lang.Object r3 = r6.next()
                r5 = r3
                com.ss.android.ugc.aweme.im.service.rips.SessionInteract r5 = (com.ss.android.ugc.aweme.im.service.rips.SessionInteract) r5
                boolean r0 = r5 instanceof com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
                if (r0 == 0) goto L35
                r1 = r5
                com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract r1 = (com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract) r1
                X.0yKf r0 = r1.LJIIJ()
                com.ss.android.ugc.aweme.im.service.rips.UnreadState r0 = r0.LIZIZ()
                if (r0 == 0) goto L71
                int r0 = r0.LIZLLL()
                if (r0 <= 0) goto L71
                X.0yKf r0 = r1.LJIIJ()
                com.ss.android.ugc.aweme.im.service.rips.UnreadState r0 = r0.LIZIZ()
                if (r0 == 0) goto L6f
                com.ss.android.ugc.aweme.im.service.rips.UnreadState$UnreadStyle r1 = r0.LIZJ()
            L67:
                com.ss.android.ugc.aweme.im.service.rips.UnreadState$UnreadStyle r0 = com.ss.android.ugc.aweme.im.service.rips.UnreadState.UnreadStyle.Number
                if (r1 != r0) goto L71
            L6b:
                r4.add(r3)
                goto L35
            L6f:
                r1 = 0
                goto L67
            L71:
                boolean r0 = r5 instanceof com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SingleSessionInteract
                if (r0 == 0) goto L35
                kotlin.Lazy r2 = com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot.LIZIZ
                java.lang.Object r0 = r2.getValue()
                X.0USh r0 = (X.C776760USh) r0
                int r0 = r0.LIZLLL()
                if (r0 <= 0) goto L35
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager.LIZ
                com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SingleSessionInteract r5 = (com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SingleSessionInteract) r5
                com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data.SingleSessionData r0 = r5.LJIJJ()
                java.lang.String r1 = r0.LJIL
                java.lang.Object r0 = r2.getValue()
                X.0USh r0 = (X.C776760USh) r0
                int r0 = r0.LIZLLL()
                boolean r0 = com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager.LJI(r0, r1)
                if (r0 == 0) goto L35
                goto L6b
            L9e:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1859590yNm.LIZ(java.util.List):java.util.List");
        }
    }, new ThrottleSessionSelector(true)}));
    public static final C898303Wg LIZIZ = new C898303Wg(CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC898203Wf[]{new InterfaceC898203Wf() { // from class: X.0yNm
        @Override // X.InterfaceC898203Wf
        public final List<SessionInteract> LIZ(List<? extends SessionInteract> v) {
            /*
                this = this;
                java.lang.String r0 = "sessionList"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "red dot select list size "
                r1.append(r0)
                int r0 = r8.size()
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot.LIZIZ
                java.lang.Object r0 = r0.getValue()
                X.0USh r0 = (X.C776760USh) r0
                int r0 = r0.LIZIZ()
                java.util.List r0 = kotlin.collections.CollectionsKt.take(r8, r0)
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Iterator r6 = r0.iterator()
            L35:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L9e
                java.lang.Object r3 = r6.next()
                r5 = r3
                com.ss.android.ugc.aweme.im.service.rips.SessionInteract r5 = (com.ss.android.ugc.aweme.im.service.rips.SessionInteract) r5
                boolean r0 = r5 instanceof com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract
                if (r0 == 0) goto L35
                r1 = r5
                com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract r1 = (com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract) r1
                X.0yKf r0 = r1.LJIIJ()
                com.ss.android.ugc.aweme.im.service.rips.UnreadState r0 = r0.LIZIZ()
                if (r0 == 0) goto L71
                int r0 = r0.LIZLLL()
                if (r0 <= 0) goto L71
                X.0yKf r0 = r1.LJIIJ()
                com.ss.android.ugc.aweme.im.service.rips.UnreadState r0 = r0.LIZIZ()
                if (r0 == 0) goto L6f
                com.ss.android.ugc.aweme.im.service.rips.UnreadState$UnreadStyle r1 = r0.LIZJ()
            L67:
                com.ss.android.ugc.aweme.im.service.rips.UnreadState$UnreadStyle r0 = com.ss.android.ugc.aweme.im.service.rips.UnreadState.UnreadStyle.Number
                if (r1 != r0) goto L71
            L6b:
                r4.add(r3)
                goto L35
            L6f:
                r1 = 0
                goto L67
            L71:
                boolean r0 = r5 instanceof com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SingleSessionInteract
                if (r0 == 0) goto L35
                kotlin.Lazy r2 = com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot.LIZIZ
                java.lang.Object r0 = r2.getValue()
                X.0USh r0 = (X.C776760USh) r0
                int r0 = r0.LIZLLL()
                if (r0 <= 0) goto L35
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager.LIZ
                com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SingleSessionInteract r5 = (com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SingleSessionInteract) r5
                com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data.SingleSessionData r0 = r5.LJIJJ()
                java.lang.String r1 = r0.LJIL
                java.lang.Object r0 = r2.getValue()
                X.0USh r0 = (X.C776760USh) r0
                int r0 = r0.LIZLLL()
                boolean r0 = com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager.LJI(r0, r1)
                if (r0 == 0) goto L35
                goto L6b
            L9e:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1859590yNm.LIZ(java.util.List):java.util.List");
        }
    }, new ThrottleSessionSelector(false)}));

    public static void LIZ(Map interacts) {
        Intrinsics.checkNotNullParameter(interacts, "interacts");
        List<SessionInteract> listLIZ = LIZ.LIZ(CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toMutableList(interacts.values()), C1861660yR7.a));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        for (SessionInteract sessionInteract : listLIZ) {
            Intrinsics.checkNotNull(sessionInteract, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract");
            arrayList.add(((IMSessionInteract) sessionInteract).LJIJI());
        }
        C1754270vdu.LIZIZ().LLJILJIL(arrayList);
    }
}
