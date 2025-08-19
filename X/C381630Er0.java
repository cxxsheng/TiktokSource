package X;

import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowEntity;
import com.ss.android.ugc.aweme.localize.biz.friend.LocalizeFriendEntity;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeException;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.follow.SRFollowType;
import com.ss.android.ugc.aweme.socialrelation.model.SRException;
import com.ss.android.ugc.aweme.socialrelation.settings.SocialRelationDataSettings;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.FamiliarConfidenceModel;
import com.ss.android.ugc.aweme.usercenter.model.MateModel;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowRelationModel;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Er0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381630Er0 implements InterfaceC19380410lD {
    public static final C381630Er0 LIZ = new C381630Er0();

    @Override // X.InterfaceC19380410lD
    public final boolean LJII(User user) {
        String uid;
        if (user != null) {
            if (user.getSocialRealRelationType() == 1) {
                return true;
            }
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (LJFF("NoticeContentPresenter", uid)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC19380410lD
    public final boolean LIZ(String str) {
        if (C378730EmK.LIZIZ()) {
            if (C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeFriendEntity.class)).LJFF(new C377860Ekv("default"), str).LIZ != 0) {
                return true;
            }
            return false;
        }
        C379630Enm result = C381700Er7.LIZIZ.LIZLLL(ApiTable.Friend, str).getResult();
        if (result != null && result.LIZIZ != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC19380410lD
    public final C382600EsZ LIZLLL(String str) {
        int value;
        SRException sRException;
        int i = 1;
        if (C378730EmK.LIZ()) {
            C378090ElI c378090ElI = (C378090ElI) C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeFollowEntity.class)).LIZLLL(new C377860Ekv("im_add_mate"), str).commit();
            LocalizeFollowEntity localizeFollowEntity = (LocalizeFollowEntity) c378090ElI.LIZ;
            if (c378090ElI.LIZIZ() && localizeFollowEntity != null) {
                C381640Er1 c381640Er1 = SRFollowType.Companion;
                int followType = localizeFollowEntity.getFollowType();
                c381640Er1.getClass();
                return C382570EsW.LIZJ(C381640Er1.LIZ(followType), C382160Err.LIZIZ);
            }
            LocalizeException localizeException = c378090ElI.LIZIZ;
            AFLambdaS304S0000000_8 defaultMessage = AFLambdaS304S0000000_8.get$arr$(341);
            Intrinsics.checkNotNullParameter(defaultMessage, "defaultMessage");
            if (localizeException == null) {
                sRException = new SRException(0, 0, (String) defaultMessage.invoke());
            } else {
                int errorCode = localizeException.getErrorCode();
                if (errorCode != 1) {
                    if (errorCode != 5) {
                        i = 0;
                    } else {
                        i = 5;
                    }
                }
                sRException = new SRException(i, 0, localizeException.getMessage());
            }
            return C382570EsW.LIZ(sRException, C382160Err.LIZIZ);
        }
        if (ThreadUtils.isMainThread()) {
            return C382570EsW.LIZ(new SRException(5, 0, "operate not allow in ui thread"), C382160Err.LIZIZ);
        }
        C381700Er7 c381700Er7 = C381700Er7.LIZIZ;
        ApiTable apiTable = ApiTable.Follow;
        if (c381700Er7.LJIIJJI(apiTable)) {
            UserCenterResponse<C379630Enm> userCenterResponse = c381700Er7.LJIIIIZZ(apiTable, C379470EnW.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(str))).get();
            C379630Enm result = userCenterResponse.getResult();
            if (userCenterResponse.isSuccess() && result != null) {
                C381640Er1 c381640Er12 = SRFollowType.Companion;
                FollowRelationModel followRelationModel = result.LJIILIIL;
                if (followRelationModel != null) {
                    value = followRelationModel.getFollowType();
                } else {
                    value = SRFollowType.Unknown.getValue();
                }
                c381640Er12.getClass();
                return C382570EsW.LIZJ(C381640Er1.LIZ(value), C382160Err.LIZIZ);
            }
            C382550EsU c382550EsU = SRException.Companion;
            Throwable throwable = userCenterResponse.getThrowable();
            if (throwable == null) {
                throwable = new RuntimeException("read follow table failed");
            }
            c382550EsU.getClass();
            return C382570EsW.LIZ(C382550EsU.LIZ(throwable), C382160Err.LIZIZ);
        }
        return C382570EsW.LIZ(new SRException(1, 0, "follow table not sync"), C382160Err.LIZIZ);
    }

    @Override // X.InterfaceC19380410lD
    public final boolean LIZJ(User user, String key) {
        String uid;
        Intrinsics.checkNotNullParameter(key, "key");
        if (user != null) {
            if (user.getFamiliarConfidence() == 1) {
                return true;
            }
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (LJ(key, uid)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC19380410lD
    public final boolean LJ(String key, String str) {
        FamiliarConfidenceModel familiarConfidenceModel;
        Integer relationType;
        Intrinsics.checkNotNullParameter(key, "key");
        C379630Enm result = C381700Er7.LIZIZ.LIZLLL(ApiTable.FamiliarConfidence, str).getResult();
        if (result != null && (familiarConfidenceModel = result.LJFF) != null && (relationType = familiarConfidenceModel.getRelationType()) != null && relationType.intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC19380410lD
    public final boolean LJFF(String key, String str) {
        FamiliarConfidenceModel familiarConfidenceModel;
        Integer relationType;
        Intrinsics.checkNotNullParameter(key, "key");
        C379630Enm result = C381700Er7.LIZIZ.LIZLLL(ApiTable.FamiliarConfidence, str).getResult();
        if (result != null && (familiarConfidenceModel = result.LJFF) != null && (relationType = familiarConfidenceModel.getRelationType()) != null && relationType.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static Pair LJIIIIZZ(String str, boolean z) {
        boolean z2;
        String strValueOf;
        String message;
        MateModel mateModel;
        C381700Er7 c381700Er7 = C381700Er7.LIZIZ;
        ApiTable apiTable = ApiTable.Mate;
        UserCenterResponse<C379630Enm> userCenterResponseLIZLLL = c381700Er7.LIZLLL(apiTable, str);
        C379630Enm result = userCenterResponseLIZLLL.getResult();
        if (result != null && (mateModel = result.LIZLLL) != null && mateModel.getStatus() == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!userCenterResponseLIZLLL.isSuccess() && z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(z2);
            sb.append(", error:");
            Throwable throwable = userCenterResponseLIZLLL.getThrowable();
            if (throwable != null) {
                message = throwable.getMessage();
            } else {
                message = null;
            }
            sb.append(message);
            sb.append(", hasSync:");
            sb.append(c381700Er7.LJIIJJI(apiTable));
            strValueOf = StringBuilderCache.release(sb);
        } else {
            strValueOf = String.valueOf(z2);
        }
        return TuplesKt.to(Boolean.valueOf(z2), strValueOf);
    }

    @Override // X.InterfaceC19380410lD
    public final boolean LIZIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        boolean zLIZ = SocialRelationDataSettings.LIZ(key);
        Pair pairLJIIIIZZ = LJIIIIZZ(str, zLIZ);
        if (zLIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isMate by uid:");
            sb.append(str);
            sb.append(", key:");
            sb.append(key);
            sb.append(" -> ");
            sb.append((String) pairLJIIIIZZ.getSecond());
            C382740Esn.LIZIZ("mate_state", StringBuilderCache.release(sb));
        }
        return ((Boolean) pairLJIIIIZZ.getFirst()).booleanValue();
    }

    @Override // X.InterfaceC19380410lD
    public final boolean LJI(User user, String key) {
        String uid;
        Intrinsics.checkNotNullParameter(key, "key");
        boolean zLIZ = SocialRelationDataSettings.LIZ(key);
        Boolean boolLIZLLL = C382040Erf.LIZLLL(user);
        String uid2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        Pair pairLJIIIIZZ = LJIIIIZZ(uid, zLIZ);
        if (zLIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isMate by user:");
            if (user != null) {
                uid2 = user.getUid();
            }
            sb.append(uid2);
            sb.append(", key:");
            sb.append(key);
            sb.append(" -> userValue:");
            sb.append(boolLIZLLL);
            sb.append(", localValue:");
            sb.append((String) pairLJIIIIZZ.getSecond());
            C382740Esn.LIZIZ("mate_state", StringBuilderCache.release(sb));
        }
        if (boolLIZLLL != null) {
            return boolLIZLLL.booleanValue();
        }
        return ((Boolean) pairLJIIIIZZ.getFirst()).booleanValue();
    }
}
