package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Enr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379680Enr {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static final UserCenterResponse<List<User>> LIZ(UserCenterResponse<List<C379630Enm>> userCenterResponse) {
        Object objEmptyList;
        Intrinsics.checkNotNullParameter(userCenterResponse, "<this>");
        if (userCenterResponse.isSuccess()) {
            List<C379630Enm> result = userCenterResponse.getResult();
            if (result != null) {
                objEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(result, 10));
                for (C379630Enm c379630Enm : result) {
                    Intrinsics.checkNotNullParameter(c379630Enm, "<this>");
                    objEmptyList.add(C381570Equ.LIZIZ.LIZJ(c379630Enm));
                }
            } else {
                objEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            UserCenterResponse.Companion.getClass();
            return C379670Enq.LIZIZ(objEmptyList);
        }
        C379670Enq c379670Enq = UserCenterResponse.Companion;
        Throwable throwable = userCenterResponse.getThrowable();
        if (throwable == null) {
            throwable = new RuntimeException("error");
        }
        c379670Enq.getClass();
        return C379670Enq.LIZ(throwable);
    }
}
