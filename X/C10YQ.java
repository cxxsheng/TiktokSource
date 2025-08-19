package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.music.OriginalMusician;
import com.ss.android.ugc.aweme.music.model.LunaDiversionStruct;
import com.ss.android.ugc.aweme.profile.experiment.ProfileMoreItemsSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.social.relation.utils.SocialSceneListSettings;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.ugc.aweme.MateRelationStructData;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10YQ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10YQ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (C19362310iI.LIZIZ.LJIIIIZZ() && SettingsManager.getInstance().getBooleanValue("profile_add_mate_button_enable", true)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(User user) {
        if (user != null) {
            if (user.isBlocked() || user.isBlock) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZJ(String str) {
        Object[] objArr = (Object[]) SocialSceneListSettings.LIZIZ.getValue();
        if (objArr != null) {
            if (str == null) {
                str = "";
            }
            if (ArraysKt___ArraysKt.contains((String[]) objArr, str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJ(User user) {
        MateRelationStructData mateRelation;
        if (user != null && (mateRelation = user.getMateRelation()) != null && mateRelation.getMateStatus() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(User user) {
        Integer numValueOf;
        if (user != null) {
            numValueOf = Integer.valueOf(user.mateAddPermission);
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || numValueOf.intValue() == 0) {
            return true;
        }
        if (numValueOf.intValue() == 2) {
            return C19315810an.LIZIZ(user);
        }
        if (numValueOf.intValue() == 1) {
            return C19315810an.LJIIJ(user);
        }
        if (numValueOf.intValue() != 3) {
            return true;
        }
        return C19315810an.LIZJ(user);
    }

    public static boolean LJFF(User user) {
        LunaDiversionStruct lunaDiversion;
        UserCertInfo accountCertInfoStruct;
        Integer labelStyle;
        if (user != null) {
            OriginalMusician originalMusician = user.getOriginalMusician();
            if (originalMusician != null) {
                lunaDiversion = originalMusician.getLunaDiversion();
            } else {
                lunaDiversion = null;
            }
            if (lunaDiversion != null || (user != null && (accountCertInfoStruct = user.getAccountCertInfoStruct()) != null && (labelStyle = accountCertInfoStruct.getLabelStyle()) != null && labelStyle.intValue() == 4)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJI(User user) {
        MateRelationStructData mateRelation;
        if (user != null && (mateRelation = user.getMateRelation()) != null && mateRelation.getMateApplyReverse() == 1) {
            if (C19315810an.LJIIJ(user) || (C19298010Vb.LIZ() && C19315810an.LJIIJJI(user))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIIIZZ(User user, String str) {
        if (!ProfileMoreItemsSettings.LIZ()) {
            RelationLog.i(str, "未命中面板改造开关");
            return false;
        }
        if (!AccountProxyService.userService().isLogin()) {
            RelationLog.i(str, "未登录");
            return false;
        }
        if (C1DCZ.LIZIZ.LIZ().LJI(user, str)) {
            RelationLog.i(str, "已经是朋友");
            return false;
        }
        if (LIZIZ(user)) {
            RelationLog.i(str, "拉黑或被拉黑");
            return false;
        }
        if (user != null && user.isBusinessAccount()) {
            RelationLog.i(str, "对方为B类账号");
            return false;
        }
        if (!LJFF(user) || C19362310iI.LIZIZ.LJFF()) {
            return true;
        }
        RelationLog.i(str, "对方为音乐人账号");
        return false;
    }

    public static boolean LJII(User user, String tag, String str, String str2) {
        MateRelationStructData mateRelation;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!LJIIIIZZ(user, tag)) {
            RelationLog.i(tag, "基础条件监测不通过");
            return false;
        }
        if (C19362310iI.LIZIZ.LJI().LIZIZ() && user != null && (mateRelation = user.getMateRelation()) != null && C19308410Zb.LIZLLL(mateRelation)) {
            return false;
        }
        if (LJI(user)) {
            RelationLog.i(tag, "待通过申请");
            return true;
        }
        if (C19298010Vb.LIZ()) {
            RelationLog.i(tag, "放开私密账号限制");
        } else if (user != null && user.isSecret() && C19315810an.LJFF(user)) {
            RelationLog.i(tag, "对方私密账号且未关注");
            return false;
        }
        if (C19315810an.LIZIZ(user)) {
            RelationLog.i(tag, "已关注对方");
        }
        if (C1DCZ.LIZIZ.LIZ().LIZJ(user, tag)) {
            RelationLog.i(tag, "高置信");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is social scene: ");
        sb.append(str);
        sb.append(" || ");
        sb.append(str2);
        RelationLog.i(tag, StringBuilderCache.release(sb));
        if (LIZJ(str) || LIZJ(str2)) {
            RelationLog.i(tag, "社交场景");
        }
        RelationLog.i(tag, "加朋友条件放宽，未命中前置过滤条件");
        return true;
    }
}
