package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.api.ICollectOpenChildTabStatusHelper;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.10Kd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19269610Kd {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ() {
        if (!AccountProxyService.userService().isLogin()) {
            return true;
        }
        if (C19269510Kc.LJIIIZ() && C1326640kWB.LIZIZ() == 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(int i) {
        if (LIZJ()) {
            return false;
        }
        C19269510Kc c19269510Kc = C19269510Kc.LIZ;
        if (i == CollectionType.FavoriteCollectionType.getClientType()) {
            if (C1326640kWB.LIZIZ() != 0) {
                return false;
            }
        } else {
            CollectionType.Companion.getClass();
            CollectionType collectionTypeLIZ = C19269910Kg.LIZ(i);
            if (collectionTypeLIZ != CollectionType.UnSupport && c19269510Kc.LJI(collectionTypeLIZ.getServerType())) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZLLL(List list) {
        if (!AccountProxyService.userService().isLogin() || list == null) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionType collectionType = (CollectionType) it.next();
            if (C855730Xaq.LIZJ.LIZ(ICollectOpenChildTabStatusHelper.CollectChildTabStatus.UNKNOWN.getStatus(), C19269510Kc.LJIIIIZZ(collectionType.getServerType())) == ICollectOpenChildTabStatusHelper.CollectChildTabStatus.OPEN_TAB.getStatus()) {
                return false;
            }
        }
        return true;
    }

    public static C19290610Sf LIZ(Fragment fragment, boolean z) {
        if (z) {
            return C19287610Rb.LIZJ(fragment);
        }
        return C19288310Ri.LIZ(fragment);
    }
}
