package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.CommercePermissionStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10Tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19294910Tw {
    public static final String LJFF(User user) {
        if (user == null) {
            return "";
        }
        return RelationService.INSTANCE.replaceBrand(user.getRecommendReasonRelation());
    }

    public static final String LIZ(User user) {
        if (user == null) {
            return null;
        }
        String requestId = user.getRequestId();
        if (requestId == null || StringsKt__StringsKt.isBlank(requestId)) {
            if (user == null) {
                return null;
            }
            return user.getReqLogId();
        }
        return requestId;
    }

    public static final int LJ(User user) {
        Integer num;
        int iIntValue;
        if (user == null || C10W6.LJIIJJI(user) || user.isGovMediaVip() || (((num = user.userAge) != null && (iIntValue = num.intValue()) >= 0 && iIntValue < 18) || user.isNotShowBaseTag())) {
            return 0;
        }
        return user.getGender();
    }

    public static final boolean LJI(User user) {
        if (user == null) {
            return false;
        }
        if (user.getCommercePermission() != null) {
            CommercePermissionStruct commercePermission = user.getCommercePermission();
            if (commercePermission == null || commercePermission.enterprise != 1) {
                return false;
            }
        } else if (user.getCommerceUserLevel() <= 0 || TextUtils.isEmpty(user.getEnterpriseVerifyReason())) {
            return false;
        }
        return true;
    }

    public static final String LJII(User user, String str) {
        if (str != null) {
            if (str.length() == 0) {
                return str;
            }
            String strLIZJ = LIZJ(user, false, false);
            return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, " ", "", false, 4, (Object) null), "Ta", strLIZJ, false, 4, (Object) null), "他(她)", strLIZJ, false, 4, (Object) null);
        }
        return "";
    }

    public static final String LIZJ(User user, boolean z, boolean z2) {
        return LIZIZ(LJ(user), z, z2, false);
    }

    public static final String LIZIZ(int i, boolean z, boolean z2, boolean z3) {
        String str;
        if (i != 1) {
            if (i != 2) {
                if (!z3) {
                    if (C233000oP.LIZ()) {
                        return "他(她)";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    String str2 = " ";
                    if (z) {
                        str = " ";
                    } else {
                        str = "";
                    }
                    sb.append(str);
                    sb.append("Ta");
                    if (!z2) {
                        str2 = "";
                    }
                    sb.append(str2);
                    return StringBuilderCache.release(sb);
                }
                return "他";
            }
            return "她";
        }
        return "他";
    }
}
