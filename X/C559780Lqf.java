package X;

import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0Lqf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559780Lqf extends C0LUQ<IMContact> {
    public final boolean LIZ;
    public final boolean LIZIZ;

    @Override // X.C0LUP
    public final void onInit() {
    }

    @Override // X.C0LUP
    public final void onRelease() {
    }

    @Override // X.C0LUQ
    public final Object LIZIZ(String str) {
        int i;
        ContactSelectHelper contactSelectHelper = ContactSelectHelper.LIZ;
        boolean z = this.LIZIZ;
        contactSelectHelper.getClass();
        Pair pairLJII = ContactSelectHelper.LJII(str, z);
        List list = (List) pairLJII.getFirst();
        List list2 = (List) pairLJII.getSecond();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            IMUser iMUser = ((C1857240yJz) obj).LJI;
            if (iMUser != null && !iMUser.isBlock()) {
                arrayList.add(obj);
            }
        }
        List<C1857240yJz> listLJI = ContactSelectHelper.LJI(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (C1857240yJz c1857240yJz : listLJI) {
            IMUser iMUser2 = c1857240yJz.LJI;
            if (iMUser2 != null) {
                int i2 = c1857240yJz.LJFF;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            i = -1;
                        } else {
                            i = 1;
                        }
                    } else {
                        i = 3;
                    }
                } else {
                    i = 5;
                }
                iMUser2.setSearchType(i);
            }
            IMUser iMUser3 = c1857240yJz.LJI;
            if (iMUser3 != null) {
                arrayList2.add(iMUser3);
            }
        }
        Collection collectionPlus = arrayList2;
        if (this.LIZ) {
            ContactSelectHelper.LIZ.getClass();
            collectionPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) ContactSelectHelper.LJIIIZ(str, list));
        }
        Result.m1866constructorimpl(collectionPlus);
        return collectionPlus;
    }

    public C559780Lqf(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
