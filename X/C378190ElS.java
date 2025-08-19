package X;

import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowEntity;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ElS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378190ElS {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(AbstractC377830Eks condition, String enterFrom) {
        String strLIZIZ;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LocalizeFollowEntity.Companion.getClass();
        C378090ElI<List<C377780Ekn>> c378090ElICommit = C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeFollowEntity.class)).LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"uid", "follow_status"}), condition, new C377860Ekv(enterFrom)).commit();
        if (c378090ElICommit.LIZIZ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<C377780Ekn> list = c378090ElICommit.LIZ;
            if (list != null) {
                for (C377780Ekn c377780Ekn : list) {
                    C378200ElT c378200ElTLIZ = c377780Ekn.LIZ();
                    if (c378200ElTLIZ == null || (strLIZIZ = c378200ElTLIZ.LIZIZ()) == null) {
                        strLIZIZ = "";
                    }
                    C378200ElT c378200ElT = (C378200ElT) CollectionsKt___CollectionsKt.getOrNull(c377780Ekn.LIZ, 1);
                    if (c378200ElT != null) {
                        numLIZ = c378200ElT.LIZ();
                    } else {
                        numLIZ = null;
                    }
                    if (strLIZIZ.length() > 0 && numLIZ != null) {
                        linkedHashMap.put(strLIZIZ, numLIZ);
                    }
                }
            }
            Result.m1866constructorimpl(linkedHashMap);
            return linkedHashMap;
        }
        Throwable runtimeException = c378090ElICommit.LIZIZ;
        if (runtimeException == null) {
            runtimeException = new RuntimeException("failed");
        }
        Object objCreateFailure = ResultKt.createFailure(runtimeException);
        Result.m1866constructorimpl(objCreateFailure);
        return objCreateFailure;
    }

    public static Object LIZIZ(AbstractC377830Eks condition, String enterFrom) {
        String strLIZIZ;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LocalizeUserEntity.Companion.getClass();
        C378090ElI<List<C377780Ekn>> c378090ElICommit = C378230ElW.LIZ().LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"uid", "follower_status"}), condition, new C377860Ekv(enterFrom)).commit();
        if (c378090ElICommit.LIZIZ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<C377780Ekn> list = c378090ElICommit.LIZ;
            if (list != null) {
                for (C377780Ekn c377780Ekn : list) {
                    C378200ElT c378200ElTLIZ = c377780Ekn.LIZ();
                    if (c378200ElTLIZ == null || (strLIZIZ = c378200ElTLIZ.LIZIZ()) == null) {
                        strLIZIZ = "";
                    }
                    C378200ElT c378200ElT = (C378200ElT) CollectionsKt___CollectionsKt.getOrNull(c377780Ekn.LIZ, 1);
                    if (c378200ElT != null) {
                        numLIZ = c378200ElT.LIZ();
                    } else {
                        numLIZ = null;
                    }
                    if (strLIZIZ.length() > 0 && numLIZ != null) {
                        linkedHashMap.put(strLIZIZ, numLIZ);
                    }
                }
            }
            Result.m1866constructorimpl(linkedHashMap);
            return linkedHashMap;
        }
        Throwable runtimeException = c378090ElICommit.LIZIZ;
        if (runtimeException == null) {
            runtimeException = new RuntimeException("failed");
        }
        Object objCreateFailure = ResultKt.createFailure(runtimeException);
        Result.m1866constructorimpl(objCreateFailure);
        return objCreateFailure;
    }
}
