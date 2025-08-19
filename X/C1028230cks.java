package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.link.LinkTypeTagsPriorityManagerServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ILinkTypeTagsPriorityManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028230cks {
    static {
        new C1028230cks();
    }

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        ILinkTypeTagsPriorityManager iLinkTypeTagsPriorityManagerLIZJ;
        if (!C818910Vxe.LIZ.LJ().getCache().booleanValue() || aweme == null || aweme.getStatus() == null) {
            return false;
        }
        AwemeStatus status = aweme.getStatus();
        Intrinsics.checkNotNull(status);
        if (!status.isWithGoods() || aweme.getSimplePromotions().size() <= 0) {
            return false;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILinkTypeTagsPriorityManager.class, false);
        if (serviceFromMap != null) {
            iLinkTypeTagsPriorityManagerLIZJ = (ILinkTypeTagsPriorityManager) serviceFromMap;
        } else {
            iLinkTypeTagsPriorityManagerLIZJ = LinkTypeTagsPriorityManagerServiceImpl.LIZJ();
        }
        if (iLinkTypeTagsPriorityManagerLIZJ == null || !iLinkTypeTagsPriorityManagerLIZJ.LIZ(aweme)) {
            return false;
        }
        return true;
    }
}
