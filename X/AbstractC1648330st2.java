package X;

import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0st2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1648330st2 implements InterfaceC1648120ssh {
    public final C1648300ssz LIZ(int i) {
        Object objLJFF;
        boolean zLJIIJ;
        if (this instanceof C1648350st4) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftReceiverRepoService.class);
            } else {
                objLJFF = null;
            }
            GiftReceiverRepoService giftReceiverRepoService = (GiftReceiverRepoService) objLJFF;
            if (giftReceiverRepoService != null) {
                zLJIIJ = giftReceiverRepoService.LJIIJ(i);
            } else {
                zLJIIJ = false;
            }
            Boolean boolValueOf = Boolean.valueOf(zLJIIJ);
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                C1648300ssz c1648300ssz = ((C1648350st4) this).LIZJ.get(Integer.valueOf(i));
                if (c1648300ssz == null) {
                    return new C1648300ssz(null, new ArrayList());
                }
                return c1648300ssz;
            }
            return new C1648300ssz(null, new ArrayList());
        }
        return new C1648300ssz(null, new ArrayList());
    }

    public final C1648300ssz LIZIZ(int i) {
        if (i != 2) {
            if (i != 4) {
                if (i != 8) {
                    if (i != 1024) {
                        return new C1648300ssz(null, new ArrayList());
                    }
                    return new C1648300ssz(null, LIZ(6).LIZ);
                }
                return new C1648300ssz(LIZ(4).LIZIZ, LIZ(4).LIZ);
            }
            List listPlus = CollectionsKt___CollectionsKt.plus((Collection) LIZ(2).LIZ, (Iterable) LIZ(3).LIZ);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listPlus) {
                if (hashSet.add(((IBaseUserBase) obj).getIdString())) {
                    arrayList.add(obj);
                }
            }
            return new C1648300ssz(null, arrayList);
        }
        List listPlus2 = CollectionsKt___CollectionsKt.plus((Collection) LIZ(1).LIZ, (Iterable) LIZ(5).LIZ);
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listPlus2) {
            if (hashSet2.add(((IBaseUserBase) obj2).getIdString())) {
                arrayList2.add(obj2);
            }
        }
        return new C1648300ssz(null, arrayList2);
    }
}
