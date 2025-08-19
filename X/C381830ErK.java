package X;

import Y.AConsumerS96S0100000_8;
import Y.AFunctionS442S0100000_8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialrelation.utils.SRUtils;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ErK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381830ErK implements InterfaceC383120EtP<C381860ErN, List<? extends User>> {
    public static final C381830ErK LIZ = new C381830ErK();

    @Override // X.InterfaceC383120EtP
    public final String getDataTag() {
        return "mate_list";
    }

    @Override // X.InterfaceC383120EtP
    public final Object LIZIZ(C381860ErN param) {
        Intrinsics.checkNotNullParameter(param, "param");
        throw new RuntimeException("not support");
    }

    @Override // X.InterfaceC383120EtP
    public final String LIZLLL(List<? extends User> list) {
        List<? extends User> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            return SRUtils.LIZIZ(list2, AFLambdaS353S0000000_1.get$arr$(422));
        }
        return "";
    }

    @Override // X.InterfaceC383120EtP
    public final Observable<List<? extends User>> LIZ(AbstractC381960ErX abstractC381960ErX) {
        C381860ErN param = (C381860ErN) abstractC381960ErX;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!C19362310iI.LIZIZ.LJIIIIZZ()) {
            Observable<List<? extends User>> observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        Observable<List<? extends User>> map = C381700Er7.LIZIZ.LJFF(new C379600Enj(RequestSource.SOCIAL_PLATFORM, param.LIZ())).doOnNext(new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(309), 38)).flatMap(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8(param, 375), 14)).flatMap(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8(param, 376), 14)).map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(310), 14));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC383120EtP
    public final List<? extends User> LIZJ(AbstractC381960ErX abstractC381960ErX) throws Throwable {
        boolean zLJIILL;
        Object objCreateFailure;
        List listEmptyList;
        Object obj;
        boolean zBooleanValue;
        C381860ErN param = (C381860ErN) abstractC381960ErX;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!C19362310iI.LIZIZ.LJIIIIZZ()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        RelationLog.i("Social_Relation_MateIdListCache", "loadMateUidListSync called");
        int i = 0;
        File fileLIZ = C381880ErP.LIZ(false);
        if (fileLIZ == null) {
            zLJIILL = false;
        } else if (fileLIZ.exists()) {
            zLJIILL = true;
        } else {
            zLJIILL = C0HQ8.LJIILL(fileLIZ.getAbsolutePath());
        }
        if (!zLJIILL) {
            RelationLog.LIZ("Social_Relation_MateIdListCache", "loadMateUidListSync failed, cache file does not exist");
            Object objCreateFailure2 = ResultKt.createFailure(new RuntimeException("loadMateUid file not exist"));
            Result.m1866constructorimpl(objCreateFailure2);
            obj = objCreateFailure2;
        } else {
            try {
                objCreateFailure = FileUtils.LJ(fileLIZ, "UTF-8");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rel1.mat1.lis.mat6", "lomat7uidlisyn2j4", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                String str = (String) objCreateFailure;
                if (StringExtKt.isNotNullOrEmpty(str)) {
                    Intrinsics.checkNotNull(str);
                    listEmptyList = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadMateUidListSync success, list size: ");
                sb.append(listEmptyList.size());
                RelationLog.i("Social_Relation_MateIdListCache", StringBuilderCache.release(sb));
                Result.m1866constructorimpl(listEmptyList);
                obj = listEmptyList;
            } else {
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("loadMateUidListSync failed to read file, error: ");
                    sb2.append(thM1869exceptionOrNullimpl);
                    RelationLog.LIZ("Social_Relation_MateIdListCache", StringBuilderCache.release(sb2));
                }
                Object objCreateFailure3 = ResultKt.createFailure(new RuntimeException("loadMateUid file error"));
                Result.m1866constructorimpl(objCreateFailure3);
                obj = objCreateFailure3;
            }
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        List listEmptyList2 = (List) obj2;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getByLocal mateIds:");
        sb3.append(SRUtils.LIZ(listEmptyList2));
        C382740Esn.LIZIZ("mate_list", StringBuilderCache.release(sb3));
        List<C379380EnN> listLJ = LJ(param, false);
        C379460EnV c379460EnVLIZ = C379470EnW.LIZ();
        c379460EnVLIZ.LIZ(listLJ);
        c379460EnVLIZ.LIZLLL = false;
        UserCenterResponse<List<C379630Enm>> userCenterResponse = C381700Er7.LIZIZ.LIZJ(ApiTable.Mate, c379460EnVLIZ).get();
        if (!userCenterResponse.isSuccess()) {
            Throwable throwable = userCenterResponse.getThrowable();
            if (throwable == null) {
                throw new RuntimeException("error");
            }
            throw throwable;
        }
        List<User> result = C379680Enr.LIZ(userCenterResponse).getResult();
        if (result == null) {
            result = CollectionsKt__CollectionsKt.emptyList();
        }
        if (C382040Erf.LIZJ()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : result) {
                Boolean boolLIZLLL = C382040Erf.LIZLLL((User) obj3);
                if (boolLIZLLL != null) {
                    zBooleanValue = boolLIZLLL.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    arrayList.add(obj3);
                }
            }
            result = arrayList;
        }
        if (listEmptyList2.isEmpty()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("getByLocal exist_count:");
            sb4.append(result.size());
            C382740Esn.LIZIZ("mate_list", StringBuilderCache.release(sb4));
            return result;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(result, 10)), 16));
        for (Object obj4 : result) {
            linkedHashMap.put(((User) obj4).getUid(), obj4);
        }
        ArrayList arrayList2 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listEmptyList2.iterator();
        while (it.hasNext()) {
            User user = (User) linkedHashMap.get(it.next());
            if (user != null) {
                arrayList2.add(user);
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                linkedHashSet.add(uid);
            } else {
                i++;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("getByLocal sortByIdList, exist_count:");
        sb5.append(result.size());
        sb5.append(", found_count:");
        sb5.append(linkedHashSet.size());
        sb5.append(", not_found_count:");
        sb5.append(i);
        C382740Esn.LIZIZ("mate_list", StringBuilderCache.release(sb5));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!CollectionsKt___CollectionsKt.contains(linkedHashSet, entry.getKey())) {
                arrayList2.add(entry.getValue());
            }
        }
        return arrayList2;
    }

    public static List LJ(C381860ErN c381860ErN, boolean z) {
        ApiTable.Companion.getClass();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C379380EnN(ApiTable.BasicUserV2, true, z));
        if (c381860ErN.LIZIZ) {
            listMutableListOf.add(new C379380EnN(ApiTable.CloseFriend, false, false));
        }
        return listMutableListOf;
    }
}
