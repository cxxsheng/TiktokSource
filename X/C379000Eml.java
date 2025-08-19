package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.service.IUCBusinessService;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379000Eml {
    public static final /* synthetic */ int LIZ = 0;

    public static IUCBusinessService LIZ(UCTable table) {
        Object next;
        Intrinsics.checkNotNullParameter(table, "table");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_usercenter_service_IUCBusinessService = MonsterSingleTon.com_ss_android_ugc_aweme_usercenter_service_IUCBusinessService(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_usercenter_service_IUCBusinessService, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_usercenter_service_IUCBusinessService.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (C379010Emm.LIZ(((IUCBusinessService) next).LIZIZ()) == table) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (IUCBusinessService) next;
    }
}
