package X;

import com.ss.android.ugc.aweme.im.sdk.storage.column.DBIMUserColumn;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.119u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194975119u {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @JvmStatic
    public static final Set<String> LIZIZ(String apiScene) {
        Intrinsics.checkNotNullParameter(apiScene, "apiScene");
        switch (apiScene.hashCode()) {
            case -1145403514:
                if (apiScene.equals("user_profile_other")) {
                    return SetsKt__SetsKt.mutableSetOf(DBIMUserColumn.COLUMN_UID.key, DBIMUserColumn.COLUMN_SEC_UID.key, DBIMUserColumn.COLUMN_NICK_NAME.key, DBIMUserColumn.COLUMN_SIGNATURE.key, DBIMUserColumn.COLUMN_AVATAR_THUMB.key, DBIMUserColumn.COLUMN_FOLLOW_STATUS.key, DBIMUserColumn.COLUMN_UNIQUE_ID.key, DBIMUserColumn.COLUMN_WEIBO_VERIFY.key, DBIMUserColumn.COLUMN_CUSTOM_VERIFY.key, DBIMUserColumn.COLUMN_ENTERPRISE_VERIFY_REASON.key, DBIMUserColumn.COLUMN_VERIFICATION_TYPE.key, DBIMUserColumn.COLUMN_REMARK_NAME.key, DBIMUserColumn.COLUMN_SHORT_ID.key, DBIMUserColumn.COLUMN_COMMERCE_USER_LEVEL.key, DBIMUserColumn.COLUMN_CONTACT_NAME.key, DBIMUserColumn.COLUMN_USER_BLOCK_STATUS.key, DBIMUserColumn.COLUMN_USER_BLOCKED_STATUS.key, DBIMUserColumn.COLUMN_IS_ENTERPRISE.key, DBIMUserColumn.COLUMN_FOLLOWER_STATUS.key, DBIMUserColumn.COLUMN_CONSULT_NICK_NAME.key, DBIMUserColumn.COLUMN_CONSULT_AVATAR_THUMB.key, DBIMUserColumn.COLUMN_USER_IMAGE_EXEMPT.key, DBIMUserColumn.COLUMN_USER_ROLE_TAG.key, DBIMUserColumn.COLUMN_USER_NOT_SEE.key, DBIMUserColumn.COLUMN_USER_AVATAR_SMALL.key, DBIMUserColumn.COLUMN_USER_GENDER.key, DBIMUserColumn.COLUMN_NICK_NAME_PINYIN.key, DBIMUserColumn.COLUMN_NICK_NAME_INITIAL.key, DBIMUserColumn.COLUMN_REMARK_PINYIN.key, DBIMUserColumn.COLUMN_REMARK_INITIAL.key, DBIMUserColumn.COLUMN_SORT_WEIGHT.key, DBIMUserColumn.COLUMN_NEED_BUILD_FTS_INDEX.key, DBIMUserColumn.COLUMN_USER_LOCAL_CREATE_TIME.key, DBIMUserColumn.COLUMN_ROLE_ID_LIST.key, DBIMUserColumn.COLUMN_USER_PERMISSION.key, DBIMUserColumn.COLUMN_USER_ACCOUNT_CERT_INFO.key, DBIMUserColumn.COLUMN_IM_IS_OVERSEA.key);
                }
                break;
            case -715103626:
                if (apiScene.equals("profile_scene")) {
                    String str = DBIMUserColumn.COLUMN_SEC_UID.key;
                    return SetsKt__SetsKt.mutableSetOf(DBIMUserColumn.COLUMN_UID.key, str, DBIMUserColumn.COLUMN_CONSULT_NICK_NAME.key, DBIMUserColumn.COLUMN_CONSULT_AVATAR_THUMB.key, DBIMUserColumn.COLUMN_VERIFICATION_TYPE.key, DBIMUserColumn.COLUMN_USER_NOT_SEE.key, DBIMUserColumn.COLUMN_UNIQUE_ID.key, DBIMUserColumn.COLUMN_SIGNATURE.key, DBIMUserColumn.COLUMN_SHORT_ID.key, str, DBIMUserColumn.COLUMN_USER_ROLE_TAG.key, DBIMUserColumn.COLUMN_REMARK_NAME.key, DBIMUserColumn.COLUMN_NICK_NAME.key, DBIMUserColumn.COLUMN_USER_BLOCK_STATUS.key, DBIMUserColumn.COLUMN_USER_IMAGE_EXEMPT.key, DBIMUserColumn.COLUMN_USER_GENDER.key, DBIMUserColumn.COLUMN_FOLLOWER_STATUS.key, DBIMUserColumn.COLUMN_FOLLOW_STATUS.key, DBIMUserColumn.COLUMN_ENTERPRISE_VERIFY_REASON.key, DBIMUserColumn.COLUMN_CUSTOM_VERIFY.key, DBIMUserColumn.COLUMN_CONTACT_NAME.key, DBIMUserColumn.COLUMN_COMMERCE_USER_LEVEL.key, DBIMUserColumn.COLUMN_AVATAR_THUMB.key, DBIMUserColumn.COLUMN_USER_AVATAR_SMALL.key, DBIMUserColumn.COLUMN_WEIBO_VERIFY.key, DBIMUserColumn.COLUMN_USER_LABEL_INFO.key, DBIMUserColumn.COLUMN_IS_ENTERPRISE.key, DBIMUserColumn.COLUMN_USER_BLOCKED_STATUS.key, DBIMUserColumn.COLUMN_NICK_NAME_PINYIN.key, DBIMUserColumn.COLUMN_NICK_NAME_INITIAL.key, DBIMUserColumn.COLUMN_REMARK_PINYIN.key, DBIMUserColumn.COLUMN_REMARK_INITIAL.key, DBIMUserColumn.COLUMN_SORT_WEIGHT.key, DBIMUserColumn.COLUMN_USER_LABEL_LAST_UPDATE_TIME.key, DBIMUserColumn.COLUMN_NEED_BUILD_FTS_INDEX.key, DBIMUserColumn.COLUMN_USER_LOCAL_CREATE_TIME.key, DBIMUserColumn.COLUMN_ROLE_ID_LIST.key, DBIMUserColumn.COLUMN_USER_PERMISSION.key, DBIMUserColumn.COLUMN_AI_DOUBLE_SEC_UID.key, DBIMUserColumn.COLUMN_AI_DOUBLE_ASCRIPTION_SEC_UID.key, DBIMUserColumn.COLUMN_USER_ACCOUNT_CERT_INFO.key, DBIMUserColumn.COLUMN_SOCIAL_RELATION_TYPE.key, DBIMUserColumn.COLUMN_SOCIAL_RELATION_SUB_TYPE.key, DBIMUserColumn.COLUMN_AI_SINGLE_CHAT.key, DBIMUserColumn.COLUMN_IM_ACTIVE_LEVEL.key, DBIMUserColumn.COLUMN_IM_BOT_EXTRA_INFO.key, DBIMUserColumn.COLUMN_IM_IS_OVERSEA.key, DBIMUserColumn.COLUMN_AI_ALIAS_NICK_NAME.key, DBIMUserColumn.COLUMN_MATE_RELATION.key, DBIMUserColumn.COLUMN_MATE_ADD_PERMISSION.key, DBIMUserColumn.COLUMN_USER_AI_DOUBLE_MAIN.key, DBIMUserColumn.COLUMN_BLESS_END_TIME_TYPE.key);
                }
                break;
            case 101703702:
                if (apiScene.equals("user_profile_self")) {
                    return SetsKt__SetsKt.mutableSetOf(DBIMUserColumn.COLUMN_UID.key, DBIMUserColumn.COLUMN_SEC_UID.key, DBIMUserColumn.COLUMN_NICK_NAME.key, DBIMUserColumn.COLUMN_SIGNATURE.key, DBIMUserColumn.COLUMN_AVATAR_THUMB.key, DBIMUserColumn.COLUMN_FOLLOW_STATUS.key, DBIMUserColumn.COLUMN_UNIQUE_ID.key, DBIMUserColumn.COLUMN_WEIBO_VERIFY.key, DBIMUserColumn.COLUMN_CUSTOM_VERIFY.key, DBIMUserColumn.COLUMN_ENTERPRISE_VERIFY_REASON.key, DBIMUserColumn.COLUMN_VERIFICATION_TYPE.key, DBIMUserColumn.COLUMN_REMARK_NAME.key, DBIMUserColumn.COLUMN_SHORT_ID.key, DBIMUserColumn.COLUMN_COMMERCE_USER_LEVEL.key, DBIMUserColumn.COLUMN_CONTACT_NAME.key, DBIMUserColumn.COLUMN_USER_BLOCK_STATUS.key, DBIMUserColumn.COLUMN_USER_BLOCKED_STATUS.key, DBIMUserColumn.COLUMN_IS_ENTERPRISE.key, DBIMUserColumn.COLUMN_FOLLOWER_STATUS.key, DBIMUserColumn.COLUMN_CONSULT_NICK_NAME.key, DBIMUserColumn.COLUMN_CONSULT_AVATAR_THUMB.key, DBIMUserColumn.COLUMN_USER_IMAGE_EXEMPT.key, DBIMUserColumn.COLUMN_USER_ROLE_TAG.key, DBIMUserColumn.COLUMN_USER_NOT_SEE.key, DBIMUserColumn.COLUMN_USER_AVATAR_SMALL.key, DBIMUserColumn.COLUMN_USER_GENDER.key, DBIMUserColumn.COLUMN_NICK_NAME_PINYIN.key, DBIMUserColumn.COLUMN_NICK_NAME_INITIAL.key, DBIMUserColumn.COLUMN_REMARK_PINYIN.key, DBIMUserColumn.COLUMN_REMARK_INITIAL.key, DBIMUserColumn.COLUMN_SORT_WEIGHT.key, DBIMUserColumn.COLUMN_NEED_BUILD_FTS_INDEX.key, DBIMUserColumn.COLUMN_USER_LOCAL_CREATE_TIME.key, DBIMUserColumn.COLUMN_ROLE_ID_LIST.key, DBIMUserColumn.COLUMN_USER_PERMISSION.key, DBIMUserColumn.COLUMN_USER_ACCOUNT_CERT_INFO.key, DBIMUserColumn.COLUMN_IM_IS_OVERSEA.key);
                }
                break;
            case 339204258:
                if (apiScene.equals("user_info")) {
                    return SetsKt__SetsKt.mutableSetOf(DBIMUserColumn.COLUMN_UID.key, DBIMUserColumn.COLUMN_SEC_UID.key, DBIMUserColumn.COLUMN_NICK_NAME.key, DBIMUserColumn.COLUMN_SIGNATURE.key, DBIMUserColumn.COLUMN_AVATAR_THUMB.key, DBIMUserColumn.COLUMN_FOLLOW_STATUS.key, DBIMUserColumn.COLUMN_UNIQUE_ID.key, DBIMUserColumn.COLUMN_WEIBO_VERIFY.key, DBIMUserColumn.COLUMN_CUSTOM_VERIFY.key, DBIMUserColumn.COLUMN_ENTERPRISE_VERIFY_REASON.key, DBIMUserColumn.COLUMN_VERIFICATION_TYPE.key, DBIMUserColumn.COLUMN_REMARK_NAME.key, DBIMUserColumn.COLUMN_SORT_WEIGHT.key, DBIMUserColumn.COLUMN_INITIAL_LETTER.key, DBIMUserColumn.COLUMN_SHORT_ID.key, DBIMUserColumn.COLUMN_REMARK_PINYIN.key, DBIMUserColumn.COLUMN_REMARK_INITIAL.key, DBIMUserColumn.COLUMN_NICK_NAME_PINYIN.key, DBIMUserColumn.COLUMN_NICK_NAME_INITIAL.key, DBIMUserColumn.COLUMN_COMMERCE_USER_LEVEL.key, DBIMUserColumn.COLUMN_CONTACT_NAME.key, DBIMUserColumn.COLUMN_CONTACT_NAME_PINYIN.key, DBIMUserColumn.COLUMN_CONTACT_NAME_INITIAL.key, DBIMUserColumn.COLUMN_USER_SHARE_STATUS.key, DBIMUserColumn.COLUMN_USER_FRIEND_REC_TYPE.key, DBIMUserColumn.COLUMN_USER_FRIEND_REC_TIME.key, DBIMUserColumn.COLUMN_USER_BLOCK_STATUS.key, DBIMUserColumn.COLUMN_USER_LOCAL_CREATE_TIME.key, DBIMUserColumn.COLUMN_IS_ENTERPRISE.key, DBIMUserColumn.COLUMN_NEED_BUILD_FTS_INDEX.key, DBIMUserColumn.COLUMN_FOLLOWER_STATUS.key, DBIMUserColumn.COLUMN_CONSULT_NICK_NAME.key, DBIMUserColumn.COLUMN_CONSULT_AVATAR_THUMB.key, DBIMUserColumn.COLUMN_USER_LABEL_INFO.key, DBIMUserColumn.COLUMN_USER_LABEL_LAST_UPDATE_TIME.key, DBIMUserColumn.COLUMN_USER_IMAGE_EXEMPT.key, DBIMUserColumn.COLUMN_USER_ROLE_TAG.key, DBIMUserColumn.COLUMN_USER_NOT_SEE.key, DBIMUserColumn.COLUMN_USER_AVATAR_SMALL.key, DBIMUserColumn.COLUMN_USER_BLOCKED_STATUS.key, DBIMUserColumn.COLUMN_USER_GENDER.key, DBIMUserColumn.COLUMN_ROLE_ID_LIST.key, DBIMUserColumn.COLUMN_AI_DOUBLE_SEC_UID.key, DBIMUserColumn.COLUMN_AI_DOUBLE_ASCRIPTION_SEC_UID.key, DBIMUserColumn.COLUMN_USER_ACCOUNT_CERT_INFO.key, DBIMUserColumn.COLUMN_SOCIAL_RELATION_TYPE.key, DBIMUserColumn.COLUMN_SOCIAL_RELATION_SUB_TYPE.key, DBIMUserColumn.COLUMN_AI_SINGLE_CHAT.key, DBIMUserColumn.COLUMN_IM_ACTIVE_LEVEL.key, DBIMUserColumn.COLUMN_IM_BOT_EXTRA_INFO.key, DBIMUserColumn.COLUMN_IM_IS_OVERSEA.key, DBIMUserColumn.COLUMN_AI_ALIAS_NICK_NAME.key, DBIMUserColumn.COLUMN_MATE_RELATION.key, DBIMUserColumn.COLUMN_MATE_ADD_PERMISSION.key, DBIMUserColumn.COLUMN_USER_AI_DOUBLE_MAIN.key, DBIMUserColumn.COLUMN_BLESS_END_TIME_TYPE.key);
                }
                break;
            case 1708547207:
                if (apiScene.equals("spotlight_relation")) {
                    return SetsKt__SetsKt.mutableSetOf(DBIMUserColumn.COLUMN_UID.key, DBIMUserColumn.COLUMN_SEC_UID.key, DBIMUserColumn.COLUMN_NICK_NAME.key, DBIMUserColumn.COLUMN_SIGNATURE.key, DBIMUserColumn.COLUMN_AVATAR_THUMB.key, DBIMUserColumn.COLUMN_FOLLOW_STATUS.key, DBIMUserColumn.COLUMN_UNIQUE_ID.key, DBIMUserColumn.COLUMN_WEIBO_VERIFY.key, DBIMUserColumn.COLUMN_CUSTOM_VERIFY.key, DBIMUserColumn.COLUMN_ENTERPRISE_VERIFY_REASON.key, DBIMUserColumn.COLUMN_VERIFICATION_TYPE.key, DBIMUserColumn.COLUMN_REMARK_NAME.key, DBIMUserColumn.COLUMN_SORT_WEIGHT.key, DBIMUserColumn.COLUMN_INITIAL_LETTER.key, DBIMUserColumn.COLUMN_SHORT_ID.key, DBIMUserColumn.COLUMN_REMARK_PINYIN.key, DBIMUserColumn.COLUMN_REMARK_INITIAL.key, DBIMUserColumn.COLUMN_NICK_NAME_PINYIN.key, DBIMUserColumn.COLUMN_NICK_NAME_INITIAL.key, DBIMUserColumn.COLUMN_COMMERCE_USER_LEVEL.key, DBIMUserColumn.COLUMN_CONTACT_NAME.key, DBIMUserColumn.COLUMN_CONTACT_NAME_PINYIN.key, DBIMUserColumn.COLUMN_CONTACT_NAME_INITIAL.key, DBIMUserColumn.COLUMN_USER_SHARE_STATUS.key, DBIMUserColumn.COLUMN_USER_FRIEND_REC_TYPE.key, DBIMUserColumn.COLUMN_USER_FRIEND_REC_TIME.key, DBIMUserColumn.COLUMN_USER_BLOCK_STATUS.key, DBIMUserColumn.COLUMN_USER_LOCAL_CREATE_TIME.key, DBIMUserColumn.COLUMN_IS_ENTERPRISE.key, DBIMUserColumn.COLUMN_NEED_BUILD_FTS_INDEX.key, DBIMUserColumn.COLUMN_FOLLOWER_STATUS.key, DBIMUserColumn.COLUMN_CONSULT_NICK_NAME.key, DBIMUserColumn.COLUMN_CONSULT_AVATAR_THUMB.key, DBIMUserColumn.COLUMN_USER_LABEL_INFO.key, DBIMUserColumn.COLUMN_USER_LABEL_LAST_UPDATE_TIME.key, DBIMUserColumn.COLUMN_USER_IMAGE_EXEMPT.key, DBIMUserColumn.COLUMN_USER_ROLE_TAG.key, DBIMUserColumn.COLUMN_USER_NOT_SEE.key, DBIMUserColumn.COLUMN_USER_AVATAR_SMALL.key, DBIMUserColumn.COLUMN_USER_BLOCKED_STATUS.key, DBIMUserColumn.COLUMN_USER_GENDER.key, DBIMUserColumn.COLUMN_ROLE_ID_LIST.key, DBIMUserColumn.COLUMN_AI_DOUBLE_SEC_UID.key, DBIMUserColumn.COLUMN_AI_DOUBLE_ASCRIPTION_SEC_UID.key, DBIMUserColumn.COLUMN_USER_ACCOUNT_CERT_INFO.key, DBIMUserColumn.COLUMN_SOCIAL_RELATION_TYPE.key, DBIMUserColumn.COLUMN_SOCIAL_RELATION_SUB_TYPE.key, DBIMUserColumn.COLUMN_AI_SINGLE_CHAT.key, DBIMUserColumn.COLUMN_IM_ACTIVE_LEVEL.key, DBIMUserColumn.COLUMN_IM_BOT_EXTRA_INFO.key, DBIMUserColumn.COLUMN_IM_IS_OVERSEA.key, DBIMUserColumn.COLUMN_AI_ALIAS_NICK_NAME.key, DBIMUserColumn.COLUMN_MATE_RELATION.key, DBIMUserColumn.COLUMN_MATE_ADD_PERMISSION.key, DBIMUserColumn.COLUMN_USER_AI_DOUBLE_MAIN.key, DBIMUserColumn.COLUMN_BLESS_END_TIME_TYPE.key);
                }
                break;
        }
        return new LinkedHashSet();
    }

    public static void LIZ(IMUser iMUser, IMUser newUser) {
        int followStatus;
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        if (newUser.getFollowStatusErrCode() != 0) {
            if (iMUser != null) {
                followStatus = iMUser.getFollowStatus();
            } else {
                followStatus = 0;
            }
            newUser.setFollowStatus(followStatus);
        }
    }
}
