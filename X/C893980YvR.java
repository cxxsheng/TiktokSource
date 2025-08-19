package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.search.dynamic.SearchDynamicHost;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893980YvR {
    public static final /* synthetic */ C893980YvR LIZ = new C893980YvR();

    public static ISearchDynamicHost LIZ() {
        ISearchDynamicHost iSearchDynamicHostLJIIJJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchDynamicHost.class, false);
        if (serviceFromMap != null) {
            iSearchDynamicHostLJIIJJI = (ISearchDynamicHost) serviceFromMap;
        } else {
            iSearchDynamicHostLJIIJJI = SearchDynamicHost.LJIIJJI();
        }
        Intrinsics.checkNotNullExpressionValue(iSearchDynamicHostLJIIJJI, "getService(...)");
        return iSearchDynamicHostLJIIJJI;
    }

    public static ISearchDynamicHost LIZIZ() {
        try {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchDynamicHost.class, false);
            if (serviceFromMap != null) {
                return (ISearchDynamicHost) serviceFromMap;
            }
            return SearchDynamicHost.LJIIJJI();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.dy.bu.ise2", "gornu", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
