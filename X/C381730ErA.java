package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsUserCenterDataProvider$updateRelationAsync$2;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0ErA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381730ErA {
    public static final C381730ErA LIZ = new C381730ErA();

    public final CloseFriendModel LIZ(String str) {
        List<C379630Enm> result;
        C379630Enm c379630Enm;
        if (str != null && str.length() != 0) {
            UserCenterResponse<List<C379630Enm>> userCenterResponseLJIILLIIL = C381700Er7.LIZIZ.LJIILLIIL(ApiTable.CloseFriend, C379470EnW.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(str)));
            if (userCenterResponseLJIILLIIL.isSuccess() && (result = userCenterResponseLJIILLIIL.getResult()) != null && (c379630Enm = (C379630Enm) CollectionsKt___CollectionsKt.firstOrNull((List) result)) != null) {
                return c379630Enm.LJII;
            }
            return null;
        }
        return null;
    }

    public static List LIZIZ(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            CloseFriendModel closeFriendModel = ((C379630Enm) it.next()).LJII;
            if (closeFriendModel != null) {
                arrayList.add(closeFriendModel);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
        Iterator it2 = arrayList.iterator();
        while (true) {
            String str = "";
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            String uid = ((CloseFriendIdlModel) next).getUid();
            if (uid != null) {
                str = uid;
            }
            linkedHashMap.put(str, next);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            C381740ErB c381740ErB = (C381740ErB) it3.next();
            CloseFriendIdlModel closeFriendModel2 = (CloseFriendIdlModel) linkedHashMap.get(c381740ErB.LIZ);
            if (closeFriendModel2 == null) {
                closeFriendModel2 = new CloseFriendModel();
            }
            String str2 = c381740ErB.LIZ;
            int i = c381740ErB.LIZIZ;
            if (str2 == null) {
                str2 = "";
            }
            closeFriendModel2.setUid(str2);
            closeFriendModel2.setCloseFriendType(i);
            closeFriendModel2.setCloseTime(UserCenterUtils.LIZJ() / 1000);
            arrayList2.add(closeFriendModel2);
        }
        return arrayList2;
    }

    public static void LJ(String logInfo, List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(logInfo, "logInfo");
        if (items.isEmpty()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRelationCache, [");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(items, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(176), 31, null));
        sb.append(']');
        C117I.LIZ(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
        Iterator it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(((C381740ErB) it.next()).LIZ);
        }
        List<C379630Enm> result = C381700Er7.LIZIZ.LJIILLIIL(ApiTable.CloseFriend, C379470EnW.LIZIZ(arrayList)).getResult();
        if (result == null) {
            result = CollectionsKt__CollectionsKt.emptyList();
        }
        C2396831IlS.LIZIZ.LIZIZ().LIZ(LIZIZ(items, result));
    }

    public final void LIZLLL(int i, String str, String logInfo) {
        Intrinsics.checkNotNullParameter(logInfo, "logInfo");
        if (str != null && str.length() != 0) {
            LJ(logInfo, CollectionsKt__CollectionsJVMKt.listOf(new C381740ErB(str, i)));
        }
    }

    public final void LIZJ(List items, String logInfo, Function0 function0) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(logInfo, "logInfo");
        if (items.isEmpty()) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        LJ(logInfo, items);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRelationListAsync, [");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(items, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(175), 31, null));
        sb.append(']');
        C117I.LIZ(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
        Iterator it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(((C381740ErB) it.next()).LIZ);
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CloseFriendsUserCenterDataProvider$updateRelationAsync$2(C379470EnW.LIZIZ(arrayList), items, function0, null), 2, null);
    }
}
