package X;

import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0v11, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730160v11 {
    public static final /* synthetic */ int LIZ = 0;

    public static C968800bD1 LIZJ(IMUser iMUser, String str) {
        String str2;
        long jLongValue;
        IMMember iMMemberLJIILL;
        Long longOrNull;
        int i;
        String str3;
        List<String> urlList;
        String strLJI = null;
        if (iMUser == null) {
            return null;
        }
        if (!IMExtensionsKt.isNonNullOrEmpty(iMUser.getUid()) && !IMExtensionsKt.isNonNullOrEmpty(str)) {
            iMMemberLJIILL = null;
        } else {
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            String uid = iMUser.getUid();
            if (uid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            iMUser.getSecUid();
            iMMemberLJIILL = GroupMemberManager.LJIILL(jLongValue, null, str2, "IMHunterDataUtils");
        }
        String uid2 = iMUser.getUid();
        String secUid = iMUser.getSecUid();
        String nickname = iMUser.getNickname();
        List<Long> roleIds = iMUser.getRoleIds();
        boolean zIsNewBusinessAccount = iMUser.isNewBusinessAccount();
        int gender = iMUser.getGender();
        if (gender != 1) {
            if (gender != 2) {
                i = -1;
            } else {
                i = 1;
            }
        } else {
            i = 0;
        }
        int followStatus = iMUser.getFollowStatus();
        String strLIZJ = UExKt.LIZJ(iMUser);
        UrlModel avatarThumb = iMUser.getAvatarThumb();
        if (avatarThumb != null && (urlList = avatarThumb.getUrlList()) != null) {
            str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        } else {
            str3 = null;
        }
        if (iMMemberLJIILL != null) {
            strLJI = C579200Mgt.LJI(iMMemberLJIILL, "group.alias.default", str);
        }
        return new C968800bD1(uid2, secUid, nickname, strLJI, strLIZJ, followStatus, str3, i, roleIds, zIsNewBusinessAccount);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0338  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(com.bytedance.im.core.model.Conversation r47, java.lang.String r48, com.bytedance.im.core.model.Message r49, org.json.JSONObject r50, android.net.Uri r51, java.util.List r52) {
        /*
            Method dump skipped, instructions count: 975
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1730160v11.LIZ(com.bytedance.im.core.model.Conversation, java.lang.String, com.bytedance.im.core.model.Message, org.json.JSONObject, android.net.Uri, java.util.List):org.json.JSONObject");
    }
}
