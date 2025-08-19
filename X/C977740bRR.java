package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.FeedPartyRefreshParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bRR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977740bRR extends AbstractC978980bTR<Object> {
    public final FeedPartyRefreshParams LIZLLL;

    @Override // X.InterfaceC979120bTf
    public final String getId() {
        return AtomicTaskProvider.feedPartlyRefreshTask.getTaskId();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C977740bRR(C977750bRS builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZLLL = builder.LJIIJJI;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(X.C979040bTX r8) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.FeedPartyRefreshParams r5 = r7.LIZLLL
            if (r5 != 0) goto La
            return
        La:
            androidx.fragment.app.Fragment r0 = r8.LIZIZ
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.bizmodule.c2feed.viewmodel.NearbyC2PartlyRefreshViewModel r4 = X.C976300bP7.LIZ(r0)
            if (r4 == 0) goto L64
            int r3 = r4.e
            java.lang.Integer r6 = r5.getRefreshMode()
            if (r6 == 0) goto L65
            int r0 = r6.intValue()
            if (r0 != 0) goto L49
            java.util.Map<java.lang.Integer, com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.FeedPartyRefreshParams> r0 = r4.f
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
            java.util.HashMap<java.lang.Integer, X.0bRd> r0 = r4.c
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L33:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L59
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.util.Map<java.lang.Integer, com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.FeedPartyRefreshParams> r1 = r4.f
            java.lang.Object r0 = r0.getKey()
            r1.put(r0, r5)
            goto L33
        L49:
            int r1 = r6.intValue()
            r0 = 1
            if (r1 != r0) goto L65
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.util.Map<java.lang.Integer, com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.FeedPartyRefreshParams> r0 = r4.f
            r0.put(r1, r5)
        L59:
            com.bytedance.locallife.aweme.groupon.bizmodule.homepage.PartlyRefreshRequestParams r0 = r4.al1(r5, r3)
            if (r0 == 0) goto L64
            if (r3 < 0) goto L64
            r4.Zk1(r0, r3)
        L64:
            return
        L65:
            java.lang.String r3 = "NearbyC2PartlyRefresh"
            r2 = 4
            if (r6 == 0) goto L91
            int r1 = r6.intValue()
            r0 = 2
            if (r1 != r0) goto L91
            java.lang.Integer r1 = r5.getTabId()
            if (r1 == 0) goto L8b
            int r0 = r1.intValue()
            if (r0 < 0) goto L8b
            int r3 = r1.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.util.Map<java.lang.Integer, com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.FeedPartyRefreshParams> r0 = r4.f
            r0.put(r1, r5)
            goto L59
        L8b:
            java.lang.String r0 = "tabId is error"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r3, r0)
            return
        L91:
            java.lang.String r0 = "refreshMode is error"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C977740bRR.LJIIJ(X.0bTX):void");
    }
}
