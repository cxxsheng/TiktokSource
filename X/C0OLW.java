package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.search.SearchLiveServiceImpl;
import com.ss.android.ugc.aweme.commerce.service.search.ISearchLiveService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.list.protocol.ICardFactoryRegistry;
import java.util.Set;

/* renamed from: X.0OLW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OLW {
    public static void LIZ() {
        ServiceManager.get();
        Set<ICardFactoryRegistry> setCom_ss_android_ugc_aweme_search_common_list_protocol_ICardFactoryRegistry = MonsterSingleTon.com_ss_android_ugc_aweme_search_common_list_protocol_ICardFactoryRegistry(false);
        if (setCom_ss_android_ugc_aweme_search_common_list_protocol_ICardFactoryRegistry != null) {
            for (ICardFactoryRegistry iCardFactoryRegistry : setCom_ss_android_ugc_aweme_search_common_list_protocol_ICardFactoryRegistry) {
                if (iCardFactoryRegistry instanceof ICommonSearchViewHolderFactory) {
                    C0OLX.LIZIZ((ICommonSearchViewHolderFactory) iCardFactoryRegistry);
                }
            }
        }
        try {
            ISearchLiveService iSearchLiveServiceLIZLLL = SearchLiveServiceImpl.LIZLLL();
            if (iSearchLiveServiceLIZLLL != null) {
                iSearchLiveServiceLIZLLL.LIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.man.ecs68", "reg", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("CommonSearchService " + e);
        }
    }
}
