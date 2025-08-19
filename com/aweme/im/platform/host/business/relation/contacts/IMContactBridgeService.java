package com.aweme.im.platform.host.business.relation.contacts;

import X.C0FCX;
import X.C1849550y7a;
import X.C376310EiQ;
import X.C377720Ekh;
import X.C377770Ekm;
import X.C377780Ekn;
import X.C377860Ekv;
import X.C377910El0;
import X.C378060ElF;
import X.C378080ElH;
import X.C378090ElI;
import X.C378170ElQ;
import X.C378200ElT;
import X.C378230ElW;
import X.C378260ElZ;
import X.C378280Elb;
import X.C378290Elc;
import X.C378460Elt;
import X.C378740EmL;
import X.C378760EmN;
import X.C380870Epm;
import X.C380880Epn;
import X.C380890Epo;
import X.C380910Epq;
import X.C380950Epu;
import X.C380960Epv;
import X.C380970Epw;
import X.C381010Eq0;
import X.C381020Eq1;
import X.C381050Eq4;
import X.C381320EqV;
import X.InterfaceC375520Eh9;
import X.InterfaceC378010ElA;
import X.InterfaceC380930Eps;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.relation.contacts.exp.FixUCContactFtsQueryUserLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.service.contact.model.ContactFollowCondition;
import com.ss.android.ugc.aweme.im.service.contact.model.FollowContactReadParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowEntity;
import com.ss.android.ugc.aweme.localize.biz.imbizinfo.IMContactMigrateUCExperiments;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeColumnType;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.socialrelation.pack.PackScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class IMContactBridgeService implements InterfaceC380930Eps {
    public static final IMContactBridgeService LIZ = new IMContactBridgeService();

    public final C380880Epn<Integer> LJII() {
        LocalizeUserEntity.Companion.getClass();
        return LJIIJJI((C378090ElI) C378230ElW.LIZ().LJ(null, LJI("im-getTotalUserCount")).commit());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    @Override // X.InterfaceC380930Eps
    public final C380880Epn<List<Pair<String, String>>> LIZLLL() {
        Object objEmptyList;
        String strLIZIZ;
        Pair pair;
        String strLIZIZ2;
        StringBuilder sb = new StringBuilder("queryUidAndSecUidsWithBizAccount");
        Integer numValueOf = null;
        C378090ElI<List<C377780Ekn>> c378090ElICommit = C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeUserEntity.class)).LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"uid", "sec_uid"}), new C377770Ekm(new C381050Eq4(), null), LJI("queryUidAndSecUidsWithSocialRelationSubType")).commit();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" queryId, ");
        sb2.append(c378090ElICommit.LIZ());
        sb2.append(", count:");
        List<C377780Ekn> list = c378090ElICommit.LIZ;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb2.append(numValueOf);
        sb.append(StringBuilderCache.release(sb2));
        if (!c378090ElICommit.LIZIZ()) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C381010Eq0.LIZ(string);
            Exception runtimeException = c378090ElICommit.LIZIZ;
            if (runtimeException == null) {
                runtimeException = new RuntimeException("failed");
            }
            return C381020Eq1.LIZ(runtimeException);
        }
        List<C377780Ekn> list2 = c378090ElICommit.LIZ;
        if (list2 != null) {
            objEmptyList = new ArrayList();
            for (C377780Ekn c377780Ekn : list2) {
                C378200ElT c378200ElT = (C378200ElT) CollectionsKt___CollectionsKt.firstOrNull((List) c377780Ekn.LIZ);
                String str = "";
                if (c378200ElT == null || (strLIZIZ = c378200ElT.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                C378200ElT c378200ElT2 = (C378200ElT) CollectionsKt___CollectionsKt.getOrNull(c377780Ekn.LIZ, 1);
                if (c378200ElT2 != null && (strLIZIZ2 = c378200ElT2.LIZIZ()) != null) {
                    str = strLIZIZ2;
                }
                if (strLIZIZ.length() > 0 && str.length() > 0 && (pair = TuplesKt.to(strLIZIZ, str)) != null) {
                    objEmptyList.add(pair);
                }
            }
        } else {
            objEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C380880Epn<List<Pair<String, String>>> c380880EpnLIZIZ = C381020Eq1.LIZIZ(objEmptyList);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(", querySecUid, ");
        sb3.append(C380880Epn.LIZ(c380880EpnLIZIZ));
        sb.append(StringBuilderCache.release(sb3));
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        C381010Eq0.LIZ(string2);
        return c380880EpnLIZIZ;
    }

    public static C377860Ekv LJI(String str) {
        C377860Ekv c377860Ekv = new C377860Ekv(str);
        c377860Ekv.LIZJ = true;
        return c377860Ekv;
    }

    public final void LJIIIZ(Function1<? super List<C378460Elt>, Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        RelationService.INSTANCE.imContactService().LIZJ(onChange);
    }

    public static C380880Epn LJIIJJI(C378090ElI c378090ElI) {
        if (c378090ElI.LIZIZ()) {
            return C381020Eq1.LIZIZ(c378090ElI.LIZ);
        }
        Exception runtimeException = c378090ElI.LIZIZ;
        if (runtimeException == null) {
            runtimeException = new RuntimeException("failed");
        }
        return C381020Eq1.LIZ(runtimeException);
    }

    public final void LJIIJ(Function0<Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        IMContactAdaptDataLayer.LIZ.getClass();
        BuildersKt__Builders_commonKt.launch$default(IMContactAdaptDataLayer.LJ(), null, null, new IMContactBridgeService$observeUserFtsInfoChange$1(onChange, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Epp] */
    public final void LJIILIIL(final C1849550y7a cacheProvider) {
        Intrinsics.checkNotNullParameter(cacheProvider, "cacheProvider");
        if (!IMContactMigrateUCExperiments.LIZ()) {
            return;
        }
        RelationService.INSTANCE.imContactService().LJFF(new InterfaceC378010ElA() { // from class: X.0Epp
            @Override // X.InterfaceC378010ElA
            public final List<String> LIZ() {
                return cacheProvider.LIZ();
            }

            @Override // X.InterfaceC378010ElA
            public final List<String> LIZIZ() {
                return cacheProvider.LIZIZ();
            }

            @Override // X.InterfaceC378010ElA
            public final void LIZJ(List<? extends IMUser> userList) {
                Intrinsics.checkNotNullParameter(userList, "userList");
                if (!userList.isEmpty()) {
                    cacheProvider.LIZJ(userList);
                }
            }

            @Override // X.InterfaceC378010ElA
            public final IMUser LIZLLL(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                InterfaceC375520Eh9 interfaceC375520Eh9 = cacheProvider.read(uid);
                if (interfaceC375520Eh9 instanceof IMUser) {
                    return (IMUser) interfaceC375520Eh9;
                }
                return null;
            }
        });
    }

    public final C380880Epn LJIILJJIL(List uidList) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        C376310EiQ c376310EiQ = new C376310EiQ(uidList);
        C377910El0 c377910El0 = new C377910El0("need_fts", new C378200ElT(Long.valueOf(0), LocalizeColumnType.Integer));
        LocalizeUserEntity.Companion.getClass();
        return LJIIJJI((C378090ElI) C378230ElW.LIZIZ().LIZIZ(LJI("im-updateUserFtsIndex"), c376310EiQ, c377910El0).commit());
    }

    @Override // X.InterfaceC380930Eps
    public final C380880Epn<List<InterfaceC375520Eh9>> LIZ(C380910Epq param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.LIZ.isEmpty()) {
            return C381020Eq1.LIZIZ(CollectionsKt__CollectionsKt.emptyList());
        }
        C380960Epv c380960Epv = new C380960Epv(PackScene.IM, param.LIZJ, param.LIZ, param.LIZIZ);
        c380960Epv.LJ = param.LIZLLL;
        C381320EqV<IMUser> c381320EqVLIZLLL = RelationService.INSTANCE.imContactService().LIZLLL(c380960Epv);
        Intrinsics.checkNotNullParameter(c381320EqVLIZLLL, "<this>");
        Exception runtimeException = c381320EqVLIZLLL.LIZIZ;
        if (runtimeException == null) {
            List<C378080ElH<IMUser>> list = c381320EqVLIZLLL.LIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C378080ElH) it.next()).LIZ);
            }
            return C381020Eq1.LIZIZ(arrayList);
        }
        if (runtimeException == null) {
            runtimeException = new RuntimeException("error");
        }
        return C381020Eq1.LIZ(runtimeException);
    }

    public final C380880Epn<Integer> LJIIIIZZ(List<? extends ContactFollowCondition> followConditionList) {
        Intrinsics.checkNotNullParameter(followConditionList, "followConditionList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(followConditionList, 10));
        Iterator<T> it = followConditionList.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((ContactFollowCondition) it.next()).getFollowStatus()));
        }
        C378280Elb c378280Elb = new C378280Elb("follow_status", arrayList);
        LocalizeFollowEntity.Companion.getClass();
        return LJIIJJI(((C378090ElI) C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeFollowEntity.class)).LJ(c378280Elb, LJI("im-getUserCount")).commit()).LIZJ(new ALambdaS892S0100000_8(followConditionList, (List<? extends C0FCX>) 91)));
    }

    public final C380880Epn<Unit> LJIIL(C378760EmN param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (!IMContactMigrateUCExperiments.LIZ()) {
            return C381020Eq1.LIZ(new RuntimeException("exp not valid"));
        }
        Object objLIZ = RelationService.INSTANCE.imContactService().LIZ(param);
        if (Result.m1873isSuccessimpl(objLIZ)) {
            return C381020Eq1.LIZIZ(objLIZ);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLIZ);
        if (thM1869exceptionOrNullimpl == null) {
            thM1869exceptionOrNullimpl = new RuntimeException("failed");
        }
        String message = thM1869exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "error";
        }
        return new C380880Epn<>(null, new Exception(message));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.ArrayList] */
    @Override // X.InterfaceC380930Eps
    public final C380880Epn<List<Pair<String, String>>> LJ(List<Integer> relationSubTypeList) {
        ?? EmptyList;
        ?? EmptyList2;
        C380880Epn<List<Pair<String, String>>> c380880EpnLIZIZ;
        String strLIZIZ;
        Pair pair;
        String strLIZIZ2;
        String strLIZIZ3;
        Intrinsics.checkNotNullParameter(relationSubTypeList, "relationSubTypeList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(relationSubTypeList, 10));
        Iterator it = relationSubTypeList.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        C378280Elb c378280Elb = new C378280Elb("follow_sub_type", arrayList);
        StringBuilder sb = new StringBuilder("queryUidAndSecUidsWithSocialRelationSubType");
        C378090ElI<List<C377780Ekn>> c378090ElICommit = C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeFollowEntity.class)).LIZ(CollectionsKt__CollectionsJVMKt.listOf("uid"), new C377770Ekm(c378280Elb, null), LJI("queryUidAndSecUidsWithSocialRelationSubType")).commit();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("queryId, ");
        sb2.append(c378090ElICommit.LIZ());
        sb.append(StringBuilderCache.release(sb2));
        if (!c378090ElICommit.LIZIZ()) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C381010Eq0.LIZ(string);
            Exception runtimeException = c378090ElICommit.LIZIZ;
            if (runtimeException == null) {
                runtimeException = new RuntimeException("failed");
            }
            return C381020Eq1.LIZ(runtimeException);
        }
        List<C377780Ekn> list = c378090ElICommit.LIZ;
        if (list != null) {
            EmptyList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C378200ElT c378200ElTLIZ = ((C377780Ekn) it2.next()).LIZ();
                if (c378200ElTLIZ != null && (strLIZIZ3 = c378200ElTLIZ.LIZIZ()) != null) {
                    EmptyList.add(strLIZIZ3);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (EmptyList.isEmpty()) {
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            C381010Eq0.LIZ(string2);
            return C381020Eq1.LIZIZ(CollectionsKt__CollectionsKt.emptyList());
        }
        if (EmptyList.isEmpty()) {
            c380880EpnLIZIZ = C381020Eq1.LIZIZ(CollectionsKt__CollectionsKt.emptyList());
        } else {
            C378090ElI<List<C377780Ekn>> c378090ElICommit2 = C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeUserEntity.class)).LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"uid", "sec_uid"}), new C376310EiQ(EmptyList), LJI("queryUidAndSecUidsWithSocialRelationSubType")).commit();
            if (!c378090ElICommit2.LIZIZ()) {
                Exception runtimeException2 = c378090ElICommit2.LIZIZ;
                if (runtimeException2 == null) {
                    runtimeException2 = new RuntimeException("failed");
                }
                c380880EpnLIZIZ = C381020Eq1.LIZ(runtimeException2);
            } else {
                List<C377780Ekn> list2 = c378090ElICommit2.LIZ;
                if (list2 != null) {
                    EmptyList2 = new ArrayList();
                    for (C377780Ekn c377780Ekn : list2) {
                        C378200ElT c378200ElT = (C378200ElT) CollectionsKt___CollectionsKt.firstOrNull((List) c377780Ekn.LIZ);
                        String str = "";
                        if (c378200ElT == null || (strLIZIZ = c378200ElT.LIZIZ()) == null) {
                            strLIZIZ = "";
                        }
                        C378200ElT c378200ElT2 = (C378200ElT) CollectionsKt___CollectionsKt.getOrNull(c377780Ekn.LIZ, 1);
                        if (c378200ElT2 != null && (strLIZIZ2 = c378200ElT2.LIZIZ()) != null) {
                            str = strLIZIZ2;
                        }
                        if (strLIZIZ.length() > 0 && str.length() > 0 && (pair = TuplesKt.to(strLIZIZ, str)) != null) {
                            EmptyList2.add(pair);
                        }
                    }
                } else {
                    EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                c380880EpnLIZIZ = C381020Eq1.LIZIZ(EmptyList2);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(", querySecUid, ");
        sb3.append(C380880Epn.LIZ(c380880EpnLIZIZ));
        sb.append(StringBuilderCache.release(sb3));
        String string3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        C381010Eq0.LIZ(string3);
        return c380880EpnLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.util.ArrayList] */
    @Override // X.InterfaceC380930Eps
    public final C380880Epn<List<InterfaceC375520Eh9>> LIZJ(FollowContactReadParam readParam) {
        C380880Epn c380880EpnLIZ;
        C380880Epn c380880EpnLIZ2;
        Object objEmptyList;
        Intrinsics.checkNotNullParameter(readParam, "readParam");
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryFollowCondition logId:");
        sb.append(jElapsedRealtimeNanos);
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append((Object) sb2);
        sb3.append(" start, ");
        sb3.append(readParam);
        C381010Eq0.LIZ(StringBuilderCache.release(sb3));
        C380870Epm c380870Epm = new C380870Epm();
        c380870Epm.LIZ = "u.uid";
        c380870Epm.LIZIZ = new C380970Epw("user", "u");
        if (!readParam.LIZIZ.isEmpty()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("u.uid");
            sb4.append(" = f.uid");
            c380870Epm.LIZIZ("follow", "f", StringBuilderCache.release(sb4));
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("u.uid");
        sb5.append(" = i.uid");
        c380870Epm.LIZIZ("im_biz_info", "i", StringBuilderCache.release(sb5));
        C380950Epu c380950Epu = new C380950Epu();
        if (!readParam.LIZIZ.isEmpty()) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(readParam.LIZIZ, null, "(", ")", 0, null, AFLambdaS360S0000000_8.get$arr$(131), 25, null);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("f.");
            sb6.append("follow_status");
            sb6.append(" in ");
            sb6.append(strJoinToString$default);
            c380950Epu.LIZ(StringBuilderCache.release(sb6));
        }
        if (!readParam.LIZJ.isEmpty()) {
            String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(readParam.LIZLLL, null, "(", ")", 0, null, AFLambdaS360S0000000_8.get$arr$(132), 25, null);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("u.uid");
            sb7.append(" in ");
            sb7.append(strJoinToString$default2);
            c380950Epu.LIZ(StringBuilderCache.release(sb7));
        } else if (!readParam.LIZLLL.isEmpty()) {
            String strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(readParam.LIZLLL, null, "(", ")", 0, null, AFLambdaS360S0000000_8.get$arr$(133), 25, null);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("u.uid");
            sb8.append(" not in ");
            sb8.append(strJoinToString$default3);
            c380950Epu.LIZ(StringBuilderCache.release(sb8));
        }
        String string = c380950Epu.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c380870Epm.LIZLLL = string;
        if (readParam.LJI && (!readParam.LIZIZ.isEmpty())) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("f.");
            sb9.append("follow_status");
            sb9.append(" DESC");
            String value = StringBuilderCache.release(sb9);
            Intrinsics.checkNotNullParameter(value, "value");
            ((ArrayList) c380870Epm.LJ).add(value);
        }
        if (readParam.LJII) {
            ((ArrayList) c380870Epm.LJ).add("u.sort_weight ASC");
        }
        int i = readParam.LJ;
        if (i > 0) {
            c380870Epm.LJFF = Integer.valueOf(i);
        }
        int i2 = readParam.LJFF;
        if (i2 > 0) {
            c380870Epm.LJI = Integer.valueOf(i2);
        }
        C377720Ekh c377720Ekh = C377720Ekh.LIZIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        C378090ElI c378090ElI = (C378090ElI) c377720Ekh.LIZJ(curUserId).LIZ(LJI("queryUserIdListWithCondition"), c380870Epm).commit();
        if (c378090ElI.LIZIZ()) {
            List list = (List) c378090ElI.LIZ;
            if (list != null) {
                objEmptyList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) ((C378060ElF) it.next()).LIZ);
                    if (objFirstOrNull != null) {
                        objEmptyList.add(objFirstOrNull);
                    }
                }
            } else {
                objEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            c380880EpnLIZ = C381020Eq1.LIZIZ(objEmptyList);
        } else {
            Exception runtimeException = c378090ElI.LIZIZ;
            if (runtimeException == null) {
                runtimeException = new RuntimeException("query id failed");
            }
            c380880EpnLIZ = C381020Eq1.LIZ(runtimeException);
        }
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(",step1 queryId, ");
        sb10.append(C380880Epn.LIZ(c380880EpnLIZ));
        sb2.append(StringBuilderCache.release(sb10));
        if (!c380880EpnLIZ.LIZIZ()) {
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            C381010Eq0.LIZ(string2);
            return c380880EpnLIZ.LIZJ(AFLambdaS360S0000000_8.get$arr$(130));
        }
        List listEmptyList = (List) c380880EpnLIZ.LIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            String string3 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            C381010Eq0.LIZ(string3);
            return C381020Eq1.LIZIZ(CollectionsKt__CollectionsKt.emptyList());
        }
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("queryFollowUserListWithCondition-");
        sb11.append(readParam.LIZ);
        String source = StringBuilderCache.release(sb11);
        Intrinsics.checkNotNullParameter(source, "source");
        C380910Epq c380910EpqLIZ = new C380890Epo(listEmptyList, false, source).LIZ();
        Intrinsics.checkNotNullParameter(c380910EpqLIZ, "<this>");
        C380960Epv c380960Epv = new C380960Epv(PackScene.IM, c380910EpqLIZ.LIZJ, c380910EpqLIZ.LIZ, c380910EpqLIZ.LIZIZ);
        c380960Epv.LJ = c380910EpqLIZ.LIZLLL;
        C381320EqV<IMUser> c381320EqVLIZLLL = RelationService.INSTANCE.imContactService().LIZLLL(c380960Epv);
        Exception exc = c381320EqVLIZLLL.LIZIZ;
        if (exc == null) {
            List<C378080ElH<IMUser>> list2 = c381320EqVLIZLLL.LIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                V v = ((C378080ElH) it2.next()).LIZ;
                if (v != 0) {
                    arrayList.add(v);
                }
            }
            c380880EpnLIZ2 = C381020Eq1.LIZIZ(arrayList);
        } else {
            c380880EpnLIZ2 = C381020Eq1.LIZ(exc);
        }
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append(",step2 queryUser, ");
        sb12.append(C380880Epn.LIZ(c380880EpnLIZ2));
        sb2.append(StringBuilderCache.release(sb12));
        String string4 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
        C381010Eq0.LIZ(string4);
        if (!c380880EpnLIZ2.LIZIZ()) {
            Exception runtimeException2 = c380880EpnLIZ2.LIZIZ;
            if (runtimeException2 == null) {
                runtimeException2 = new RuntimeException("get user failed");
            }
            return C381020Eq1.LIZ(runtimeException2);
        }
        Object objEmptyList2 = c380880EpnLIZ2.LIZ;
        if (objEmptyList2 == null) {
            objEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        return C381020Eq1.LIZIZ(objEmptyList2);
    }

    public final Object LJFF(C378740EmL c378740EmL, Continuation<? super C380880Epn<List<InterfaceC375520Eh9>>> continuation) {
        Object objCreateFailure;
        if (!IMContactMigrateUCExperiments.LIZ()) {
            return C381020Eq1.LIZ(new RuntimeException("exp not valid"));
        }
        if (c378740EmL.LIZ.isEmpty()) {
            objCreateFailure = ResultKt.createFailure(new RuntimeException("uid size 0"));
            Result.m1866constructorimpl(objCreateFailure);
        } else {
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "error";
            }
            return new C380880Epn(null, new Exception(message));
        }
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new IMContactBridgeService$fetchFromNet$3(c378740EmL, SystemClock.elapsedRealtime(), null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    @Override // X.InterfaceC380930Eps
    public final C380880Epn<List<String>> LIZIZ(int i, String source) {
        Object objEmptyList;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        C378290Elc c378290Elc = new C378290Elc("need_fts", 1);
        C378260ElZ c378260ElZ = null;
        if (((Boolean) FixUCContactFtsQueryUserLimitSettings.LIZ.getValue()).booleanValue()) {
            c378260ElZ = new C378260ElZ(i, 0);
        }
        C378090ElI<List<C377780Ekn>> c378090ElICommit = C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeUserEntity.class)).LIZ(CollectionsKt__CollectionsJVMKt.listOf("uid"), new C377770Ekm(c378290Elc, c378260ElZ), LJI("im-getUserListNeedFtsIndex")).commit();
        if (!c378090ElICommit.LIZIZ()) {
            Exception runtimeException = c378090ElICommit.LIZIZ;
            if (runtimeException == null) {
                runtimeException = new RuntimeException("failed");
            }
            return C381020Eq1.LIZ(runtimeException);
        }
        List<C377780Ekn> list = c378090ElICommit.LIZ;
        if (list != null) {
            objEmptyList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C378200ElT c378200ElTLIZ = ((C377780Ekn) it.next()).LIZ();
                if (c378200ElTLIZ != null && (strLIZIZ = c378200ElTLIZ.LIZIZ()) != null) {
                    objEmptyList.add(strLIZIZ);
                }
            }
        } else {
            objEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return C381020Eq1.LIZIZ(objEmptyList);
    }
}
