package X;

import com.bytedance.jedi.arch.JediViewModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.detail.operators.DefaultDetailOperatorFactory;
import com.ss.android.ugc.aweme.detail.operators.DefaultDetailOperatorService;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.listen.v2.experiment.LAPlayDataRecreate;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lAE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1351470lAE {
    public static final InterfaceC1351250l9s LIZ(FeedParam param) {
        AbstractC1023460cdB<?, ?> abstractC1023460cdB;
        JediViewModel<?> jediViewModel;
        DefaultDetailOperatorService defaultDetailOperatorServiceLIZIZ;
        InterfaceC1351250l9s interfaceC1351250l9sLIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        HashMap map = new HashMap();
        ServiceManager.get();
        Iterator it = MonsterSingleTon.com_ss_android_ugc_aweme_IDetailPageOperatorService(true).iterator();
        while (it.hasNext()) {
            HashMap<String, InterfaceC553750Lgw> mapLIZ = ((IDetailPageOperatorService) it.next()).LIZ();
            if (mapLIZ != null) {
                map.putAll(mapLIZ);
            }
        }
        Object objPeekFirst = C1351480lAF.LIZ;
        C0G80 c0g80 = null;
        if (objPeekFirst instanceof AbstractC1023460cdB) {
            abstractC1023460cdB = (AbstractC1023460cdB) objPeekFirst;
        } else {
            abstractC1023460cdB = null;
        }
        if (objPeekFirst instanceof JediViewModel) {
            jediViewModel = (JediViewModel) objPeekFirst;
        } else {
            jediViewModel = null;
        }
        if (LAPlayDataRecreate.LIZ()) {
            if (abstractC1023460cdB == null) {
                Object objPeekFirst2 = C20194513tE.LIZ.peekFirst();
                if (objPeekFirst2 instanceof AbstractC1023460cdB) {
                    abstractC1023460cdB = (AbstractC1023460cdB) objPeekFirst2;
                } else {
                    abstractC1023460cdB = null;
                }
            }
            if (jediViewModel == null) {
                Object objPeekFirst3 = C20194513tE.LIZ.peekFirst();
                if (objPeekFirst3 instanceof JediViewModel) {
                    jediViewModel = (JediViewModel) objPeekFirst3;
                } else {
                    jediViewModel = null;
                }
            }
            if (objPeekFirst == null) {
                objPeekFirst = C20194513tE.LIZ.peekFirst();
            }
        }
        InterfaceC553750Lgw interfaceC553750Lgw = (InterfaceC553750Lgw) map.get(param.getFrom());
        if (interfaceC553750Lgw == null || (interfaceC1351250l9sLIZ = interfaceC553750Lgw.LIZ(param, abstractC1023460cdB, jediViewModel)) == null) {
            InterfaceC1351250l9s detailPageOperator = BusinessComponentServiceUtils.getDetailPageOperatorProvider().getDetailPageOperator(param.getFrom(), param, abstractC1023460cdB, jediViewModel, objPeekFirst);
            if (detailPageOperator == null) {
                Object obj = C1351480lAF.LIZ;
                if (obj instanceof C0G80) {
                    c0g80 = (C0G80) obj;
                }
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(DefaultDetailOperatorService.class, false);
                if (serviceFromMap != null) {
                    defaultDetailOperatorServiceLIZIZ = (DefaultDetailOperatorService) serviceFromMap;
                } else {
                    defaultDetailOperatorServiceLIZIZ = DefaultDetailOperatorFactory.LIZIZ();
                }
                return defaultDetailOperatorServiceLIZIZ.LIZ(param, c0g80);
            }
            return detailPageOperator;
        }
        return interfaceC1351250l9sLIZ;
    }
}
