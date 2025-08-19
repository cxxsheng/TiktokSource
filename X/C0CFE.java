package X;

import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0CFE, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CFE {
    public static boolean LIZ(int i) {
        AbstractC664820Pvh abstractC664820Pvh;
        C664550PvG c664550PvG;
        BaseMultiLinkWindowManager baseMultiLinkWindowManager;
        WindowListHelper windowListHelper;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        C0CID c0cid = InteractiveSongContext.x;
        c0cid.getClass();
        if (C0CID.LIZIZ() == null) {
            return false;
        }
        C0CAV c0cavLJI = C309840ByV.LJI();
        C0CI6 c0ci6 = null;
        if ((c0cavLJI instanceof BaseMultiLinkWindowManager) && (baseMultiLinkWindowManager = (BaseMultiLinkWindowManager) c0cavLJI) != null && (windowListHelper = baseMultiLinkWindowManager.q) != null && (behaviorSubject = windowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null) {
            abstractC664820Pvh = (AbstractC664820Pvh) CollectionsKt___CollectionsKt.firstOrNull((List) value);
        } else {
            abstractC664820Pvh = null;
        }
        if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null) {
            c0ci6 = c664550PvG.LJIIJ;
        }
        if (!C0CID.LJ(C309360Bxj.LJIIJ().getCurrentRoom(), Integer.valueOf(i)) || !C0CID.LIZLLL(c0cid, c0ci6, i, false, 4)) {
            return false;
        }
        return true;
    }
}
