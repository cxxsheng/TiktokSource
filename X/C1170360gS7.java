package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gS7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170360gS7 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZJ() {
        /*
            X.0gS5 r0 = X.C1170340gS5.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.framework.tab.TabFeedModel[] r0 = X.C1170340gS5.LIZIZ
            java.util.List r2 = kotlin.collections.ArraysKt.toList(r0)
            boolean r0 = X.C1170410gSC.LIZIZ
            if (r0 == 0) goto L5d
            java.lang.String r0 = "live_searchtab_degrade"
            boolean r0 = com.ss.android.ugc.aweme.degrade.experiment.AwemeLiveDegradeAB.LIZ(r0)
            if (r0 != 0) goto L5d
        L17:
            com.ss.aweme.paas.CallScope r1 = new com.ss.aweme.paas.CallScope
            r1.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r1.getHasMatched()
            if (r0 != 0) goto L2b
            com.ss.aweme.paas.CallResult r0 = r1.getCallResult()
            r0.value = r2
        L2b:
            com.ss.aweme.paas.CallResult r0 = r1.getCallResult()
            T r0 = r0.value
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r0.iterator()
        L3c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L85
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.framework.tab.TabFeedModel r0 = (com.ss.android.ugc.aweme.framework.tab.TabFeedModel) r0
            java.util.List r1 = X.C385501Va.LIZ()
            java.lang.String r0 = r0.tabType
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.contains(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L3c
            r4.add(r2)
            goto L3c
        L5d:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r2.iterator()
        L66:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.framework.tab.TabFeedModel r0 = (com.ss.android.ugc.aweme.framework.tab.TabFeedModel) r0
            java.lang.Integer r0 = r0.feedType
            if (r0 == 0) goto L7f
            int r1 = r0.intValue()
            r0 = 6
            if (r1 != r0) goto L7f
            goto L66
        L7f:
            r4.add(r2)
            goto L66
        L83:
            r2 = r4
            goto L17
        L85:
            java.util.List r0 = LIZ(r4)
            java.util.List r0 = LIZIZ(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1170360gS7.LIZJ():java.util.List");
    }

    public static List LIZ(List tabFeedModelList) {
        Intrinsics.checkNotNullParameter(tabFeedModelList, "tabFeedModelList");
        if (C211000kr.LIZ && tabFeedModelList.size() >= 8) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) tabFeedModelList);
            C1170340gS5.LIZ.getClass();
            mutableList.add(C1170340gS5.LIZLLL);
            return mutableList;
        }
        return tabFeedModelList;
    }

    public static List LIZIZ(List tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        if (!AppContextManager.INSTANCE.isDouyinOS()) {
            return tabList;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : tabList) {
            Integer num = ((TabFeedModel) obj).feedType;
            if (num == null || num.intValue() != 8) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
