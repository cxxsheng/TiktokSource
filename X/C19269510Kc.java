package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.api.ICollectOpenChildTabStatusHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Kc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19269510Kc implements ICollectOpenChildTabStatusHelper {
    public static final C19269510Kc LIZ = new C19269510Kc();

    public static boolean LJIIIZ() {
        for (CollectionType collectionType : CollectionType.values()) {
            if (C855730Xaq.LIZJ.LIZ(ICollectOpenChildTabStatusHelper.CollectChildTabStatus.UNKNOWN.getStatus(), LJIIIIZZ(collectionType.getServerType())) == ICollectOpenChildTabStatusHelper.CollectChildTabStatus.OPEN_TAB.getStatus()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.api.ICollectOpenChildTabStatusHelper
    public final List<Integer> LJ() {
        List<C1920630zyE> listLIZLLL = LIZLLL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
        Iterator it = ((ArrayList) listLIZLLL).iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((C1920630zyE) it.next()).LIZ()));
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.profile.api.ICollectOpenChildTabStatusHelper
    public final List<C1920630zyE> LIZLLL() {
        ArrayList arrayList = new ArrayList();
        for (CollectionType collectionType : CollectionType.values()) {
            C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
            String strLJIIIIZZ = LJIIIIZZ(collectionType.getServerType());
            ICollectOpenChildTabStatusHelper.CollectChildTabStatus collectChildTabStatus = ICollectOpenChildTabStatusHelper.CollectChildTabStatus.UNKNOWN;
            int iLIZ = c855730Xaq.LIZ(collectChildTabStatus.getStatus(), strLJIIIIZZ);
            String strLIZIZ = c855730Xaq.LIZIZ(LJII(collectionType.getServerType()), "");
            if (iLIZ != collectChildTabStatus.getStatus()) {
                arrayList.add(new C1920630zyE(collectionType.getServerType(), strLIZIZ, iLIZ));
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.profile.api.ICollectOpenChildTabStatusHelper
    public final String LIZ(int i) {
        return C855730Xaq.LIZJ.LIZIZ(LJII(i), "");
    }

    public static String LJII(int i) {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("child_tab_open_name_");
        sb.append(i);
        sb.append('_');
        User user = C10HR.LIZ;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        return StringBuilderCache.release(sb);
    }

    public static String LJIIIIZZ(int i) {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("child_tab_open_status_");
        sb.append(i);
        sb.append('_');
        User user = C10HR.LIZ;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.profile.api.ICollectOpenChildTabStatusHelper
    public final void LJFF(List<C1920630zyE> list) {
        if (list != null) {
            for (C1920630zyE c1920630zyE : list) {
                C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
                c855730Xaq.LIZLLL(c1920630zyE.LIZIZ(), LJIIIIZZ(c1920630zyE.LIZ()));
                c855730Xaq.LJ(LJII(c1920630zyE.LIZ()), c1920630zyE.LIZJ());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.api.ICollectOpenChildTabStatusHelper
    public final boolean LJI(int i) {
        boolean z = false;
        if (i == CollectionType.FavoriteCollectionType.getServerType()) {
            if (C1326640kWB.LIZIZ() == 0) {
                z = true;
            }
            return !z;
        }
        if (C855730Xaq.LIZJ.LIZ(ICollectOpenChildTabStatusHelper.CollectChildTabStatus.UNKNOWN.getStatus(), LJIIIIZZ(i)) != ICollectOpenChildTabStatusHelper.CollectChildTabStatus.OPEN_TAB.getStatus()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.api.ICollectOpenChildTabStatusHelper
    public final String LIZIZ(List<C1920630zyE> tabData) {
        Intrinsics.checkNotNullParameter(tabData, "tabData");
        StringBuilder sb = new StringBuilder("{");
        int i = 0;
        for (C1920630zyE c1920630zyE : tabData) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1920630zyE c1920630zyE2 = c1920630zyE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('\"');
            sb2.append(c1920630zyE2.LIZ());
            sb2.append("\":");
            sb2.append(c1920630zyE2.LIZIZ());
            sb.append(StringBuilderCache.release(sb2));
            if (i != ((ArrayList) tabData).size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i = i2;
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.profile.api.ICollectOpenChildTabStatusHelper
    public final void LIZJ(String source, List list) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual(source, "privacy_manage")) {
            for (CollectionType collectionType : CollectionType.values()) {
                C855730Xaq.LIZJ.LIZLLL(ICollectOpenChildTabStatusHelper.CollectChildTabStatus.UNKNOWN.getStatus(), LJIIIIZZ(collectionType.getServerType()));
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1920630zyE c1920630zyE = (C1920630zyE) it.next();
            C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
            c855730Xaq.LIZLLL(c1920630zyE.LIZIZ(), LJIIIIZZ(c1920630zyE.LIZ()));
            c855730Xaq.LJ(LJII(c1920630zyE.LIZ()), c1920630zyE.LIZJ());
        }
    }
}
