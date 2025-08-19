package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.legou.biz.api.search.ILegouSearchBizService;
import com.ss.android.ugc.aweme.legou.biz.api.search.LegouSearchBizServiceDefault;
import kotlin.jvm.JvmStatic;

/* renamed from: X.02sz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C771002sz {
    public static final /* synthetic */ C771002sz LIZ = new C771002sz();

    @JvmStatic
    public static ILegouSearchBizService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILegouSearchBizService.class, false);
        if (serviceFromMap != null) {
            return (ILegouSearchBizService) serviceFromMap;
        }
        return LegouSearchBizServiceDefault.LJ();
    }
}
