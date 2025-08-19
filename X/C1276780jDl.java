package X;

import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import com.ss.android.ugc.aweme.dpf.action.NitaViewTagClassificationAB;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jDl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276780jDl extends AbstractC1268410j0G {
    public final C1276790jDm LIZ;

    public C1276780jDl(C1276790jDm builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
    }

    @Override // X.AbstractC1268410j0G
    public final int LIZ(ScenarioAndActionContext actionContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        C1276790jDm c1276790jDm = this.LIZ;
        if (c1276790jDm.LJ) {
            C1276800jDn.LIZ.clear();
            C1276800jDn.LIZIZ.clear();
            return 0;
        }
        Iterator<String> it = c1276790jDm.LIZ.iterator();
        while (it.hasNext()) {
            String next = it.next();
            ConcurrentHashSet<String> concurrentHashSet = C1276800jDn.LIZ;
            List viewTagCollection = NitaViewTagClassificationAB.LIZ(next);
            Intrinsics.checkNotNullParameter(viewTagCollection, "viewTagCollection");
            C1276800jDn.LIZIZ.addAll(viewTagCollection);
            C1276800jDn.LIZ("addToBlackList");
        }
        Iterator<String> it2 = this.LIZ.LIZIZ.iterator();
        while (it2.hasNext()) {
            String next2 = it2.next();
            ConcurrentHashSet<String> concurrentHashSet2 = C1276800jDn.LIZ;
            List viewTagCollection2 = NitaViewTagClassificationAB.LIZ(next2);
            Intrinsics.checkNotNullParameter(viewTagCollection2, "viewTagCollection");
            C1276800jDn.LIZIZ.removeAll(CollectionsKt___CollectionsKt.toSet(viewTagCollection2));
            C1276800jDn.LIZ("removeFromBlackList");
        }
        Iterator<String> it3 = this.LIZ.LIZJ.iterator();
        while (it3.hasNext()) {
            String next3 = it3.next();
            ConcurrentHashSet<String> concurrentHashSet3 = C1276800jDn.LIZ;
            List viewTagCollection3 = NitaViewTagClassificationAB.LIZ(next3);
            Intrinsics.checkNotNullParameter(viewTagCollection3, "viewTagCollection");
            C1276800jDn.LIZ.addAll(viewTagCollection3);
            C1276800jDn.LIZ("addToWhiteList");
        }
        Iterator<String> it4 = this.LIZ.LIZLLL.iterator();
        while (it4.hasNext()) {
            String next4 = it4.next();
            ConcurrentHashSet<String> concurrentHashSet4 = C1276800jDn.LIZ;
            List viewTagCollection4 = NitaViewTagClassificationAB.LIZ(next4);
            Intrinsics.checkNotNullParameter(viewTagCollection4, "viewTagCollection");
            C1276800jDn.LIZ.removeAll(CollectionsKt___CollectionsKt.toSet(viewTagCollection4));
            C1276800jDn.LIZ("removeFromWhiteList");
        }
        return 0;
    }
}
