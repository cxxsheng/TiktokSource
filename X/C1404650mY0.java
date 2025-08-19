package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.MomentFeedContext;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mY0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404650mY0 {
    public final MomentFeedContext LIZ;

    public C1404650mY0(MomentFeedContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final List<InterfaceC1400690mRc> LIZIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        List<InterfaceC1400690mRc> value = this.LIZ.LJJLI().k.getValue();
        if (value != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (Intrinsics.areEqual(((InterfaceC1400690mRc) obj).LJII().getAuthorUid(), uid)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LIZ(String uid, C1404670mY2 exclusiveMomentScope) {
        int iLIZ;
        String aid;
        List<Aweme> listMG;
        Aweme awemeLJII;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(exclusiveMomentScope, "exclusiveMomentScope");
        C1402980mVJ value = this.LIZ.LJJLI().ki1().getValue();
        if (value != null) {
            iLIZ = value.LIZ();
        } else {
            iLIZ = -1;
        }
        InterfaceC1400690mRc value2 = this.LIZ.LJJLI().Ek0().getValue();
        if (value2 == null || (awemeLJII = value2.LJII()) == null || (aid = awemeLJII.getAid()) == null) {
            aid = "";
        }
        List<InterfaceC1400690mRc> listLIZIZ = LIZIZ(uid);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZIZ) {
            if (!C21629519e6.LJJLIIIJLJLI(((InterfaceC1400690mRc) obj).LJII())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!C1404660mY1.LIZ((InterfaceC1400690mRc) next, exclusiveMomentScope)) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String aid2 = ((InterfaceC1400690mRc) it2.next()).LJII().getAid();
            if (aid2 != null) {
                arrayList3.add(aid2);
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
        final ArrayList arrayList4 = new ArrayList();
        IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
        Fragment fragmentP = this.LIZ.b.getFragmentP();
        String eventType = this.LIZ.k.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        InterfaceC1657860t8P interfaceC1657860t8PLJIILLIIL = familiarStoryService.LJIILLIIL(fragmentP, eventType);
        List<InterfaceC1400690mRc> listLIZIZ2 = LIZIZ(uid);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : listLIZIZ2) {
            if (C21629519e6.LJJLIIIJLJLI(((InterfaceC1400690mRc) obj2).LJII())) {
                arrayList5.add(obj2);
            }
        }
        Iterator it3 = arrayList5.iterator();
        while (it3.hasNext()) {
            InterfaceC1400690mRc interfaceC1400690mRc = (InterfaceC1400690mRc) it3.next();
            if (!exclusiveMomentScope.LIZIZ) {
                String aid3 = interfaceC1400690mRc.LJII().getAid();
                if (aid3 != null) {
                    arrayList4.add(aid3);
                }
            } else {
                if (interfaceC1657860t8PLJIILLIIL != null) {
                    listMG = interfaceC1657860t8PLJIILLIIL.MG(interfaceC1400690mRc.LJII());
                } else {
                    listMG = null;
                }
                List listLIZJ = C1403050mVQ.LIZJ(listMG);
                if (listLIZJ != null) {
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj3 : listLIZJ) {
                        if (!C1404660mY1.LIZ((InterfaceC1400690mRc) obj3, exclusiveMomentScope)) {
                            arrayList6.add(obj3);
                        }
                    }
                    Iterator it4 = arrayList6.iterator();
                    while (it4.hasNext()) {
                        InterfaceC1400690mRc interfaceC1400690mRc2 = (InterfaceC1400690mRc) it4.next();
                        if (interfaceC1657860t8PLJIILLIIL != null) {
                            interfaceC1657860t8PLJIILLIIL.Sn(interfaceC1400690mRc2.LJII(), interfaceC1400690mRc.LJII().getAid(), new Function2<Boolean, Aweme, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.moment3.feed.ability.MomentFeedDataAbility$deleteItemsByUidForAggregation$2$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Aweme aweme) {
                                    String aid4;
                                    boolean zBooleanValue = bool.booleanValue();
                                    Aweme aweme2 = aweme;
                                    if (aweme2 != null) {
                                        aid4 = aweme2.getAid();
                                    } else {
                                        aid4 = null;
                                    }
                                    if (zBooleanValue && aid4 != null && aid4.length() != 0) {
                                        arrayList4.add(aid4);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, false);
                        }
                    }
                }
            }
        }
        mutableList.addAll(arrayList4);
        IFeedDataContext iFeedDataContextFeedDataContext = this.LIZ.b.feedDataContext();
        C2127808Fd c2127808Fd = new C2127808Fd();
        DeleteParams deleteParams = c2127808Fd.LIZ;
        deleteParams.LIZJ = iLIZ;
        deleteParams.LIZLLL = aid;
        deleteParams.LIZ = 1;
        deleteParams.LIZIZ = 4;
        c2127808Fd.LIZ.LJFF = CollectionsKt___CollectionsKt.toHashSet(mutableList);
        DeleteParams deleteParamsLIZ = c2127808Fd.LIZ();
        Intrinsics.checkNotNullExpressionValue(deleteParamsLIZ, "build(...)");
        iFeedDataContextFeedDataContext.LIZ(deleteParamsLIZ, "none");
    }
}
