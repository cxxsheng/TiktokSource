package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mVQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403050mVQ {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZJ(List list) {
        ArrayList arrayList;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                C1402430mUQ c1402430mUQ = new C1402430mUQ();
                c1402430mUQ.LIZ = aweme;
                arrayList.add(c1402430mUQ);
            }
        } else {
            arrayList = null;
        }
        return LIZIZ(arrayList);
    }

    public static List LIZIZ(List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC1400690mRc interfaceC1400690mRcLIZ = LIZ((C1402430mUQ) it.next());
                if (interfaceC1400690mRcLIZ != null) {
                    arrayList.add(interfaceC1400690mRcLIZ);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (hashSet.add(StringsKt__StringsKt.removePrefix(((InterfaceC1400690mRc) next).LJIIJJI(), (CharSequence) "story_"))) {
                    arrayList2.add(next);
                }
            }
            return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        }
        return null;
    }

    public static InterfaceC1400690mRc LIZ(C1402430mUQ model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = model.LIZ;
        IMomentPublishModel iMomentPublishModel = model.LIZJ;
        C2396991Ili c2396991Ili = null;
        String aid = null;
        C2396891IlY c2396891IlY = null;
        C2396881IlX c2396881IlX = null;
        C2397011Ilk c2397011Ilk = null;
        C2396971Ilg c2396971Ilg = null;
        C2396881IlX c2396881IlX2 = null;
        if (model instanceof C1401310mSc) {
            Aweme aweme2 = model.LIZ;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            C1401310mSc c1401310mSc = (C1401310mSc) model;
            return new C1400670mRa(aid, c1401310mSc.LJ, c1401310mSc.LJFF);
        }
        if (aweme != null) {
            if (model.LJIIJ()) {
                IMomentPublishModel iMomentPublishModel2 = model.LIZJ;
                if (iMomentPublishModel2 != null) {
                    c2396891IlY = new C2396891IlY(iMomentPublishModel2);
                }
                return new C1406650mbE(aweme, c2396891IlY);
            }
            if (model.LJIILJJIL()) {
                IMomentPublishModel iMomentPublishModel3 = model.LIZJ;
                if (iMomentPublishModel3 != null) {
                    c2396881IlX = new C2396881IlX(iMomentPublishModel3);
                }
                return new C2397111Ilu(aweme, c2396881IlX);
            }
            if (model.LJII()) {
                IMomentPublishModel iMomentPublishModel4 = model.LIZJ;
                if (iMomentPublishModel4 != null) {
                    c2397011Ilk = new C2397011Ilk(iMomentPublishModel4);
                }
                return new C2397061Ilp(aweme, c2397011Ilk);
            }
            if (model.LJIIL()) {
                IMomentPublishModel iMomentPublishModel5 = model.LIZJ;
                if (iMomentPublishModel5 != null) {
                    c2396971Ilg = new C2396971Ilg(iMomentPublishModel5);
                }
                return new C2397131Ilw(aweme, c2396971Ilg);
            }
            if (model.LJIIJJI()) {
                IMomentPublishModel iMomentPublishModel6 = model.LIZJ;
                if (iMomentPublishModel6 != null) {
                    c2396881IlX2 = new C2396881IlX(iMomentPublishModel6);
                }
                return new C1403070mVS(aweme, c2396881IlX2);
            }
            IMomentPublishModel iMomentPublishModel7 = model.LIZJ;
            if (iMomentPublishModel7 != null) {
                c2396991Ili = new C2396991Ili(iMomentPublishModel7);
            }
            return new C2397081Ilr(aweme, c2396991Ili);
        }
        if (iMomentPublishModel == null) {
            return null;
        }
        if (model.LJIIJ()) {
            return new C2396891IlY(iMomentPublishModel);
        }
        if (model.LJIILJJIL()) {
            return new C2396881IlX(iMomentPublishModel);
        }
        if (model.LJII()) {
            return new C2397011Ilk(iMomentPublishModel);
        }
        if (model.LJIIL()) {
            return new C2396971Ilg(iMomentPublishModel);
        }
        return new C2396991Ili(iMomentPublishModel);
    }
}
