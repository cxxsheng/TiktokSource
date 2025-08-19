package X;

import O.O;
import Y.ACallableS400S0100000_13;
import android.content.ContentValues;
import android.database.SQLException;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.WebcastSpInfo;
import com.ss.android.ugc.aweme.im.abtest.ImContactDbSqlCostOptimizeExperiment;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.setting.ImQueryAllUsersLimitSettings;
import com.ss.android.ugc.aweme.im.sdk.storage.column.DBIMUserColumn;
import com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.profile.model.UserPermissionStruct;
import com.ss.ugc.aweme.MateRelationStructData;
import com.tencent.wcdb.base.WCDBException;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.119t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194974119t {
    public static volatile C194974119t LIZ;

    @Deprecated(message = "请勿新增调用，后续会删除此方法")
    public static void LJIILL(String str, String str2, String str3, List list) {
        IMUser iMUser;
        IMUser iMUser2;
        boolean z;
        Pair pair;
        ContentValues contentValuesLIZJ;
        Long lLIZLLL;
        IMLog.i("imUser upt");
        if (list == null || list.isEmpty()) {
            return;
        }
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        if (str2 == null || strLIZ.equals(str2)) {
            ArrayList arrayList = new ArrayList();
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (int i = 0; i < list.size(); i++) {
                IMUser iMUser3 = (IMUser) list.get(i);
                String strLJ = C194978119x.LJ(iMUser3.getDisplayName());
                iMUser3.setSortWeight(C194980119z.LIZ().LIZ.LIZ(strLJ));
                iMUser3.setInitialLetter(C194980119z.LIZ().LIZ.LIZIZ(strLJ));
                if (TextUtils.isEmpty(iMUser3.getAvatarStr())) {
                    try {
                        iMUser3.setAvatarStr(GsonUtil.LJIIJJI(iMUser3.getAvatarThumb()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.imu", "hins17us", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                iMUser3.setRemarkPinyin(C194978119x.LJ(UExKt.LIZJ(iMUser3)).toLowerCase(Locale.getDefault()));
                iMUser3.setRemarkInitial(C194978119x.LJFF(UExKt.LIZJ(iMUser3)).toLowerCase(Locale.getDefault()));
                iMUser3.setNickNamePinyin(C194978119x.LJ(iMUser3.getNickName()).toLowerCase());
                iMUser3.setNickNameInitial(C194978119x.LJFF(iMUser3.getNickName()).toLowerCase());
                iMUser3.setContactNamePinyin(C194978119x.LJ(iMUser3.getContactName()).toLowerCase());
                iMUser3.setContactNameInitial(C194978119x.LJFF(iMUser3.getContactName()).toLowerCase());
            }
            InterfaceC20446414sl interfaceC20446414slLJIIIZ = C20446214sj.LIZLLL().LJIIIZ();
            StringBuilder sb = new StringBuilder();
            HashMap map = new HashMap();
            for (int i2 = 0; i2 < list.size(); i2++) {
                IMUser iMUser4 = (IMUser) list.get(i2);
                if (!TextUtils.isEmpty(iMUser4.getUid())) {
                    sb.append("'");
                    sb.append(iMUser4.getUid());
                    sb.append("',");
                    if ((i2 + 1) % 100 == 0 || i2 == list.size() - 1) {
                        sb.deleteCharAt(sb.length() - 1);
                        InterfaceC1729870v0Y interfaceC1729870v0YLJFF = C20446214sj.LIZLLL().LJFF("select * from SIMPLE_USER where " + DBIMUserColumn.COLUMN_UID.key + " in (" + ((Object) sb) + ")");
                        if (interfaceC1729870v0YLJFF != null) {
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2 = LIZIZ(interfaceC1729870v0YLJFF);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.sto1.da.imu", "gdbususeli", "java/lang/Exception", ProfileManager.VERSION);
                                IMLog.e(e2);
                            }
                            ((CursorImpl) interfaceC1729870v0YLJFF).close();
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                IMUser iMUser5 = (IMUser) arrayList2.get(i3);
                                map.put(iMUser5.getUid(), iMUser5);
                            }
                        }
                        sb = new StringBuilder();
                    }
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IMUser iMUser6 = (IMUser) it.next();
                if (iMUser6 != null && !IMUser.isInvalidUser(iMUser6.getUid())) {
                    IMUser iMUser7 = (IMUser) map.get(iMUser6.getUid());
                    if (iMUser7 != null) {
                        if (str3 != null && !str3.isEmpty()) {
                            pair = LJ(iMUser6, iMUser7, str3);
                        } else {
                            ContentValues contentValues = new ContentValues();
                            HashSet hashSet = new HashSet();
                            if (!TextUtils.isEmpty(iMUser6.getSecUid()) && !iMUser6.getSecUid().equals(iMUser7.getSecUid())) {
                                DBIMUserColumn dBIMUserColumn = DBIMUserColumn.COLUMN_SEC_UID;
                                contentValues.put(dBIMUserColumn.key, iMUser6.getSecUid());
                                hashSet.add(dBIMUserColumn.key);
                            }
                            if (!TextUtils.isEmpty(iMUser6.getNickName()) && !iMUser6.getNickName().equals(iMUser7.getNickName())) {
                                DBIMUserColumn dBIMUserColumn2 = DBIMUserColumn.COLUMN_NICK_NAME;
                                contentValues.put(dBIMUserColumn2.key, iMUser6.getNickName());
                                hashSet.add(dBIMUserColumn2.key);
                                if (iMUser6.getNickNamePinyin() != null && !iMUser6.getNickNamePinyin().equals(iMUser7.getNickNamePinyin())) {
                                    DBIMUserColumn dBIMUserColumn3 = DBIMUserColumn.COLUMN_NICK_NAME_PINYIN;
                                    contentValues.put(dBIMUserColumn3.key, iMUser6.getNickNamePinyin());
                                    hashSet.add(dBIMUserColumn3.key);
                                }
                                if (iMUser6.getNickNameInitial() != null && !iMUser6.getNickNameInitial().equals(iMUser7.getNickNameInitial())) {
                                    DBIMUserColumn dBIMUserColumn4 = DBIMUserColumn.COLUMN_NICK_NAME_INITIAL;
                                    contentValues.put(dBIMUserColumn4.key, iMUser6.getNickNameInitial());
                                    hashSet.add(dBIMUserColumn4.key);
                                }
                                z = true;
                            } else {
                                z = false;
                            }
                            if (iMUser6.getSignature() != null && !iMUser6.getSignature().equals(iMUser7.getSignature())) {
                                DBIMUserColumn dBIMUserColumn5 = DBIMUserColumn.COLUMN_SIGNATURE;
                                contentValues.put(dBIMUserColumn5.key, iMUser6.getSignature());
                                hashSet.add(dBIMUserColumn5.key);
                            }
                            if (iMUser6.getAvatarStr() != null && !iMUser6.getAvatarStr().equals(iMUser7.getAvatarStr())) {
                                DBIMUserColumn dBIMUserColumn6 = DBIMUserColumn.COLUMN_AVATAR_THUMB;
                                contentValues.put(dBIMUserColumn6.key, iMUser6.getAvatarStr());
                                hashSet.add(dBIMUserColumn6.key);
                            }
                            if (iMUser6.getFollowStatusErrCode() == 0 && iMUser6.getFollowStatus() != iMUser7.getFollowStatus()) {
                                DBIMUserColumn dBIMUserColumn7 = DBIMUserColumn.COLUMN_FOLLOW_STATUS;
                                contentValues.put(dBIMUserColumn7.key, Integer.valueOf(iMUser6.getFollowStatus()));
                                hashSet.add(dBIMUserColumn7.key);
                            }
                            if (iMUser6.getUniqueId() != null && !iMUser6.getUniqueId().equals(iMUser7.getUniqueId())) {
                                DBIMUserColumn dBIMUserColumn8 = DBIMUserColumn.COLUMN_UNIQUE_ID;
                                contentValues.put(dBIMUserColumn8.key, iMUser6.getUniqueId());
                                hashSet.add(dBIMUserColumn8.key);
                            }
                            if (iMUser6.getWeiboVerify() != null && !iMUser6.getWeiboVerify().equals(iMUser7.getWeiboVerify())) {
                                DBIMUserColumn dBIMUserColumn9 = DBIMUserColumn.COLUMN_WEIBO_VERIFY;
                                contentValues.put(dBIMUserColumn9.key, iMUser6.getWeiboVerify());
                                hashSet.add(dBIMUserColumn9.key);
                            }
                            if (iMUser6.getCustomVerify() != null && !iMUser6.getCustomVerify().equals(iMUser7.getCustomVerify())) {
                                DBIMUserColumn dBIMUserColumn10 = DBIMUserColumn.COLUMN_CUSTOM_VERIFY;
                                contentValues.put(dBIMUserColumn10.key, iMUser6.getCustomVerify());
                                hashSet.add(dBIMUserColumn10.key);
                            }
                            if (iMUser6.getEnterpriseVerifyReason() != null && !iMUser6.getEnterpriseVerifyReason().equals(iMUser7.getEnterpriseVerifyReason())) {
                                DBIMUserColumn dBIMUserColumn11 = DBIMUserColumn.COLUMN_ENTERPRISE_VERIFY_REASON;
                                contentValues.put(dBIMUserColumn11.key, iMUser6.getEnterpriseVerifyReason());
                                hashSet.add(dBIMUserColumn11.key);
                            }
                            if (iMUser6.getVerificationType() != iMUser7.getVerificationType()) {
                                DBIMUserColumn dBIMUserColumn12 = DBIMUserColumn.COLUMN_VERIFICATION_TYPE;
                                contentValues.put(dBIMUserColumn12.key, Integer.valueOf(iMUser6.getVerificationType()));
                                hashSet.add(dBIMUserColumn12.key);
                            }
                            if (UExKt.LIZJ(iMUser6) != null && !UExKt.LIZJ(iMUser6).equals(iMUser7.getRemarkName())) {
                                DBIMUserColumn dBIMUserColumn13 = DBIMUserColumn.COLUMN_REMARK_NAME;
                                contentValues.put(dBIMUserColumn13.key, UExKt.LIZJ(iMUser6));
                                hashSet.add(dBIMUserColumn13.key);
                                if (iMUser6.getRemarkPinyin() != null && !iMUser6.getRemarkPinyin().equals(iMUser7.getRemarkPinyin())) {
                                    DBIMUserColumn dBIMUserColumn14 = DBIMUserColumn.COLUMN_REMARK_PINYIN;
                                    contentValues.put(dBIMUserColumn14.key, iMUser6.getRemarkPinyin());
                                    hashSet.add(dBIMUserColumn14.key);
                                }
                                if (iMUser6.getRemarkInitial() != null && !iMUser6.getRemarkInitial().equals(iMUser7.getRemarkInitial())) {
                                    DBIMUserColumn dBIMUserColumn15 = DBIMUserColumn.COLUMN_REMARK_INITIAL;
                                    contentValues.put(dBIMUserColumn15.key, iMUser6.getRemarkInitial());
                                    hashSet.add(dBIMUserColumn15.key);
                                }
                                z = true;
                            }
                            if (iMUser6.getSortWeight() != null && !iMUser6.getSortWeight().equals(iMUser7.getSortWeight())) {
                                DBIMUserColumn dBIMUserColumn16 = DBIMUserColumn.COLUMN_SORT_WEIGHT;
                                contentValues.put(dBIMUserColumn16.key, iMUser6.getSortWeight());
                                hashSet.add(dBIMUserColumn16.key);
                            }
                            if (iMUser6.getInitialLetter() != null && !iMUser6.getInitialLetter().equals(iMUser7.getInitialLetter())) {
                                DBIMUserColumn dBIMUserColumn17 = DBIMUserColumn.COLUMN_INITIAL_LETTER;
                                contentValues.put(dBIMUserColumn17.key, iMUser6.getInitialLetter());
                                hashSet.add(dBIMUserColumn17.key);
                            }
                            if (iMUser6.getShortId() != null && !iMUser6.getShortId().equals(iMUser7.getShortId())) {
                                DBIMUserColumn dBIMUserColumn18 = DBIMUserColumn.COLUMN_SHORT_ID;
                                contentValues.put(dBIMUserColumn18.key, iMUser6.getShortId());
                                hashSet.add(dBIMUserColumn18.key);
                            }
                            if (iMUser6.getCommerceUserLevel() != iMUser7.getCommerceUserLevel()) {
                                DBIMUserColumn dBIMUserColumn19 = DBIMUserColumn.COLUMN_COMMERCE_USER_LEVEL;
                                contentValues.put(dBIMUserColumn19.key, Integer.valueOf(iMUser6.getCommerceUserLevel()));
                                hashSet.add(dBIMUserColumn19.key);
                            }
                            if (iMUser6.getContactName() != null && !iMUser6.getContactName().equals(iMUser7.getContactName())) {
                                DBIMUserColumn dBIMUserColumn20 = DBIMUserColumn.COLUMN_CONTACT_NAME;
                                contentValues.put(dBIMUserColumn20.key, iMUser6.getContactName());
                                hashSet.add(dBIMUserColumn20.key);
                            }
                            if (iMUser6.getContactNamePinyin() != null && !iMUser6.getContactNamePinyin().equals(iMUser7.getContactNamePinyin())) {
                                DBIMUserColumn dBIMUserColumn21 = DBIMUserColumn.COLUMN_CONTACT_NAME_PINYIN;
                                contentValues.put(dBIMUserColumn21.key, iMUser6.getContactNamePinyin());
                                hashSet.add(dBIMUserColumn21.key);
                            }
                            if (iMUser6.getContactNameInitial() != null && !iMUser6.getContactNameInitial().equals(iMUser7.getContactNameInitial())) {
                                DBIMUserColumn dBIMUserColumn22 = DBIMUserColumn.COLUMN_CONTACT_NAME_INITIAL;
                                contentValues.put(dBIMUserColumn22.key, iMUser6.getContactNameInitial());
                                hashSet.add(dBIMUserColumn22.key);
                            }
                            if (iMUser6.getShareStatus() != iMUser7.getShareStatus()) {
                                DBIMUserColumn dBIMUserColumn23 = DBIMUserColumn.COLUMN_USER_SHARE_STATUS;
                                contentValues.put(dBIMUserColumn23.key, Integer.valueOf(iMUser6.getShareStatus()));
                                hashSet.add(dBIMUserColumn23.key);
                            }
                            if (iMUser6.isBlock() != iMUser7.isBlock()) {
                                DBIMUserColumn dBIMUserColumn24 = DBIMUserColumn.COLUMN_USER_BLOCK_STATUS;
                                contentValues.put(dBIMUserColumn24.key, Integer.valueOf(iMUser6.isBlock() ? 1 : 0));
                                hashSet.add(dBIMUserColumn24.key);
                            }
                            if (iMUser6.isBlocked() != iMUser7.isBlocked()) {
                                DBIMUserColumn dBIMUserColumn25 = DBIMUserColumn.COLUMN_USER_BLOCKED_STATUS;
                                contentValues.put(dBIMUserColumn25.key, Integer.valueOf(iMUser6.isBlocked() ? 1 : 0));
                                hashSet.add(dBIMUserColumn25.key);
                            }
                            if (iMUser6.isEnterprise() != iMUser7.isEnterprise()) {
                                DBIMUserColumn dBIMUserColumn26 = DBIMUserColumn.COLUMN_IS_ENTERPRISE;
                                contentValues.put(dBIMUserColumn26.key, Integer.valueOf(iMUser6.isEnterprise() ? 1 : 0));
                                hashSet.add(dBIMUserColumn26.key);
                            }
                            if (iMUser6.getFollowerStatus() != iMUser7.getFollowerStatus()) {
                                DBIMUserColumn dBIMUserColumn27 = DBIMUserColumn.COLUMN_FOLLOWER_STATUS;
                                contentValues.put(dBIMUserColumn27.key, Integer.valueOf(iMUser6.getFollowerStatus()));
                                hashSet.add(dBIMUserColumn27.key);
                            }
                            if (iMUser6.getConsultName() != null && !iMUser6.getConsultName().equals(iMUser7.getConsultName())) {
                                DBIMUserColumn dBIMUserColumn28 = DBIMUserColumn.COLUMN_CONSULT_NICK_NAME;
                                contentValues.put(dBIMUserColumn28.key, iMUser6.getConsultName());
                                hashSet.add(dBIMUserColumn28.key);
                            }
                            if (iMUser6.getConsultAvatarStr() != null && !iMUser6.getConsultAvatarStr().equals(iMUser7.getConsultAvatarStr())) {
                                DBIMUserColumn dBIMUserColumn29 = DBIMUserColumn.COLUMN_CONSULT_AVATAR_THUMB;
                                contentValues.put(dBIMUserColumn29.key, iMUser6.getConsultAvatarStr());
                                hashSet.add(dBIMUserColumn29.key);
                            }
                            if (iMUser6.getUserNotSee() != iMUser7.getUserNotSee()) {
                                DBIMUserColumn dBIMUserColumn30 = DBIMUserColumn.COLUMN_USER_NOT_SEE;
                                contentValues.put(dBIMUserColumn30.key, Integer.valueOf(iMUser6.getUserNotSee()));
                                hashSet.add(dBIMUserColumn30.key);
                            }
                            if (!TextUtils.isEmpty(iMUser6.getUserLabelInfo()) && !iMUser6.getUserLabelInfo().equals(iMUser7.getUserLabelInfo()) && iMUser6.getLastUpdateUserLabelInfoTime() > 0) {
                                DBIMUserColumn dBIMUserColumn31 = DBIMUserColumn.COLUMN_USER_LABEL_INFO;
                                contentValues.put(dBIMUserColumn31.key, iMUser6.getUserLabelInfo());
                                hashSet.add(dBIMUserColumn31.key);
                                DBIMUserColumn dBIMUserColumn32 = DBIMUserColumn.COLUMN_USER_LABEL_LAST_UPDATE_TIME;
                                contentValues.put(dBIMUserColumn32.key, Long.valueOf(iMUser6.getLastUpdateUserLabelInfoTime()));
                                hashSet.add(dBIMUserColumn32.key);
                            }
                            if (z) {
                                DBIMUserColumn dBIMUserColumn33 = DBIMUserColumn.COLUMN_NEED_BUILD_FTS_INDEX;
                                contentValues.put(dBIMUserColumn33.key, (Integer) 1);
                                hashSet.add(dBIMUserColumn33.key);
                            }
                            if (contentValues.size() > 0 && iMUser6.getLocalCreateDataTime() != iMUser7.getLocalCreateDataTime()) {
                                DBIMUserColumn dBIMUserColumn34 = DBIMUserColumn.COLUMN_USER_LOCAL_CREATE_TIME;
                                contentValues.put(dBIMUserColumn34.key, Long.valueOf(iMUser6.getLocalCreateDataTime()));
                                hashSet.add(dBIMUserColumn34.key);
                            }
                            if (iMUser6.isImageExempt() != iMUser7.isImageExempt()) {
                                DBIMUserColumn dBIMUserColumn35 = DBIMUserColumn.COLUMN_USER_IMAGE_EXEMPT;
                                contentValues.put(dBIMUserColumn35.key, Integer.valueOf(iMUser6.isImageExempt() ? 1 : 0));
                                hashSet.add(dBIMUserColumn35.key);
                            }
                            if (iMUser6.isAiDoubleMain() != iMUser7.isAiDoubleMain()) {
                                DBIMUserColumn dBIMUserColumn36 = DBIMUserColumn.COLUMN_USER_AI_DOUBLE_MAIN;
                                contentValues.put(dBIMUserColumn36.key, Integer.valueOf(iMUser6.isAiDoubleMain() ? 1 : 0));
                                hashSet.add(dBIMUserColumn36.key);
                            }
                            if (iMUser6.getRoleTag() != null && !TextUtils.equals(iMUser6.getRoleTag(), iMUser7.getRoleTag())) {
                                DBIMUserColumn dBIMUserColumn37 = DBIMUserColumn.COLUMN_USER_ROLE_TAG;
                                contentValues.put(dBIMUserColumn37.key, TextUtils.isEmpty(iMUser6.getRoleTag()) ? "" : iMUser6.getRoleTag());
                                hashSet.add(dBIMUserColumn37.key);
                            }
                            if (iMUser6.getAvatarSmallStr() != null && !iMUser6.getAvatarSmallStr().equals(iMUser7.getAvatarSmallStr())) {
                                DBIMUserColumn dBIMUserColumn38 = DBIMUserColumn.COLUMN_USER_AVATAR_SMALL;
                                contentValues.put(dBIMUserColumn38.key, iMUser6.getAvatarSmallStr());
                                hashSet.add(dBIMUserColumn38.key);
                            }
                            if (iMUser6.getGender() != iMUser7.getGender()) {
                                DBIMUserColumn dBIMUserColumn39 = DBIMUserColumn.COLUMN_USER_GENDER;
                                contentValues.put(dBIMUserColumn39.key, Integer.valueOf(iMUser6.getGender()));
                                hashSet.add(dBIMUserColumn39.key);
                            }
                            if (iMUser6.getRoleIds() != iMUser7.getRoleIds()) {
                                if (iMUser6.getRoleIds() == null) {
                                    iMUser6.setRoleIds(iMUser7.getRoleIds());
                                }
                                if (iMUser6.getRoleIds() == null) {
                                    contentValues.put(DBIMUserColumn.COLUMN_ROLE_ID_LIST.key, "");
                                } else {
                                    GsonUtil.LIZ.getClass();
                                    contentValues.put(DBIMUserColumn.COLUMN_ROLE_ID_LIST.key, GsonProtectorUtils.toJson(GsonUtil.LIZJ(), iMUser6.getRoleIds()));
                                }
                                hashSet.add(DBIMUserColumn.COLUMN_ROLE_ID_LIST.key);
                            }
                            if (!TextUtils.equals(iMUser6.getAccountCertInfo(), iMUser7.getAccountCertInfo())) {
                                DBIMUserColumn dBIMUserColumn40 = DBIMUserColumn.COLUMN_USER_ACCOUNT_CERT_INFO;
                                contentValues.put(dBIMUserColumn40.key, TextUtils.isEmpty(iMUser6.getAccountCertInfo()) ? "" : iMUser6.getAccountCertInfo());
                                hashSet.add(dBIMUserColumn40.key);
                            }
                            if (iMUser6.getSocialRelationType() != iMUser7.getSocialRelationType()) {
                                DBIMUserColumn dBIMUserColumn41 = DBIMUserColumn.COLUMN_SOCIAL_RELATION_TYPE;
                                contentValues.put(dBIMUserColumn41.key, Integer.valueOf(iMUser6.getSocialRelationType()));
                                hashSet.add(dBIMUserColumn41.key);
                            }
                            if (iMUser6.getSocialRelationSubType() != iMUser7.getSocialRelationSubType()) {
                                DBIMUserColumn dBIMUserColumn42 = DBIMUserColumn.COLUMN_SOCIAL_RELATION_SUB_TYPE;
                                contentValues.put(dBIMUserColumn42.key, Integer.valueOf(iMUser6.getSocialRelationSubType()));
                                hashSet.add(dBIMUserColumn42.key);
                            }
                            if (iMUser6.getAiSingleChat() != iMUser7.getAiSingleChat()) {
                                DBIMUserColumn dBIMUserColumn43 = DBIMUserColumn.COLUMN_AI_SINGLE_CHAT;
                                contentValues.put(dBIMUserColumn43.key, Integer.valueOf(iMUser6.getAiSingleChat()));
                                hashSet.add(dBIMUserColumn43.key);
                            }
                            if (iMUser6.getUserPermissionStructList() != iMUser7.getUserPermissionStructList()) {
                                if (iMUser6.getUserPermissionStructList() == null) {
                                    iMUser6.setUserPermissionStructList(iMUser7.getUserPermissionStructList());
                                } else {
                                    GsonUtil.LIZ.getClass();
                                    contentValues.put(DBIMUserColumn.COLUMN_USER_PERMISSION.key, GsonProtectorUtils.toJson(GsonUtil.LIZJ(), iMUser6.getUserPermissionStructList()));
                                }
                                hashSet.add(DBIMUserColumn.COLUMN_USER_PERMISSION.key);
                            }
                            if (iMUser6.getAiDoubleSecUid() != null && !iMUser6.getAiDoubleSecUid().equals(iMUser7.getAiDoubleSecUid())) {
                                DBIMUserColumn dBIMUserColumn44 = DBIMUserColumn.COLUMN_AI_DOUBLE_SEC_UID;
                                contentValues.put(dBIMUserColumn44.key, iMUser6.getAiDoubleSecUid());
                                hashSet.add(dBIMUserColumn44.key);
                            }
                            if (iMUser6.getAiDoubleAscriptionSecUid() != null && !iMUser6.getAiDoubleAscriptionSecUid().equals(iMUser7.getAiDoubleAscriptionSecUid())) {
                                DBIMUserColumn dBIMUserColumn45 = DBIMUserColumn.COLUMN_AI_DOUBLE_ASCRIPTION_SEC_UID;
                                contentValues.put(dBIMUserColumn45.key, iMUser6.getAiDoubleAscriptionSecUid());
                                hashSet.add(dBIMUserColumn45.key);
                            }
                            if (iMUser6.isOverSeaUser() != iMUser7.isOverSeaUser()) {
                                DBIMUserColumn dBIMUserColumn46 = DBIMUserColumn.COLUMN_IM_IS_OVERSEA;
                                contentValues.put(dBIMUserColumn46.key, Integer.valueOf(iMUser6.isOverSeaUser()));
                                hashSet.add(dBIMUserColumn46.key);
                            }
                            if (iMUser6.getMateStatusError() == 0) {
                                if (iMUser6.getMateRelation() != null && !iMUser6.getMateRelation().equals(iMUser7.getMateRelation())) {
                                    if (iMUser6.getMateRelation() == null) {
                                        iMUser6.setMateRelation(iMUser7.getMateRelation());
                                    } else {
                                        GsonUtil.LIZ.getClass();
                                        contentValues.put(DBIMUserColumn.COLUMN_MATE_RELATION.key, GsonProtectorUtils.toJson(GsonUtil.LIZJ(), iMUser6.getMateRelation()));
                                    }
                                    hashSet.add(DBIMUserColumn.COLUMN_MATE_RELATION.key);
                                }
                                if (iMUser6.getMateAddPermission() != iMUser7.getMateAddPermission()) {
                                    DBIMUserColumn dBIMUserColumn47 = DBIMUserColumn.COLUMN_MATE_ADD_PERMISSION;
                                    contentValues.put(dBIMUserColumn47.key, Integer.valueOf(iMUser6.getMateAddPermission()));
                                    hashSet.add(dBIMUserColumn47.key);
                                }
                            }
                            if (iMUser6.getBlessEndTime() != iMUser7.getBlessEndTime()) {
                                DBIMUserColumn dBIMUserColumn48 = DBIMUserColumn.COLUMN_BLESS_END_TIME_TYPE;
                                contentValues.put(dBIMUserColumn48.key, Long.valueOf(iMUser6.getBlessEndTime()));
                                hashSet.add(dBIMUserColumn48.key);
                            }
                            pair = new Pair(contentValues, hashSet);
                        }
                        ContentValues contentValues2 = (ContentValues) pair.first;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(iMUser6.toSimpleString());
                        sb2.append(" updateCvsize=");
                        sb2.append(contentValues2.size());
                        sb2.append(str);
                        sb2.append(str3);
                        IMLog.LIZ(StringBuilderCache.release(sb2));
                        if (contentValues2.size() > 0) {
                            C20446214sj c20446214sjLIZLLL = C20446214sj.LIZLLL();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(DBIMUserColumn.COLUMN_UID.key);
                            sb3.append("=?");
                            c20446214sjLIZLLL.LJIIJ(contentValues2, "SIMPLE_USER", StringBuilderCache.release(sb3), str2, new String[]{iMUser6.getUid()});
                            HashSet hashSet2 = (HashSet) pair.second;
                            if (hashSet2 != null && (hashSet2.contains(DBIMUserColumn.COLUMN_FOLLOWER_STATUS.key) || hashSet2.contains(DBIMUserColumn.COLUMN_FOLLOW_STATUS.key))) {
                                arrayList.add(iMUser6);
                            }
                            HashSet hashSet3 = (HashSet) pair.second;
                            if (hashSet3 != null && (hashSet3.contains(DBIMUserColumn.COLUMN_UNIQUE_ID.key) || hashSet3.contains(DBIMUserColumn.COLUMN_NICK_NAME.key) || hashSet3.contains(DBIMUserColumn.COLUMN_REMARK_NAME.key) || hashSet3.contains(DBIMUserColumn.COLUMN_SHORT_ID.key))) {
                                C1754050vdY.LJ().LIZ.storeBoolean("need_build_contact_index", true);
                            }
                        }
                    } else {
                        if (str3 != null && !str3.isEmpty()) {
                            contentValuesLIZJ = LIZLLL(iMUser6, str3);
                        } else {
                            contentValuesLIZJ = LIZJ(iMUser6);
                        }
                        C20446214sj c20446214sjLIZLLL2 = C20446214sj.LIZLLL();
                        c20446214sjLIZLLL2.getClass();
                        String strLIZ2 = C0FQE.LIZ();
                        strLIZ2.toString();
                        Long l = -1L;
                        if (str2 != null && !strLIZ2.equals(str2)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("insert ");
                            sb4.append("SIMPLE_USER");
                            sb4.append(" but uid not same uidNow=");
                            sb4.append(strLIZ2);
                            sb4.append(" uidFrom=");
                            sb4.append(str2);
                            IMLog.LIZJ(StringBuilderCache.release(sb4));
                        } else if (!TextUtils.isEmpty("SIMPLE_USER")) {
                            long jNanoTime = System.nanoTime();
                            try {
                                InterfaceC20446414sl interfaceC20446414slLJ = c20446214sjLIZLLL2.LJ();
                                if (interfaceC20446414slLJ == null) {
                                    C20446214sj.LJII(jNanoTime, "wcdb_insert", 0, null, "db_null", null);
                                } else {
                                    try {
                                        lLIZLLL = ((C20446014sh) interfaceC20446414slLJ).LIZLLL(contentValuesLIZJ);
                                    } catch (SQLException | WCDBException e3) {
                                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.sto1.ba.dbm", "insinn", "com/tencent/wcdb/base/WCDBException", ProfileManager.VERSION);
                                        IMLog2.LIZLLL(IMModuleTag.BIZ_DB, "Error inserting ", e3);
                                        lLIZLLL = null;
                                    }
                                    C20446214sj.LJII(jNanoTime, "wcdb_insert", 1, null, null, null);
                                    l = lLIZLLL;
                                }
                            } catch (Exception e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.sd.sto1.ba.dbm", "ins", "java/lang/Exception", ProfileManager.VERSION);
                                CrashlyticsWrapper.logException(e4);
                                C20446214sj.LJII(jNanoTime, "wcdb_insert", 0, e4, "db_error", null);
                            }
                        }
                        if (l != null && l.equals(-1L)) {
                            C20446214sj c20446214sjLIZLLL3 = C20446214sj.LIZLLL();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(DBIMUserColumn.COLUMN_UID.key);
                            sb5.append("=?");
                            c20446214sjLIZLLL3.LJIIJ(contentValuesLIZJ, "SIMPLE_USER", StringBuilderCache.release(sb5), str2, new String[]{iMUser6.getUid()});
                        }
                        if (iMUser6.getNeedBuildFtsIndex() == 1) {
                            C1754050vdY.LJ().LIZ.storeBoolean("need_build_contact_index", true);
                        }
                        arrayList.add(iMUser6);
                    }
                }
            }
            C20446214sj.LIZLLL().getClass();
            C20446214sj.LIZIZ(interfaceC20446414slLJIIIZ);
            IMUserRepository iMUserRepository = IMUserRepository.LIZ;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                IMUser iMUser8 = (IMUser) it2.next();
                IMUserRepository iMUserRepository2 = IMUserRepository.LIZ;
                String secUid = iMUser8.getSecUid();
                iMUserRepository2.getClass();
                if (IMUserRepository.LJJIIZ(secUid) && (iMUser2 = (IMUser) IMUserRepository.LJIIL().get(iMUser8.getSecUid())) != null) {
                    iMUser2.setFollowerStatus(iMUser8.getFollowerStatus());
                    iMUser2.setFollowStatus(iMUser8.getFollowStatus());
                }
                if (IMUserRepository.LJJIIZ(iMUser8.getUid()) && (iMUser = (IMUser) IMUserRepository.LJIILIIL().get(iMUser8.getUid())) != null) {
                    iMUser.setFollowerStatus(iMUser8.getFollowerStatus());
                    iMUser.setFollowStatus(iMUser8.getFollowStatus());
                }
            }
            C560910LsU c560910LsU = C560950LsY.LIZ;
            if (!arrayList.isEmpty()) {
                ImTask.callInBackground("ConversationLabelManager_updateConversationRelationLabelByIMUserList", new ACallableS400S0100000_13(arrayList, 16));
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("耗时");
            sb6.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            sb6.append("ms size=");
            sb6.append(list.size());
            sb6.append(" from=");
            sb6.append(str);
            IMLog.LIZ(StringBuilderCache.release(sb6));
            C1754270vdu.LJFF().LJJJJJ();
        }
    }

    public static Pair LJ(IMUser iMUser, IMUser iMUser2, String str) {
        boolean z;
        Set<String> setLIZIZ = C194975119u.LIZIZ(str);
        ContentValues contentValues = new ContentValues();
        HashSet hashSet = new HashSet();
        DBIMUserColumn dBIMUserColumn = DBIMUserColumn.COLUMN_SEC_UID;
        if (setLIZIZ.contains(dBIMUserColumn.key) && !TextUtils.isEmpty(iMUser.getSecUid()) && !iMUser.getSecUid().equals(iMUser2.getSecUid())) {
            contentValues.put(dBIMUserColumn.key, iMUser.getSecUid());
            hashSet.add(dBIMUserColumn.key);
        }
        DBIMUserColumn dBIMUserColumn2 = DBIMUserColumn.COLUMN_NICK_NAME;
        if (setLIZIZ.contains(dBIMUserColumn2.key) && !TextUtils.isEmpty(iMUser.getNickName()) && !iMUser.getNickName().equals(iMUser2.getNickName())) {
            contentValues.put(dBIMUserColumn2.key, iMUser.getNickName());
            hashSet.add(dBIMUserColumn2.key);
            if (iMUser.getNickNamePinyin() != null && !iMUser.getNickNamePinyin().equals(iMUser2.getNickNamePinyin())) {
                DBIMUserColumn dBIMUserColumn3 = DBIMUserColumn.COLUMN_NICK_NAME_PINYIN;
                contentValues.put(dBIMUserColumn3.key, iMUser.getNickNamePinyin());
                hashSet.add(dBIMUserColumn3.key);
            }
            if (iMUser.getNickNameInitial() != null && !iMUser.getNickNameInitial().equals(iMUser2.getNickNameInitial())) {
                DBIMUserColumn dBIMUserColumn4 = DBIMUserColumn.COLUMN_NICK_NAME_INITIAL;
                contentValues.put(dBIMUserColumn4.key, iMUser.getNickNameInitial());
                hashSet.add(dBIMUserColumn4.key);
            }
            z = true;
        } else {
            z = false;
        }
        DBIMUserColumn dBIMUserColumn5 = DBIMUserColumn.COLUMN_SIGNATURE;
        if (setLIZIZ.contains(dBIMUserColumn5.key) && iMUser.getSignature() != null && !iMUser.getSignature().equals(iMUser2.getSignature())) {
            contentValues.put(dBIMUserColumn5.key, iMUser.getSignature());
            hashSet.add(dBIMUserColumn5.key);
        }
        DBIMUserColumn dBIMUserColumn6 = DBIMUserColumn.COLUMN_AVATAR_THUMB;
        if (setLIZIZ.contains(dBIMUserColumn6.key) && iMUser.getAvatarStr() != null && !iMUser.getAvatarStr().equals(iMUser2.getAvatarStr())) {
            contentValues.put(dBIMUserColumn6.key, iMUser.getAvatarStr());
            hashSet.add(dBIMUserColumn6.key);
        }
        DBIMUserColumn dBIMUserColumn7 = DBIMUserColumn.COLUMN_FOLLOW_STATUS;
        if (setLIZIZ.contains(dBIMUserColumn7.key) && iMUser.getFollowStatusErrCode() == 0 && iMUser.getFollowStatus() != iMUser2.getFollowStatus()) {
            contentValues.put(dBIMUserColumn7.key, Integer.valueOf(iMUser.getFollowStatus()));
            hashSet.add(dBIMUserColumn7.key);
        }
        DBIMUserColumn dBIMUserColumn8 = DBIMUserColumn.COLUMN_UNIQUE_ID;
        if (setLIZIZ.contains(dBIMUserColumn8.key) && iMUser.getUniqueId() != null && !iMUser.getUniqueId().equals(iMUser2.getUniqueId())) {
            contentValues.put(dBIMUserColumn8.key, iMUser.getUniqueId());
            hashSet.add(dBIMUserColumn8.key);
        }
        DBIMUserColumn dBIMUserColumn9 = DBIMUserColumn.COLUMN_WEIBO_VERIFY;
        if (setLIZIZ.contains(dBIMUserColumn9.key) && iMUser.getWeiboVerify() != null && !iMUser.getWeiboVerify().equals(iMUser2.getWeiboVerify())) {
            contentValues.put(dBIMUserColumn9.key, iMUser.getWeiboVerify());
            hashSet.add(dBIMUserColumn9.key);
        }
        DBIMUserColumn dBIMUserColumn10 = DBIMUserColumn.COLUMN_CUSTOM_VERIFY;
        if (setLIZIZ.contains(dBIMUserColumn10.key) && iMUser.getCustomVerify() != null && !iMUser.getCustomVerify().equals(iMUser2.getCustomVerify())) {
            contentValues.put(dBIMUserColumn10.key, iMUser.getCustomVerify());
            hashSet.add(dBIMUserColumn10.key);
        }
        DBIMUserColumn dBIMUserColumn11 = DBIMUserColumn.COLUMN_ENTERPRISE_VERIFY_REASON;
        if (setLIZIZ.contains(dBIMUserColumn11.key) && iMUser.getEnterpriseVerifyReason() != null && !iMUser.getEnterpriseVerifyReason().equals(iMUser2.getEnterpriseVerifyReason())) {
            contentValues.put(dBIMUserColumn11.key, iMUser.getEnterpriseVerifyReason());
            hashSet.add(dBIMUserColumn11.key);
        }
        DBIMUserColumn dBIMUserColumn12 = DBIMUserColumn.COLUMN_VERIFICATION_TYPE;
        if (setLIZIZ.contains(dBIMUserColumn12.key) && iMUser.getVerificationType() != iMUser2.getVerificationType()) {
            contentValues.put(dBIMUserColumn12.key, Integer.valueOf(iMUser.getVerificationType()));
            hashSet.add(dBIMUserColumn12.key);
        }
        DBIMUserColumn dBIMUserColumn13 = DBIMUserColumn.COLUMN_REMARK_NAME;
        if (setLIZIZ.contains(dBIMUserColumn13.key) && UExKt.LIZJ(iMUser) != null && !UExKt.LIZJ(iMUser).equals(iMUser2.getRemarkName())) {
            contentValues.put(dBIMUserColumn13.key, UExKt.LIZJ(iMUser));
            hashSet.add(dBIMUserColumn13.key);
            if (iMUser.getRemarkPinyin() != null && !iMUser.getRemarkPinyin().equals(iMUser2.getRemarkPinyin())) {
                DBIMUserColumn dBIMUserColumn14 = DBIMUserColumn.COLUMN_REMARK_PINYIN;
                contentValues.put(dBIMUserColumn14.key, iMUser.getRemarkPinyin());
                hashSet.add(dBIMUserColumn14.key);
            }
            if (iMUser.getRemarkInitial() != null && !iMUser.getRemarkInitial().equals(iMUser2.getRemarkInitial())) {
                DBIMUserColumn dBIMUserColumn15 = DBIMUserColumn.COLUMN_REMARK_INITIAL;
                contentValues.put(dBIMUserColumn15.key, iMUser.getRemarkInitial());
                hashSet.add(dBIMUserColumn15.key);
            }
            z = true;
        }
        DBIMUserColumn dBIMUserColumn16 = DBIMUserColumn.COLUMN_SORT_WEIGHT;
        if (setLIZIZ.contains(dBIMUserColumn16.key) && iMUser.getSortWeight() != null && !iMUser.getSortWeight().equals(iMUser2.getSortWeight())) {
            contentValues.put(dBIMUserColumn16.key, iMUser.getSortWeight());
            hashSet.add(dBIMUserColumn16.key);
        }
        DBIMUserColumn dBIMUserColumn17 = DBIMUserColumn.COLUMN_INITIAL_LETTER;
        if (setLIZIZ.contains(dBIMUserColumn17.key) && iMUser.getInitialLetter() != null && !iMUser.getInitialLetter().equals(iMUser2.getInitialLetter())) {
            contentValues.put(dBIMUserColumn17.key, iMUser.getInitialLetter());
            hashSet.add(dBIMUserColumn17.key);
        }
        DBIMUserColumn dBIMUserColumn18 = DBIMUserColumn.COLUMN_SHORT_ID;
        if (setLIZIZ.contains(dBIMUserColumn18.key) && iMUser.getShortId() != null && !iMUser.getShortId().equals(iMUser2.getShortId())) {
            contentValues.put(dBIMUserColumn18.key, iMUser.getShortId());
            hashSet.add(dBIMUserColumn18.key);
        }
        DBIMUserColumn dBIMUserColumn19 = DBIMUserColumn.COLUMN_COMMERCE_USER_LEVEL;
        if (setLIZIZ.contains(dBIMUserColumn19.key) && iMUser.getCommerceUserLevel() != iMUser2.getCommerceUserLevel()) {
            contentValues.put(dBIMUserColumn19.key, Integer.valueOf(iMUser.getCommerceUserLevel()));
            hashSet.add(dBIMUserColumn19.key);
        }
        DBIMUserColumn dBIMUserColumn20 = DBIMUserColumn.COLUMN_CONTACT_NAME;
        if (setLIZIZ.contains(dBIMUserColumn20.key) && iMUser.getContactName() != null && !iMUser.getContactName().equals(iMUser2.getContactName())) {
            contentValues.put(dBIMUserColumn20.key, iMUser.getContactName());
            hashSet.add(dBIMUserColumn20.key);
        }
        DBIMUserColumn dBIMUserColumn21 = DBIMUserColumn.COLUMN_CONTACT_NAME_PINYIN;
        if (setLIZIZ.contains(dBIMUserColumn21.key) && iMUser.getContactNamePinyin() != null && !iMUser.getContactNamePinyin().equals(iMUser2.getContactNamePinyin())) {
            contentValues.put(dBIMUserColumn21.key, iMUser.getContactNamePinyin());
            hashSet.add(dBIMUserColumn21.key);
        }
        DBIMUserColumn dBIMUserColumn22 = DBIMUserColumn.COLUMN_CONTACT_NAME_INITIAL;
        if (setLIZIZ.contains(dBIMUserColumn22.key) && iMUser.getContactNameInitial() != null && !iMUser.getContactNameInitial().equals(iMUser2.getContactNameInitial())) {
            contentValues.put(dBIMUserColumn22.key, iMUser.getContactNameInitial());
            hashSet.add(dBIMUserColumn22.key);
        }
        DBIMUserColumn dBIMUserColumn23 = DBIMUserColumn.COLUMN_USER_SHARE_STATUS;
        if (setLIZIZ.contains(dBIMUserColumn23.key) && iMUser.getShareStatus() != iMUser2.getShareStatus()) {
            contentValues.put(dBIMUserColumn23.key, Integer.valueOf(iMUser.getShareStatus()));
            hashSet.add(dBIMUserColumn23.key);
        }
        DBIMUserColumn dBIMUserColumn24 = DBIMUserColumn.COLUMN_USER_BLOCK_STATUS;
        if (setLIZIZ.contains(dBIMUserColumn24.key) && iMUser.isBlock() != iMUser2.isBlock()) {
            contentValues.put(dBIMUserColumn24.key, Integer.valueOf(iMUser.isBlock() ? 1 : 0));
            hashSet.add(dBIMUserColumn24.key);
        }
        DBIMUserColumn dBIMUserColumn25 = DBIMUserColumn.COLUMN_USER_BLOCKED_STATUS;
        if (setLIZIZ.contains(dBIMUserColumn25.key) && iMUser.isBlocked() != iMUser2.isBlocked()) {
            contentValues.put(dBIMUserColumn25.key, Integer.valueOf(iMUser.isBlocked() ? 1 : 0));
            hashSet.add(dBIMUserColumn25.key);
        }
        DBIMUserColumn dBIMUserColumn26 = DBIMUserColumn.COLUMN_IS_ENTERPRISE;
        if (setLIZIZ.contains(dBIMUserColumn26.key) && iMUser.isEnterprise() != iMUser2.isEnterprise()) {
            contentValues.put(dBIMUserColumn26.key, Integer.valueOf(iMUser.isEnterprise() ? 1 : 0));
            hashSet.add(dBIMUserColumn26.key);
        }
        DBIMUserColumn dBIMUserColumn27 = DBIMUserColumn.COLUMN_FOLLOWER_STATUS;
        if (setLIZIZ.contains(dBIMUserColumn27.key) && iMUser.getFollowerStatus() != iMUser2.getFollowerStatus()) {
            contentValues.put(dBIMUserColumn27.key, Integer.valueOf(iMUser.getFollowerStatus()));
            hashSet.add(dBIMUserColumn27.key);
        }
        DBIMUserColumn dBIMUserColumn28 = DBIMUserColumn.COLUMN_CONSULT_NICK_NAME;
        if (setLIZIZ.contains(dBIMUserColumn28.key) && iMUser.getConsultName() != null && !iMUser.getConsultName().equals(iMUser2.getConsultName())) {
            contentValues.put(dBIMUserColumn28.key, iMUser.getConsultName());
            hashSet.add(dBIMUserColumn28.key);
        }
        DBIMUserColumn dBIMUserColumn29 = DBIMUserColumn.COLUMN_CONSULT_AVATAR_THUMB;
        if (setLIZIZ.contains(dBIMUserColumn29.key) && iMUser.getConsultAvatarStr() != null && !iMUser.getConsultAvatarStr().equals(iMUser2.getConsultAvatarStr())) {
            contentValues.put(dBIMUserColumn29.key, iMUser.getConsultAvatarStr());
            hashSet.add(dBIMUserColumn29.key);
        }
        DBIMUserColumn dBIMUserColumn30 = DBIMUserColumn.COLUMN_USER_NOT_SEE;
        if (setLIZIZ.contains(dBIMUserColumn30.key) && iMUser.getUserNotSee() != iMUser2.getUserNotSee()) {
            contentValues.put(dBIMUserColumn30.key, Integer.valueOf(iMUser.getUserNotSee()));
            hashSet.add(dBIMUserColumn30.key);
        }
        DBIMUserColumn dBIMUserColumn31 = DBIMUserColumn.COLUMN_USER_LABEL_INFO;
        if (setLIZIZ.contains(dBIMUserColumn31.key) && !TextUtils.isEmpty(iMUser.getUserLabelInfo()) && !iMUser.getUserLabelInfo().equals(iMUser2.getUserLabelInfo()) && iMUser.getLastUpdateUserLabelInfoTime() > 0) {
            contentValues.put(dBIMUserColumn31.key, iMUser.getUserLabelInfo());
            hashSet.add(dBIMUserColumn31.key);
            DBIMUserColumn dBIMUserColumn32 = DBIMUserColumn.COLUMN_USER_LABEL_LAST_UPDATE_TIME;
            contentValues.put(dBIMUserColumn32.key, Long.valueOf(iMUser.getLastUpdateUserLabelInfoTime()));
            hashSet.add(dBIMUserColumn32.key);
        }
        DBIMUserColumn dBIMUserColumn33 = DBIMUserColumn.COLUMN_NEED_BUILD_FTS_INDEX;
        if (setLIZIZ.contains(dBIMUserColumn33.key) && z) {
            contentValues.put(dBIMUserColumn33.key, (Integer) 1);
            hashSet.add(dBIMUserColumn33.key);
        }
        DBIMUserColumn dBIMUserColumn34 = DBIMUserColumn.COLUMN_USER_LOCAL_CREATE_TIME;
        if (setLIZIZ.contains(dBIMUserColumn34.key) && contentValues.size() > 0 && iMUser.getLocalCreateDataTime() != iMUser2.getLocalCreateDataTime()) {
            contentValues.put(dBIMUserColumn34.key, Long.valueOf(iMUser.getLocalCreateDataTime()));
            hashSet.add(dBIMUserColumn34.key);
        }
        DBIMUserColumn dBIMUserColumn35 = DBIMUserColumn.COLUMN_USER_IMAGE_EXEMPT;
        if (setLIZIZ.contains(dBIMUserColumn35.key) && iMUser.isImageExempt() != iMUser2.isImageExempt()) {
            contentValues.put(dBIMUserColumn35.key, Integer.valueOf(iMUser.isImageExempt() ? 1 : 0));
            hashSet.add(dBIMUserColumn35.key);
        }
        DBIMUserColumn dBIMUserColumn36 = DBIMUserColumn.COLUMN_USER_AI_DOUBLE_MAIN;
        if (setLIZIZ.contains(dBIMUserColumn36.key) && iMUser.isAiDoubleMain() != iMUser2.isAiDoubleMain()) {
            contentValues.put(dBIMUserColumn36.key, Integer.valueOf(iMUser.isAiDoubleMain() ? 1 : 0));
            hashSet.add(dBIMUserColumn36.key);
        }
        DBIMUserColumn dBIMUserColumn37 = DBIMUserColumn.COLUMN_USER_ROLE_TAG;
        if (setLIZIZ.contains(dBIMUserColumn37.key) && iMUser.getRoleTag() != null && !TextUtils.equals(iMUser.getRoleTag(), iMUser2.getRoleTag())) {
            contentValues.put(dBIMUserColumn37.key, TextUtils.isEmpty(iMUser.getRoleTag()) ? "" : iMUser.getRoleTag());
            hashSet.add(dBIMUserColumn37.key);
        }
        DBIMUserColumn dBIMUserColumn38 = DBIMUserColumn.COLUMN_USER_AVATAR_SMALL;
        if (setLIZIZ.contains(dBIMUserColumn38.key) && iMUser.getAvatarSmallStr() != null && !iMUser.getAvatarSmallStr().equals(iMUser2.getAvatarSmallStr())) {
            contentValues.put(dBIMUserColumn38.key, iMUser.getAvatarSmallStr());
            hashSet.add(dBIMUserColumn38.key);
        }
        DBIMUserColumn dBIMUserColumn39 = DBIMUserColumn.COLUMN_USER_GENDER;
        if (setLIZIZ.contains(dBIMUserColumn39.key) && iMUser.getGender() != iMUser2.getGender()) {
            contentValues.put(dBIMUserColumn39.key, Integer.valueOf(iMUser.getGender()));
            hashSet.add(dBIMUserColumn39.key);
        }
        DBIMUserColumn dBIMUserColumn40 = DBIMUserColumn.COLUMN_USER_ACCOUNT_CERT_INFO;
        if (setLIZIZ.contains(dBIMUserColumn40.key) && !TextUtils.equals(iMUser.getAccountCertInfo(), iMUser2.getAccountCertInfo())) {
            contentValues.put(dBIMUserColumn40.key, TextUtils.isEmpty(iMUser.getAccountCertInfo()) ? "" : iMUser.getAccountCertInfo());
            hashSet.add(dBIMUserColumn40.key);
        }
        DBIMUserColumn dBIMUserColumn41 = DBIMUserColumn.COLUMN_SOCIAL_RELATION_TYPE;
        if (setLIZIZ.contains(dBIMUserColumn41.key) && iMUser.getSocialRelationType() != iMUser2.getSocialRelationType()) {
            contentValues.put(dBIMUserColumn41.key, Integer.valueOf(iMUser.getSocialRelationType()));
            hashSet.add(dBIMUserColumn41.key);
        }
        DBIMUserColumn dBIMUserColumn42 = DBIMUserColumn.COLUMN_SOCIAL_RELATION_SUB_TYPE;
        if (setLIZIZ.contains(dBIMUserColumn42.key) && iMUser.getSocialRelationSubType() != iMUser2.getSocialRelationSubType()) {
            contentValues.put(dBIMUserColumn42.key, Integer.valueOf(iMUser.getSocialRelationSubType()));
            hashSet.add(dBIMUserColumn42.key);
        }
        DBIMUserColumn dBIMUserColumn43 = DBIMUserColumn.COLUMN_AI_SINGLE_CHAT;
        if (setLIZIZ.contains(dBIMUserColumn43.key) && iMUser.getAiSingleChat() != iMUser2.getAiSingleChat()) {
            contentValues.put(dBIMUserColumn43.key, Integer.valueOf(iMUser.getAiSingleChat()));
            hashSet.add(dBIMUserColumn43.key);
        }
        DBIMUserColumn dBIMUserColumn44 = DBIMUserColumn.COLUMN_ROLE_ID_LIST;
        if (setLIZIZ.contains(dBIMUserColumn44.key) && iMUser.getRoleIds() != iMUser2.getRoleIds()) {
            if (iMUser.getRoleIds() == null) {
                iMUser.setRoleIds(iMUser2.getRoleIds());
            }
            if (iMUser.getRoleIds() == null) {
                contentValues.put(dBIMUserColumn44.key, "");
            } else {
                GsonUtil.LIZ.getClass();
                contentValues.put(dBIMUserColumn44.key, GsonProtectorUtils.toJson(GsonUtil.LIZJ(), iMUser.getRoleIds()));
            }
        }
        DBIMUserColumn dBIMUserColumn45 = DBIMUserColumn.COLUMN_USER_PERMISSION;
        if (setLIZIZ.contains(dBIMUserColumn45.key) && iMUser.getUserPermissionStructList() != iMUser2.getUserPermissionStructList()) {
            if (iMUser.getUserPermissionStructList() == null) {
                iMUser.setUserPermissionStructList(iMUser2.getUserPermissionStructList());
            } else {
                GsonUtil.LIZ.getClass();
                contentValues.put(dBIMUserColumn45.key, GsonProtectorUtils.toJson(GsonUtil.LIZJ(), iMUser.getUserPermissionStructList()));
            }
            hashSet.add(dBIMUserColumn45.key);
        }
        DBIMUserColumn dBIMUserColumn46 = DBIMUserColumn.COLUMN_AI_DOUBLE_SEC_UID;
        if (setLIZIZ.contains(dBIMUserColumn46.key) && !TextUtils.equals(iMUser.getAiDoubleSecUid(), iMUser2.getAiDoubleSecUid())) {
            contentValues.put(dBIMUserColumn46.key, iMUser.getAiDoubleSecUid());
            hashSet.add(dBIMUserColumn46.key);
        }
        DBIMUserColumn dBIMUserColumn47 = DBIMUserColumn.COLUMN_AI_DOUBLE_ASCRIPTION_SEC_UID;
        if (setLIZIZ.contains(dBIMUserColumn47.key) && !TextUtils.equals(iMUser.getAiDoubleAscriptionSecUid(), iMUser2.getAiDoubleAscriptionSecUid())) {
            contentValues.put(dBIMUserColumn47.key, iMUser.getAiDoubleAscriptionSecUid());
            hashSet.add(dBIMUserColumn47.key);
        }
        DBIMUserColumn dBIMUserColumn48 = DBIMUserColumn.COLUMN_IM_ACTIVE_LEVEL;
        if (setLIZIZ.contains(dBIMUserColumn48.key) && iMUser.getImActiveLevel() != iMUser2.getImActiveLevel()) {
            contentValues.put(dBIMUserColumn48.key, Integer.valueOf(iMUser.getImActiveLevel()));
            hashSet.add(dBIMUserColumn48.key);
        }
        DBIMUserColumn dBIMUserColumn49 = DBIMUserColumn.COLUMN_IM_BOT_EXTRA_INFO;
        if (setLIZIZ.contains(dBIMUserColumn49.key) && !TextUtils.equals(iMUser.getBotExtraInfoStr(), iMUser2.getBotExtraInfoStr())) {
            contentValues.put(dBIMUserColumn49.key, iMUser.getBotExtraInfoStr());
            hashSet.add(dBIMUserColumn49.key);
        }
        DBIMUserColumn dBIMUserColumn50 = DBIMUserColumn.COLUMN_IM_IS_OVERSEA;
        if (setLIZIZ.contains(dBIMUserColumn50.key) && iMUser.isOverSeaUser() != iMUser2.isOverSeaUser()) {
            contentValues.put(dBIMUserColumn50.key, Integer.valueOf(iMUser.isOverSeaUser()));
            hashSet.add(dBIMUserColumn50.key);
        }
        DBIMUserColumn dBIMUserColumn51 = DBIMUserColumn.COLUMN_AI_ALIAS_NICK_NAME;
        if (setLIZIZ.contains(dBIMUserColumn51.key) && !TextUtils.equals(iMUser.getAiAliasNickName(), iMUser2.getAiAliasNickName())) {
            contentValues.put(dBIMUserColumn51.key, iMUser.getAiAliasNickName());
            hashSet.add(dBIMUserColumn51.key);
        }
        if (iMUser.getMateStatusError() == 0) {
            DBIMUserColumn dBIMUserColumn52 = DBIMUserColumn.COLUMN_MATE_RELATION;
            if (setLIZIZ.contains(dBIMUserColumn52.key) && iMUser.getMateRelation() != iMUser2.getMateRelation()) {
                if (iMUser.getMateRelation() == null) {
                    iMUser.setMateRelation(iMUser2.getMateRelation());
                } else {
                    GsonUtil.LIZ.getClass();
                    contentValues.put(dBIMUserColumn52.key, GsonProtectorUtils.toJson(GsonUtil.LIZJ(), iMUser.getMateRelation()));
                }
                hashSet.add(dBIMUserColumn52.key);
            }
            DBIMUserColumn dBIMUserColumn53 = DBIMUserColumn.COLUMN_MATE_ADD_PERMISSION;
            if (setLIZIZ.contains(dBIMUserColumn53.key) && iMUser.getMateAddPermission() != iMUser2.getMateAddPermission()) {
                contentValues.put(dBIMUserColumn53.key, Integer.valueOf(iMUser.getMateAddPermission()));
                hashSet.add(dBIMUserColumn53.key);
            }
        }
        DBIMUserColumn dBIMUserColumn54 = DBIMUserColumn.COLUMN_BLESS_END_TIME_TYPE;
        if (setLIZIZ.contains(dBIMUserColumn54.key) && iMUser.getBlessEndTime() != iMUser2.getBlessEndTime()) {
            contentValues.put(dBIMUserColumn54.key, Long.valueOf(iMUser.getBlessEndTime()));
            hashSet.add(dBIMUserColumn54.key);
        }
        return new Pair(contentValues, hashSet);
    }

    public static String LJIIIZ() {
        new StringBuilder();
        return O.C(DBIMUserColumn.COLUMN_FOLLOW_STATUS.key, " == 2");
    }

    public static String LJIIJ() {
        new StringBuilder();
        return O.C(DBIMUserColumn.COLUMN_FOLLOW_STATUS.key, " == 1");
    }

    public static String LJIIJJI() {
        new StringBuilder();
        return O.C(DBIMUserColumn.COLUMN_FOLLOW_STATUS.key, " != 0");
    }

    public static C194974119t LJIILLIIL() {
        if (LIZ == null) {
            synchronized (C194974119t.class) {
                if (LIZ == null) {
                    LIZ = new C194974119t();
                }
            }
        }
        return LIZ;
    }

    public static String LJIIIIZZ() {
        StringBuilder sb = new StringBuilder("create table if not exists SIMPLE_USER (");
        for (DBIMUserColumn dBIMUserColumn : DBIMUserColumn.values()) {
            sb.append(dBIMUserColumn.key);
            sb.append(" ");
            sb.append(dBIMUserColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }

    public static boolean LJIJJ(String str) {
        if (str != null && !str.isEmpty() && !str.equals("0") && !str.equals(GeckoXAdapter.INVALID_BUCKET_ID)) {
            return true;
        }
        return false;
    }

    public static void LJFF(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        C20446214sj c20446214sjLIZLLL = C20446214sj.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete from SIMPLE_USER where ");
        sb.append(DBIMUserColumn.COLUMN_UID.key);
        sb.append(" = '");
        sb.append(uid);
        sb.append("'");
        c20446214sjLIZLLL.LIZJ(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullParameter(uid, "uid");
        C20446214sj c20446214sjLIZLLL2 = C20446214sj.LIZLLL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DELETE FROM fts_contact_index_table WHERE rowid=");
        sb2.append(uid);
        c20446214sjLIZLLL2.LIZJ(StringBuilderCache.release(sb2));
        C1754270vdu.LJFF().LJJJJJ();
    }

    public static IMUser LJIILJJIL(String str) {
        InterfaceC1729870v0Y interfaceC1729870v0YLJFF;
        try {
            interfaceC1729870v0YLJFF = C20446214sj.LIZLLL().LJFF(O.C("select * from SIMPLE_USER where ", DBIMUserColumn.COLUMN_UID.key, " = '", str, "'"));
        } catch (Exception e) {
            e = e;
            interfaceC1729870v0YLJFF = null;
        }
        if (interfaceC1729870v0YLJFF != null) {
            try {
                try {
                    CursorImpl cursorImpl = (CursorImpl) interfaceC1729870v0YLJFF;
                    if (cursorImpl.moveToNext().booleanValue()) {
                        IMUser iMUserLIZ = LIZ(interfaceC1729870v0YLJFF);
                        cursorImpl.close();
                        return iMUserLIZ;
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.imu", "gimusbuid", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            } finally {
                if (interfaceC1729870v0YLJFF != null) {
                    ((CursorImpl) interfaceC1729870v0YLJFF).close();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int LJIILIIL(String str) {
        UserRequestParam.Scene scene;
        boolean zLJFF;
        long jCurrentTimeMillis;
        boolean z;
        IMContactAdaptDataLayer.LIZ.getClass();
        int iIntValue = 0;
        if (IMContactAdaptDataLayer.LJIIJ()) {
            try {
                Integer num = (Integer) IMContactAdaptDataLayer.LJI(C381270EqQ.LIZ()).LIZ;
                if (num == null) {
                    return 0;
                }
                iIntValue = num.intValue();
                return iIntValue;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfricou", "java/lang/Exception", ProfileManager.VERSION);
                C0FS6.LIZLLL("getFriendsCount", e);
                return iIntValue;
            }
        }
        InterfaceC1729870v0Y interfaceC1729870v0YLJFF = null;
        if (((Boolean) ImContactDbSqlCostOptimizeExperiment.LIZ.getValue()).booleanValue()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            try {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("select count(*) from SIMPLE_USER where ");
                    sb.append(DBIMUserColumn.COLUMN_FOLLOW_STATUS.key);
                    sb.append(" == ");
                    sb.append(2);
                    String strRelease = StringBuilderCache.release(sb);
                    String strLIZ = C0FQE.LIZ();
                    if (!TextUtils.isEmpty(strLIZ)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append(" and ");
                        sb2.append(DBIMUserColumn.COLUMN_UID.key);
                        sb2.append(" != ");
                        sb2.append((Object) strLIZ);
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    interfaceC1729870v0YLJFF = C20446214sj.LIZLLL().LJFF(strRelease);
                    if (interfaceC1729870v0YLJFF != null) {
                        CursorImpl cursorImpl = (CursorImpl) interfaceC1729870v0YLJFF;
                        if (cursorImpl.moveToNext().booleanValue()) {
                            iIntValue = cursorImpl.getInt(0).intValue();
                            z = true;
                            try {
                                cursorImpl.close();
                            } catch (Exception e2) {
                                e = e2;
                            }
                            scene = UserRequestParam.Scene.DB;
                            zLJFF = C568800MCl.LJFF();
                            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        } else {
                            try {
                                ((CursorImpl) interfaceC1729870v0YLJFF).close();
                                z = false;
                            } catch (Exception e3) {
                                e = e3;
                                z = false;
                            }
                            scene = UserRequestParam.Scene.DB;
                            zLJFF = C568800MCl.LJFF();
                            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        }
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfricouv2", "java/lang/Exception", ProfileManager.VERSION);
                        scene = UserRequestParam.Scene.DB;
                        zLJFF = C568800MCl.LJFF();
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    } else {
                        z = false;
                        scene = UserRequestParam.Scene.DB;
                        zLJFF = C568800MCl.LJFF();
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    }
                } catch (Throwable th) {
                    if (interfaceC1729870v0YLJFF != null) {
                        try {
                            ((CursorImpl) interfaceC1729870v0YLJFF).close();
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfricouv2", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    C1848800y6N.LLIIIZ(false, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis2);
                    throw th;
                }
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfricouv2", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e5);
                if (interfaceC1729870v0YLJFF != null) {
                    try {
                        ((CursorImpl) interfaceC1729870v0YLJFF).close();
                    } catch (Exception e6) {
                        CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfricouv2", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                scene = UserRequestParam.Scene.DB;
                zLJFF = C568800MCl.LJFF();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                z = false;
            }
            C1848800y6N.LLIIIZ(z, str, scene, zLJFF, jCurrentTimeMillis);
            return iIntValue;
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        try {
            try {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("select * from SIMPLE_USER where ");
                sb3.append(DBIMUserColumn.COLUMN_FOLLOW_STATUS.key);
                sb3.append(" == ");
                sb3.append(2);
                String strRelease2 = StringBuilderCache.release(sb3);
                String strLIZ2 = C0FQE.LIZ();
                if (!TextUtils.isEmpty(strLIZ2)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease2);
                    sb4.append(" and ");
                    sb4.append(DBIMUserColumn.COLUMN_UID.key);
                    sb4.append(" != '");
                    sb4.append((Object) strLIZ2);
                    sb4.append("'");
                    strRelease2 = StringBuilderCache.release(sb4);
                }
                interfaceC1729870v0YLJFF = C20446214sj.LIZLLL().LJFF(strRelease2);
                if (interfaceC1729870v0YLJFF != null) {
                    CursorImpl cursorImpl2 = (CursorImpl) interfaceC1729870v0YLJFF;
                    iIntValue = cursorImpl2.LIZ().intValue();
                    try {
                        cursorImpl2.close();
                    } catch (Exception e7) {
                        CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfricou", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C1848800y6N.LLIIIZ(true, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis3);
                    return iIntValue;
                }
            } catch (Exception e8) {
                CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfricou", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e8);
                if (interfaceC1729870v0YLJFF != null) {
                    try {
                        ((CursorImpl) interfaceC1729870v0YLJFF).close();
                    } catch (Exception e9) {
                        CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfricou", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            C1848800y6N.LLIIIZ(false, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis3);
            return iIntValue;
        } catch (Throwable th2) {
            if (interfaceC1729870v0YLJFF != null) {
                try {
                    ((CursorImpl) interfaceC1729870v0YLJFF).close();
                } catch (Exception e10) {
                    CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfricou", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            C1848800y6N.LLIIIZ(false, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis3);
            throw th2;
        }
    }

    public static ContentValues LIZJ(IMUser iMUser) {
        String roleTag;
        String accountCertInfo;
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBIMUserColumn.COLUMN_UID.key, iMUser.getUid());
        contentValues.put(DBIMUserColumn.COLUMN_SEC_UID.key, iMUser.getSecUid());
        contentValues.put(DBIMUserColumn.COLUMN_NICK_NAME.key, iMUser.getNickName());
        contentValues.put(DBIMUserColumn.COLUMN_SIGNATURE.key, iMUser.getSignature());
        contentValues.put(DBIMUserColumn.COLUMN_AVATAR_THUMB.key, iMUser.getAvatarStr());
        contentValues.put(DBIMUserColumn.COLUMN_FOLLOW_STATUS.key, Integer.valueOf(iMUser.getFollowStatus()));
        contentValues.put(DBIMUserColumn.COLUMN_UNIQUE_ID.key, iMUser.getUniqueId());
        contentValues.put(DBIMUserColumn.COLUMN_WEIBO_VERIFY.key, iMUser.getWeiboVerify());
        contentValues.put(DBIMUserColumn.COLUMN_CUSTOM_VERIFY.key, iMUser.getCustomVerify());
        contentValues.put(DBIMUserColumn.COLUMN_ENTERPRISE_VERIFY_REASON.key, iMUser.getEnterpriseVerifyReason());
        contentValues.put(DBIMUserColumn.COLUMN_VERIFICATION_TYPE.key, Integer.valueOf(iMUser.getVerificationType()));
        contentValues.put(DBIMUserColumn.COLUMN_REMARK_NAME.key, UExKt.LIZJ(iMUser));
        contentValues.put(DBIMUserColumn.COLUMN_SORT_WEIGHT.key, iMUser.getSortWeight());
        contentValues.put(DBIMUserColumn.COLUMN_INITIAL_LETTER.key, iMUser.getInitialLetter());
        contentValues.put(DBIMUserColumn.COLUMN_SHORT_ID.key, iMUser.getShortId());
        contentValues.put(DBIMUserColumn.COLUMN_REMARK_PINYIN.key, iMUser.getRemarkPinyin());
        contentValues.put(DBIMUserColumn.COLUMN_REMARK_INITIAL.key, iMUser.getRemarkInitial());
        contentValues.put(DBIMUserColumn.COLUMN_NICK_NAME_PINYIN.key, iMUser.getNickNamePinyin());
        contentValues.put(DBIMUserColumn.COLUMN_NICK_NAME_INITIAL.key, iMUser.getNickNameInitial());
        contentValues.put(DBIMUserColumn.COLUMN_COMMERCE_USER_LEVEL.key, Integer.valueOf(iMUser.getCommerceUserLevel()));
        contentValues.put(DBIMUserColumn.COLUMN_CONTACT_NAME.key, iMUser.getContactName());
        contentValues.put(DBIMUserColumn.COLUMN_CONTACT_NAME_PINYIN.key, iMUser.getContactNamePinyin());
        contentValues.put(DBIMUserColumn.COLUMN_CONTACT_NAME_INITIAL.key, iMUser.getContactNameInitial());
        contentValues.put(DBIMUserColumn.COLUMN_USER_SHARE_STATUS.key, Integer.valueOf(iMUser.getShareStatus()));
        contentValues.put(DBIMUserColumn.COLUMN_USER_BLOCK_STATUS.key, Integer.valueOf(iMUser.isBlock() ? 1 : 0));
        contentValues.put(DBIMUserColumn.COLUMN_USER_BLOCKED_STATUS.key, Integer.valueOf(iMUser.isBlocked() ? 1 : 0));
        contentValues.put(DBIMUserColumn.COLUMN_USER_LOCAL_CREATE_TIME.key, Long.valueOf(iMUser.getLocalCreateDataTime()));
        contentValues.put(DBIMUserColumn.COLUMN_IS_ENTERPRISE.key, Integer.valueOf(iMUser.isEnterprise() ? 1 : 0));
        contentValues.put(DBIMUserColumn.COLUMN_NEED_BUILD_FTS_INDEX.key, Integer.valueOf(iMUser.getNeedBuildFtsIndex()));
        contentValues.put(DBIMUserColumn.COLUMN_FOLLOWER_STATUS.key, Integer.valueOf(iMUser.getFollowerStatus()));
        contentValues.put(DBIMUserColumn.COLUMN_CONSULT_NICK_NAME.key, iMUser.getConsultName());
        contentValues.put(DBIMUserColumn.COLUMN_CONSULT_AVATAR_THUMB.key, iMUser.getConsultAvatarStr());
        contentValues.put(DBIMUserColumn.COLUMN_USER_NOT_SEE.key, Integer.valueOf(iMUser.getUserNotSee()));
        contentValues.put(DBIMUserColumn.COLUMN_USER_AVATAR_SMALL.key, iMUser.getAvatarSmallStr());
        if (!TextUtils.isEmpty(iMUser.getUserLabelInfo()) && iMUser.getLastUpdateUserLabelInfoTime() > 0) {
            contentValues.put(DBIMUserColumn.COLUMN_USER_LABEL_INFO.key, iMUser.getUserLabelInfo());
            contentValues.put(DBIMUserColumn.COLUMN_USER_LABEL_LAST_UPDATE_TIME.key, Long.valueOf(iMUser.getLastUpdateUserLabelInfoTime()));
        }
        contentValues.put(DBIMUserColumn.COLUMN_USER_IMAGE_EXEMPT.key, Integer.valueOf(iMUser.isImageExempt() ? 1 : 0));
        contentValues.put(DBIMUserColumn.COLUMN_USER_AI_DOUBLE_MAIN.key, Integer.valueOf(iMUser.isAiDoubleMain() ? 1 : 0));
        String str = DBIMUserColumn.COLUMN_USER_ROLE_TAG.key;
        if (TextUtils.isEmpty(iMUser.getRoleTag())) {
            roleTag = "";
        } else {
            roleTag = iMUser.getRoleTag();
        }
        contentValues.put(str, roleTag);
        contentValues.put(DBIMUserColumn.COLUMN_USER_GENDER.key, Integer.valueOf(iMUser.getGender()));
        String str2 = DBIMUserColumn.COLUMN_USER_ACCOUNT_CERT_INFO.key;
        if (TextUtils.isEmpty(iMUser.getAccountCertInfo())) {
            accountCertInfo = "";
        } else {
            accountCertInfo = iMUser.getAccountCertInfo();
        }
        contentValues.put(str2, accountCertInfo);
        contentValues.put(DBIMUserColumn.COLUMN_SOCIAL_RELATION_TYPE.key, Integer.valueOf(iMUser.getSocialRelationType()));
        contentValues.put(DBIMUserColumn.COLUMN_SOCIAL_RELATION_SUB_TYPE.key, Integer.valueOf(iMUser.getSocialRelationSubType()));
        contentValues.put(DBIMUserColumn.COLUMN_AI_SINGLE_CHAT.key, Integer.valueOf(iMUser.getAiSingleChat()));
        if (iMUser.getRoleIds() == null) {
            contentValues.put(DBIMUserColumn.COLUMN_ROLE_ID_LIST.key, "");
        } else {
            GsonUtil.LIZ.getClass();
            contentValues.put(DBIMUserColumn.COLUMN_ROLE_ID_LIST.key, GsonProtectorUtils.toJson(GsonUtil.LIZJ(), iMUser.getRoleIds()));
        }
        if (iMUser.getUserPermissionStructList() != null) {
            GsonUtil.LIZ.getClass();
            contentValues.put(DBIMUserColumn.COLUMN_USER_PERMISSION.key, GsonProtectorUtils.toJson(GsonUtil.LIZJ(), iMUser.getUserPermissionStructList()));
        }
        contentValues.put(DBIMUserColumn.COLUMN_AI_DOUBLE_SEC_UID.key, iMUser.getAiDoubleSecUid());
        contentValues.put(DBIMUserColumn.COLUMN_AI_DOUBLE_ASCRIPTION_SEC_UID.key, iMUser.getAiDoubleAscriptionSecUid());
        contentValues.put(DBIMUserColumn.COLUMN_IM_IS_OVERSEA.key, Integer.valueOf(iMUser.isOverSeaUser()));
        if (iMUser.getMateRelation() != null) {
            GsonUtil.LIZ.getClass();
            contentValues.put(DBIMUserColumn.COLUMN_MATE_RELATION.key, GsonProtectorUtils.toJson(GsonUtil.LIZJ(), iMUser.getMateRelation()));
        }
        contentValues.put(DBIMUserColumn.COLUMN_MATE_ADD_PERMISSION.key, Integer.valueOf(iMUser.getMateAddPermission()));
        contentValues.put(DBIMUserColumn.COLUMN_BLESS_END_TIME_TYPE.key, Long.valueOf(iMUser.getBlessEndTime()));
        return contentValues;
    }

    public static IMUser LIZ(InterfaceC1729870v0Y interfaceC1729870v0Y) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        List<Long> list;
        List<? extends UserPermissionStruct> list2;
        IMUser iMUser = new IMUser();
        iMUser.setUid(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_UID.key).intValue()));
        iMUser.setSecUid(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_SEC_UID.key).intValue()));
        iMUser.setNickName(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_NICK_NAME.key).intValue()));
        iMUser.setSignature(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_SIGNATURE.key).intValue()));
        iMUser.setAvatarStr(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_AVATAR_THUMB.key).intValue()));
        iMUser.setFollowStatus(interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_FOLLOW_STATUS.key).intValue()).intValue());
        iMUser.setUniqueId(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_UNIQUE_ID.key).intValue()));
        iMUser.setWeiboVerify(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_WEIBO_VERIFY.key).intValue()));
        iMUser.setCustomVerify(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_CUSTOM_VERIFY.key).intValue()));
        iMUser.setEnterpriseVerifyReason(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_ENTERPRISE_VERIFY_REASON.key).intValue()));
        iMUser.setVerificationType(interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_VERIFICATION_TYPE.key).intValue()).intValue());
        iMUser.setRemarkName(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_REMARK_NAME.key).intValue()));
        iMUser.setSortWeight(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_SORT_WEIGHT.key).intValue()));
        iMUser.setInitialLetter(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_INITIAL_LETTER.key).intValue()));
        iMUser.setShortId(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_SHORT_ID.key).intValue()));
        iMUser.setRemarkPinyin(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_REMARK_PINYIN.key).intValue()));
        iMUser.setRemarkInitial(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_REMARK_INITIAL.key).intValue()));
        iMUser.setNickNamePinyin(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_NICK_NAME_PINYIN.key).intValue()));
        iMUser.setNickNameInitial(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_NICK_NAME_INITIAL.key).intValue()));
        iMUser.setCommerceUserLevel(interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_COMMERCE_USER_LEVEL.key).intValue()).intValue());
        iMUser.setContactName(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_CONTACT_NAME.key).intValue()));
        iMUser.setContactNamePinyin(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_CONTACT_NAME_PINYIN.key).intValue()));
        iMUser.setContactNameInitial(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_CONTACT_NAME_INITIAL.key).intValue()));
        iMUser.setShareStatus(interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_USER_SHARE_STATUS.key).intValue()).intValue());
        boolean z5 = false;
        if (interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_USER_BLOCK_STATUS.key).intValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        iMUser.setBlock(z);
        if (interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_USER_BLOCKED_STATUS.key).intValue()).intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        iMUser.setBlocked(z2);
        iMUser.setLocalCreateDataTime(interfaceC1729870v0Y.getLong(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_USER_LOCAL_CREATE_TIME.key).intValue()).longValue());
        if (interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_IS_ENTERPRISE.key).intValue()).intValue() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        iMUser.setEnterprise(z3);
        iMUser.setFollowerStatus(interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_FOLLOWER_STATUS.key).intValue()).intValue());
        iMUser.setNeedBuildFtsIndex(interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_NEED_BUILD_FTS_INDEX.key).intValue()).intValue());
        String string = interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_CONSULT_NICK_NAME.key).intValue());
        String string2 = interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_CONSULT_AVATAR_THUMB.key).intValue());
        if (!TextUtils.isEmpty(string) || !TextUtils.isEmpty(string2)) {
            WebcastSpInfo webcastSpInfo = new WebcastSpInfo();
            webcastSpInfo.setSpAvatarStr(string2);
            webcastSpInfo.setSpName(string);
            iMUser.setWebcastSpInfo(webcastSpInfo);
        }
        String string3 = interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_USER_LABEL_INFO.key).intValue());
        if (!TextUtils.isEmpty(string3)) {
            iMUser.setUserLabelInfo(string3);
            iMUser.setLastUpdateUserLabelInfoTime(interfaceC1729870v0Y.getLong(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_USER_LABEL_LAST_UPDATE_TIME.key).intValue()).longValue());
        }
        if (interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_USER_IMAGE_EXEMPT.key).intValue()).intValue() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        iMUser.setImageExempt(z4);
        if (interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_USER_AI_DOUBLE_MAIN.key).intValue()).intValue() == 1) {
            z5 = true;
        }
        iMUser.setAiDoubleMain(z5);
        iMUser.setRoleTag(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_USER_ROLE_TAG.key).intValue()));
        iMUser.setUserNotSee(interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_USER_NOT_SEE.key).intValue()).intValue());
        iMUser.setAvatarSmallStr(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_USER_AVATAR_SMALL.key).intValue()));
        iMUser.setGender(interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_USER_GENDER.key).intValue()).intValue());
        iMUser.setAccountCertInfo(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_USER_ACCOUNT_CERT_INFO.key).intValue()));
        iMUser.setSocialRelationType(interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_SOCIAL_RELATION_TYPE.key).intValue()).intValue());
        iMUser.setSocialRelationSubType(interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_SOCIAL_RELATION_SUB_TYPE.key).intValue()).intValue());
        iMUser.setAiSingleChat(interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_AI_SINGLE_CHAT.key).intValue()).intValue());
        String string4 = interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_ROLE_ID_LIST.key).intValue());
        MateRelationStructData mateRelationStructData = null;
        if (string4 != null && !string4.isEmpty()) {
            try {
                GsonUtil.LIZ.getClass();
                list = (List) GsonUtil.LIZJ().fromJson(string4, new TypeToken<List<Long>>() { // from class: X.08Ak
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.imu", "buimus", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            list = null;
        }
        iMUser.setRoleIds(list);
        String string5 = interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_USER_PERMISSION.key).intValue());
        if (string5 != null && !string5.isEmpty()) {
            try {
                GsonUtil.LIZ.getClass();
                list2 = (List) GsonUtil.LIZJ().fromJson(string5, new TypeToken<List<UserPermissionStruct>>() { // from class: X.0zyy
                }.getType());
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.sto1.da.imu", "buimus", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJ(e2);
            }
        } else {
            list2 = null;
        }
        iMUser.setUserPermissionStructList(list2);
        iMUser.setAiDoubleSecUid(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_AI_DOUBLE_SEC_UID.key).intValue()));
        iMUser.setAiDoubleAscriptionSecUid(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_AI_DOUBLE_ASCRIPTION_SEC_UID.key).intValue()));
        iMUser.setImActiveLevel(interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_IM_ACTIVE_LEVEL.key).intValue()).intValue());
        iMUser.setBotExtraInfoStr(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_IM_BOT_EXTRA_INFO.key).intValue()));
        iMUser.setOverSeaUser(interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_IM_IS_OVERSEA.key).intValue()).intValue());
        iMUser.setAiAliasNickName(interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_AI_ALIAS_NICK_NAME.key).intValue()));
        String string6 = interfaceC1729870v0Y.getString(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_MATE_RELATION.key).intValue());
        if (string6 != null && !string6.isEmpty()) {
            try {
                GsonUtil.LIZ.getClass();
                mateRelationStructData = (MateRelationStructData) GsonUtil.LIZJ().fromJson(string6, new TypeToken<MateRelationStructData>() { // from class: X.119v
                }.getType());
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.sto1.da.imu", "buimus", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJ(e3);
            }
        }
        iMUser.setMateRelation(mateRelationStructData);
        iMUser.setMateAddPermission(interfaceC1729870v0Y.getInt(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_MATE_ADD_PERMISSION.key).intValue()).intValue());
        iMUser.setBlessEndTime(interfaceC1729870v0Y.getLong(interfaceC1729870v0Y.getColumnIndex(DBIMUserColumn.COLUMN_BLESS_END_TIME_TYPE.key).intValue()).longValue());
        return iMUser;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x05b5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0277 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x05a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList LIZIZ(X.InterfaceC1729870v0Y r62) {
        /*
            Method dump skipped, instructions count: 1488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C194974119t.LIZIZ(X.0v0Y):java.util.ArrayList");
    }

    @Deprecated(message = "请使用IMContactAdaptDataLayer内部方法")
    public static List LJIJI(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        ArrayList arrayList = new ArrayList();
        InterfaceC1729870v0Y interfaceC1729870v0YLJFF = null;
        try {
            try {
                DBIMUserColumn dBIMUserColumn = DBIMUserColumn.COLUMN_UID;
                String str3 = dBIMUserColumn.key;
                DBIMUserColumn dBIMUserColumn2 = DBIMUserColumn.COLUMN_SEC_UID;
                interfaceC1729870v0YLJFF = C20446214sj.LIZLLL().LJFF(O.C("select ", str3, ',', dBIMUserColumn2.key, " from SIMPLE_USER where ", str2));
                if (interfaceC1729870v0YLJFF != null) {
                    CursorImpl cursorImpl = (CursorImpl) interfaceC1729870v0YLJFF;
                    int iIntValue = cursorImpl.getColumnIndex(dBIMUserColumn.key).intValue();
                    int iIntValue2 = cursorImpl.getColumnIndex(dBIMUserColumn2.key).intValue();
                    while (cursorImpl.moveToNext().booleanValue()) {
                        arrayList.add(new kotlin.Pair(cursorImpl.getString(iIntValue), cursorImpl.getString(iIntValue2)));
                    }
                    z = true;
                }
                if (interfaceC1729870v0YLJFF != null) {
                    ((CursorImpl) interfaceC1729870v0YLJFF).close();
                }
                C1848800y6N.LLIIIZ(z, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis);
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.imu", "quidandsecuid1wcon18", "java/lang/Exception", ProfileManager.VERSION);
                if (interfaceC1729870v0YLJFF != null) {
                    ((CursorImpl) interfaceC1729870v0YLJFF).close();
                }
                C1848800y6N.LLIIIZ(false, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis);
                return arrayList;
            }
        } catch (Throwable th) {
            if (interfaceC1729870v0YLJFF != null) {
                ((CursorImpl) interfaceC1729870v0YLJFF).close();
            }
            C1848800y6N.LLIIIZ(false, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int LJIIL(String str, boolean z) {
        UserRequestParam.Scene scene;
        boolean zLJFF;
        long jCurrentTimeMillis;
        boolean z2;
        IMContactAdaptDataLayer.LIZ.getClass();
        int iIntValue = 0;
        if (IMContactAdaptDataLayer.LJIIJ() && !z) {
            try {
                Integer num = (Integer) IMContactAdaptDataLayer.LJI(C381270EqQ.LIZIZ()).LIZ;
                if (num == null) {
                    return 0;
                }
                iIntValue = num.intValue();
                return iIntValue;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfol3andfricou", "java/lang/Exception", ProfileManager.VERSION);
                C0FS6.LIZLLL("getFollowingAndFriendsCount", e);
                return iIntValue;
            }
        }
        InterfaceC1729870v0Y interfaceC1729870v0YLJFF = null;
        if (((Boolean) ImContactDbSqlCostOptimizeExperiment.LIZ.getValue()).booleanValue()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            try {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("select count(*) from SIMPLE_USER where ");
                    sb.append(DBIMUserColumn.COLUMN_FOLLOW_STATUS.key);
                    sb.append(" != ");
                    sb.append(0);
                    interfaceC1729870v0YLJFF = C20446214sj.LIZLLL().LJFF(StringBuilderCache.release(sb));
                    if (interfaceC1729870v0YLJFF != null) {
                        CursorImpl cursorImpl = (CursorImpl) interfaceC1729870v0YLJFF;
                        if (cursorImpl.moveToNext().booleanValue()) {
                            iIntValue = cursorImpl.getInt(0).intValue();
                            z2 = true;
                            try {
                                cursorImpl.close();
                            } catch (Exception e2) {
                                e = e2;
                            }
                            scene = UserRequestParam.Scene.DB;
                            zLJFF = C568800MCl.LJFF();
                            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        } else {
                            try {
                                ((CursorImpl) interfaceC1729870v0YLJFF).close();
                                z2 = false;
                            } catch (Exception e3) {
                                e = e3;
                                z2 = false;
                            }
                            scene = UserRequestParam.Scene.DB;
                            zLJFF = C568800MCl.LJFF();
                            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        }
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfol3andfricouv2", "java/lang/Exception", ProfileManager.VERSION);
                        scene = UserRequestParam.Scene.DB;
                        zLJFF = C568800MCl.LJFF();
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    } else {
                        z2 = false;
                        scene = UserRequestParam.Scene.DB;
                        zLJFF = C568800MCl.LJFF();
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    }
                } catch (Throwable th) {
                    if (interfaceC1729870v0YLJFF != null) {
                        try {
                            ((CursorImpl) interfaceC1729870v0YLJFF).close();
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfol3andfricouv2", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    C1848800y6N.LLIIIZ(false, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis2);
                    throw th;
                }
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfol3andfricouv2", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e5);
                if (interfaceC1729870v0YLJFF != null) {
                    try {
                        ((CursorImpl) interfaceC1729870v0YLJFF).close();
                    } catch (Exception e6) {
                        CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfol3andfricouv2", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                scene = UserRequestParam.Scene.DB;
                zLJFF = C568800MCl.LJFF();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                z2 = false;
            }
            C1848800y6N.LLIIIZ(z2, str, scene, zLJFF, jCurrentTimeMillis);
            return iIntValue;
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        try {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select * from SIMPLE_USER where ");
                sb2.append(DBIMUserColumn.COLUMN_FOLLOW_STATUS.key);
                sb2.append(" != ");
                sb2.append(0);
                interfaceC1729870v0YLJFF = C20446214sj.LIZLLL().LJFF(StringBuilderCache.release(sb2));
                if (interfaceC1729870v0YLJFF != null) {
                    CursorImpl cursorImpl2 = (CursorImpl) interfaceC1729870v0YLJFF;
                    int iIntValue2 = cursorImpl2.LIZ().intValue();
                    try {
                        cursorImpl2.close();
                    } catch (Exception e7) {
                        CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfol3andfricou", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C1848800y6N.LLIIIZ(true, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis3);
                    return iIntValue2;
                }
            } catch (Throwable th2) {
                if (interfaceC1729870v0YLJFF != null) {
                    try {
                        ((CursorImpl) interfaceC1729870v0YLJFF).close();
                    } catch (Exception e8) {
                        CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfol3andfricou", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                C1848800y6N.LLIIIZ(false, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis3);
                throw th2;
            }
        } catch (Exception e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfol3andfricou", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e9);
            if (interfaceC1729870v0YLJFF != null) {
                try {
                    ((CursorImpl) interfaceC1729870v0YLJFF).close();
                } catch (Exception e10) {
                    CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.i.sd.sto1.da.imu", "gfol3andfricou", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        C1848800y6N.LLIIIZ(false, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis3);
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJIIZILJ(String str, boolean z) {
        IMContactAdaptDataLayer.LIZ.getClass();
        boolean z2 = false;
        if (IMContactAdaptDataLayer.LJIIJ() && !z) {
            try {
                Integer num = (Integer) IMContactAdaptDataLayer.LJFF().LIZ;
                if (num != null) {
                    if (num.intValue() > 0) {
                        return false;
                    }
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.imu", "isemp", "java/lang/Exception", ProfileManager.VERSION);
                C0FS6.LIZLLL("isEmpty", e);
                return true;
            }
        }
        InterfaceC1729870v0Y interfaceC1729870v0YLJFF = null;
        if (((Boolean) ImContactDbSqlCostOptimizeExperiment.LIZ.getValue()).booleanValue()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                try {
                    interfaceC1729870v0YLJFF = C20446214sj.LIZLLL().LJFF("select count(*) from SIMPLE_USER");
                    if (interfaceC1729870v0YLJFF != null) {
                        CursorImpl cursorImpl = (CursorImpl) interfaceC1729870v0YLJFF;
                        if (cursorImpl.moveToNext().booleanValue()) {
                            if (cursorImpl.getInt(0).intValue() == 0) {
                                z2 = true;
                            }
                            cursorImpl.close();
                            C1848800y6N.LLIIIZ(true, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis);
                            return z2;
                        }
                        ((CursorImpl) interfaceC1729870v0YLJFF).close();
                    }
                    C1848800y6N.LLIIIZ(false, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis);
                    return true;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.sto1.da.imu", "isempv2", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isEmpty ");
                    sb.append(e2);
                    IMLog.e("IMUserDao", StringBuilderCache.release(sb));
                    if (interfaceC1729870v0YLJFF != null) {
                        ((CursorImpl) interfaceC1729870v0YLJFF).close();
                    }
                    C1848800y6N.LLIIIZ(false, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis);
                    return true;
                }
            } catch (Throwable th) {
                if (interfaceC1729870v0YLJFF != null) {
                    ((CursorImpl) interfaceC1729870v0YLJFF).close();
                }
                C1848800y6N.LLIIIZ(false, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis);
                throw th;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            try {
                interfaceC1729870v0YLJFF = C20446214sj.LIZLLL().LJFF("select * from SIMPLE_USER");
                if (interfaceC1729870v0YLJFF != null) {
                    CursorImpl cursorImpl2 = (CursorImpl) interfaceC1729870v0YLJFF;
                    if (cursorImpl2.LIZ().intValue() == 0) {
                        z2 = true;
                    }
                    cursorImpl2.close();
                    C1848800y6N.LLIIIZ(true, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis2);
                    return z2;
                }
                C1848800y6N.LLIIIZ(false, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis2);
                return true;
            } catch (Throwable th2) {
                if (interfaceC1729870v0YLJFF != null) {
                    ((CursorImpl) interfaceC1729870v0YLJFF).close();
                }
                C1848800y6N.LLIIIZ(false, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis2);
                throw th2;
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.sto1.da.imu", "isemp", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isEmpty ");
            sb2.append(e3);
            IMLog.e("IMUserDao", StringBuilderCache.release(sb2));
            if (interfaceC1729870v0YLJFF != null) {
                ((CursorImpl) interfaceC1729870v0YLJFF).close();
            }
            C1848800y6N.LLIIIZ(false, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis2);
            return true;
        }
    }

    public static ContentValues LIZLLL(IMUser iMUser, String str) {
        String accountCertInfo;
        String roleTag;
        Set<String> setLIZIZ = C194975119u.LIZIZ(str);
        ContentValues contentValues = new ContentValues();
        DBIMUserColumn dBIMUserColumn = DBIMUserColumn.COLUMN_UID;
        if (setLIZIZ.contains(dBIMUserColumn.key)) {
            contentValues.put(dBIMUserColumn.key, iMUser.getUid());
        }
        DBIMUserColumn dBIMUserColumn2 = DBIMUserColumn.COLUMN_SEC_UID;
        if (setLIZIZ.contains(dBIMUserColumn2.key)) {
            contentValues.put(dBIMUserColumn2.key, iMUser.getSecUid());
        }
        DBIMUserColumn dBIMUserColumn3 = DBIMUserColumn.COLUMN_NICK_NAME;
        if (setLIZIZ.contains(dBIMUserColumn3.key)) {
            contentValues.put(dBIMUserColumn3.key, iMUser.getNickName());
        }
        DBIMUserColumn dBIMUserColumn4 = DBIMUserColumn.COLUMN_SIGNATURE;
        if (setLIZIZ.contains(dBIMUserColumn4.key)) {
            contentValues.put(dBIMUserColumn4.key, iMUser.getSignature());
        }
        DBIMUserColumn dBIMUserColumn5 = DBIMUserColumn.COLUMN_AVATAR_THUMB;
        if (setLIZIZ.contains(dBIMUserColumn5.key)) {
            contentValues.put(dBIMUserColumn5.key, iMUser.getAvatarStr());
        }
        DBIMUserColumn dBIMUserColumn6 = DBIMUserColumn.COLUMN_FOLLOW_STATUS;
        if (setLIZIZ.contains(dBIMUserColumn6.key)) {
            contentValues.put(dBIMUserColumn6.key, Integer.valueOf(iMUser.getFollowStatus()));
        }
        DBIMUserColumn dBIMUserColumn7 = DBIMUserColumn.COLUMN_UNIQUE_ID;
        if (setLIZIZ.contains(dBIMUserColumn7.key)) {
            contentValues.put(dBIMUserColumn7.key, iMUser.getUniqueId());
        }
        DBIMUserColumn dBIMUserColumn8 = DBIMUserColumn.COLUMN_WEIBO_VERIFY;
        if (setLIZIZ.contains(dBIMUserColumn8.key)) {
            contentValues.put(dBIMUserColumn8.key, iMUser.getWeiboVerify());
        }
        DBIMUserColumn dBIMUserColumn9 = DBIMUserColumn.COLUMN_CUSTOM_VERIFY;
        if (setLIZIZ.contains(dBIMUserColumn9.key)) {
            contentValues.put(dBIMUserColumn9.key, iMUser.getCustomVerify());
        }
        DBIMUserColumn dBIMUserColumn10 = DBIMUserColumn.COLUMN_ENTERPRISE_VERIFY_REASON;
        if (setLIZIZ.contains(dBIMUserColumn10.key)) {
            contentValues.put(dBIMUserColumn10.key, iMUser.getEnterpriseVerifyReason());
        }
        DBIMUserColumn dBIMUserColumn11 = DBIMUserColumn.COLUMN_VERIFICATION_TYPE;
        if (setLIZIZ.contains(dBIMUserColumn11.key)) {
            contentValues.put(dBIMUserColumn11.key, Integer.valueOf(iMUser.getVerificationType()));
        }
        DBIMUserColumn dBIMUserColumn12 = DBIMUserColumn.COLUMN_REMARK_NAME;
        if (setLIZIZ.contains(dBIMUserColumn12.key)) {
            contentValues.put(dBIMUserColumn12.key, UExKt.LIZJ(iMUser));
        }
        DBIMUserColumn dBIMUserColumn13 = DBIMUserColumn.COLUMN_SORT_WEIGHT;
        if (setLIZIZ.contains(dBIMUserColumn13.key)) {
            contentValues.put(dBIMUserColumn13.key, iMUser.getSortWeight());
        }
        DBIMUserColumn dBIMUserColumn14 = DBIMUserColumn.COLUMN_INITIAL_LETTER;
        if (setLIZIZ.contains(dBIMUserColumn14.key)) {
            contentValues.put(dBIMUserColumn14.key, iMUser.getInitialLetter());
        }
        DBIMUserColumn dBIMUserColumn15 = DBIMUserColumn.COLUMN_SHORT_ID;
        if (setLIZIZ.contains(dBIMUserColumn15.key)) {
            contentValues.put(dBIMUserColumn15.key, iMUser.getShortId());
        }
        DBIMUserColumn dBIMUserColumn16 = DBIMUserColumn.COLUMN_REMARK_PINYIN;
        if (setLIZIZ.contains(dBIMUserColumn16.key)) {
            contentValues.put(dBIMUserColumn16.key, iMUser.getRemarkPinyin());
        }
        DBIMUserColumn dBIMUserColumn17 = DBIMUserColumn.COLUMN_REMARK_INITIAL;
        if (setLIZIZ.contains(dBIMUserColumn17.key)) {
            contentValues.put(dBIMUserColumn17.key, iMUser.getRemarkInitial());
        }
        DBIMUserColumn dBIMUserColumn18 = DBIMUserColumn.COLUMN_NICK_NAME_PINYIN;
        if (setLIZIZ.contains(dBIMUserColumn18.key)) {
            contentValues.put(dBIMUserColumn18.key, iMUser.getNickNamePinyin());
        }
        DBIMUserColumn dBIMUserColumn19 = DBIMUserColumn.COLUMN_NICK_NAME_INITIAL;
        if (setLIZIZ.contains(dBIMUserColumn19.key)) {
            contentValues.put(dBIMUserColumn19.key, iMUser.getNickNameInitial());
        }
        DBIMUserColumn dBIMUserColumn20 = DBIMUserColumn.COLUMN_COMMERCE_USER_LEVEL;
        if (setLIZIZ.contains(dBIMUserColumn20.key)) {
            contentValues.put(dBIMUserColumn20.key, Integer.valueOf(iMUser.getCommerceUserLevel()));
        }
        DBIMUserColumn dBIMUserColumn21 = DBIMUserColumn.COLUMN_CONTACT_NAME;
        if (setLIZIZ.contains(dBIMUserColumn21.key)) {
            contentValues.put(dBIMUserColumn21.key, iMUser.getContactName());
        }
        DBIMUserColumn dBIMUserColumn22 = DBIMUserColumn.COLUMN_CONTACT_NAME_PINYIN;
        if (setLIZIZ.contains(dBIMUserColumn22.key)) {
            contentValues.put(dBIMUserColumn22.key, iMUser.getContactNamePinyin());
        }
        DBIMUserColumn dBIMUserColumn23 = DBIMUserColumn.COLUMN_CONTACT_NAME_INITIAL;
        if (setLIZIZ.contains(dBIMUserColumn23.key)) {
            contentValues.put(dBIMUserColumn23.key, iMUser.getContactNameInitial());
        }
        DBIMUserColumn dBIMUserColumn24 = DBIMUserColumn.COLUMN_USER_SHARE_STATUS;
        if (setLIZIZ.contains(dBIMUserColumn24.key)) {
            contentValues.put(dBIMUserColumn24.key, Integer.valueOf(iMUser.getShareStatus()));
        }
        DBIMUserColumn dBIMUserColumn25 = DBIMUserColumn.COLUMN_USER_BLOCK_STATUS;
        if (setLIZIZ.contains(dBIMUserColumn25.key)) {
            contentValues.put(dBIMUserColumn25.key, Integer.valueOf(iMUser.isBlock() ? 1 : 0));
        }
        DBIMUserColumn dBIMUserColumn26 = DBIMUserColumn.COLUMN_USER_BLOCKED_STATUS;
        if (setLIZIZ.contains(dBIMUserColumn26.key)) {
            contentValues.put(dBIMUserColumn26.key, Integer.valueOf(iMUser.isBlocked() ? 1 : 0));
        }
        DBIMUserColumn dBIMUserColumn27 = DBIMUserColumn.COLUMN_USER_LOCAL_CREATE_TIME;
        if (setLIZIZ.contains(dBIMUserColumn27.key)) {
            contentValues.put(dBIMUserColumn27.key, Long.valueOf(iMUser.getLocalCreateDataTime()));
        }
        DBIMUserColumn dBIMUserColumn28 = DBIMUserColumn.COLUMN_IS_ENTERPRISE;
        if (setLIZIZ.contains(dBIMUserColumn28.key)) {
            contentValues.put(dBIMUserColumn28.key, Integer.valueOf(iMUser.isEnterprise() ? 1 : 0));
        }
        DBIMUserColumn dBIMUserColumn29 = DBIMUserColumn.COLUMN_NEED_BUILD_FTS_INDEX;
        if (setLIZIZ.contains(dBIMUserColumn29.key)) {
            contentValues.put(dBIMUserColumn29.key, Integer.valueOf(iMUser.getNeedBuildFtsIndex()));
        }
        DBIMUserColumn dBIMUserColumn30 = DBIMUserColumn.COLUMN_FOLLOWER_STATUS;
        if (setLIZIZ.contains(dBIMUserColumn30.key)) {
            contentValues.put(dBIMUserColumn30.key, Integer.valueOf(iMUser.getFollowerStatus()));
        }
        DBIMUserColumn dBIMUserColumn31 = DBIMUserColumn.COLUMN_CONSULT_NICK_NAME;
        if (setLIZIZ.contains(dBIMUserColumn31.key)) {
            contentValues.put(dBIMUserColumn31.key, iMUser.getConsultName());
        }
        DBIMUserColumn dBIMUserColumn32 = DBIMUserColumn.COLUMN_CONSULT_AVATAR_THUMB;
        if (setLIZIZ.contains(dBIMUserColumn32.key)) {
            contentValues.put(dBIMUserColumn32.key, iMUser.getConsultAvatarStr());
        }
        DBIMUserColumn dBIMUserColumn33 = DBIMUserColumn.COLUMN_USER_NOT_SEE;
        if (setLIZIZ.contains(dBIMUserColumn33.key)) {
            contentValues.put(dBIMUserColumn33.key, Integer.valueOf(iMUser.getUserNotSee()));
        }
        DBIMUserColumn dBIMUserColumn34 = DBIMUserColumn.COLUMN_USER_AVATAR_SMALL;
        if (setLIZIZ.contains(dBIMUserColumn34.key)) {
            contentValues.put(dBIMUserColumn34.key, iMUser.getAvatarSmallStr());
        }
        DBIMUserColumn dBIMUserColumn35 = DBIMUserColumn.COLUMN_USER_LABEL_INFO;
        if (setLIZIZ.contains(dBIMUserColumn35.key) && !TextUtils.isEmpty(iMUser.getUserLabelInfo()) && iMUser.getLastUpdateUserLabelInfoTime() > 0) {
            contentValues.put(dBIMUserColumn35.key, iMUser.getUserLabelInfo());
            contentValues.put(DBIMUserColumn.COLUMN_USER_LABEL_LAST_UPDATE_TIME.key, Long.valueOf(iMUser.getLastUpdateUserLabelInfoTime()));
        }
        DBIMUserColumn dBIMUserColumn36 = DBIMUserColumn.COLUMN_USER_IMAGE_EXEMPT;
        if (setLIZIZ.contains(dBIMUserColumn36.key)) {
            contentValues.put(dBIMUserColumn36.key, Integer.valueOf(iMUser.isImageExempt() ? 1 : 0));
        }
        DBIMUserColumn dBIMUserColumn37 = DBIMUserColumn.COLUMN_USER_AI_DOUBLE_MAIN;
        if (setLIZIZ.contains(dBIMUserColumn37.key)) {
            contentValues.put(dBIMUserColumn37.key, Integer.valueOf(iMUser.isAiDoubleMain() ? 1 : 0));
        }
        DBIMUserColumn dBIMUserColumn38 = DBIMUserColumn.COLUMN_USER_ROLE_TAG;
        if (setLIZIZ.contains(dBIMUserColumn38.key)) {
            String str2 = dBIMUserColumn38.key;
            if (TextUtils.isEmpty(iMUser.getRoleTag())) {
                roleTag = "";
            } else {
                roleTag = iMUser.getRoleTag();
            }
            contentValues.put(str2, roleTag);
        }
        DBIMUserColumn dBIMUserColumn39 = DBIMUserColumn.COLUMN_USER_GENDER;
        if (setLIZIZ.contains(dBIMUserColumn39.key)) {
            contentValues.put(dBIMUserColumn39.key, Integer.valueOf(iMUser.getGender()));
        }
        DBIMUserColumn dBIMUserColumn40 = DBIMUserColumn.COLUMN_USER_ACCOUNT_CERT_INFO;
        if (setLIZIZ.contains(dBIMUserColumn40.key)) {
            String str3 = dBIMUserColumn40.key;
            if (TextUtils.isEmpty(iMUser.getAccountCertInfo())) {
                accountCertInfo = "";
            } else {
                accountCertInfo = iMUser.getAccountCertInfo();
            }
            contentValues.put(str3, accountCertInfo);
        }
        DBIMUserColumn dBIMUserColumn41 = DBIMUserColumn.COLUMN_SOCIAL_RELATION_TYPE;
        if (setLIZIZ.contains(dBIMUserColumn41.key)) {
            contentValues.put(dBIMUserColumn41.key, Integer.valueOf(iMUser.getSocialRelationType()));
        }
        DBIMUserColumn dBIMUserColumn42 = DBIMUserColumn.COLUMN_SOCIAL_RELATION_SUB_TYPE;
        if (setLIZIZ.contains(dBIMUserColumn42.key)) {
            contentValues.put(dBIMUserColumn42.key, Integer.valueOf(iMUser.getSocialRelationSubType()));
        }
        DBIMUserColumn dBIMUserColumn43 = DBIMUserColumn.COLUMN_AI_SINGLE_CHAT;
        if (setLIZIZ.contains(dBIMUserColumn43.key)) {
            contentValues.put(dBIMUserColumn43.key, Integer.valueOf(iMUser.getAiSingleChat()));
        }
        DBIMUserColumn dBIMUserColumn44 = DBIMUserColumn.COLUMN_ROLE_ID_LIST;
        if (setLIZIZ.contains(dBIMUserColumn44.key)) {
            if (iMUser.getRoleIds() == null) {
                contentValues.put(dBIMUserColumn44.key, "");
            } else {
                GsonUtil.LIZ.getClass();
                contentValues.put(dBIMUserColumn44.key, GsonProtectorUtils.toJson(GsonUtil.LIZJ(), iMUser.getRoleIds()));
            }
        }
        DBIMUserColumn dBIMUserColumn45 = DBIMUserColumn.COLUMN_USER_PERMISSION;
        if (setLIZIZ.contains(dBIMUserColumn45.key) && iMUser.getUserPermissionStructList() != null) {
            GsonUtil.LIZ.getClass();
            contentValues.put(dBIMUserColumn45.key, GsonProtectorUtils.toJson(GsonUtil.LIZJ(), iMUser.getUserPermissionStructList()));
        }
        DBIMUserColumn dBIMUserColumn46 = DBIMUserColumn.COLUMN_AI_DOUBLE_SEC_UID;
        if (setLIZIZ.contains(dBIMUserColumn46.key)) {
            contentValues.put(dBIMUserColumn46.key, iMUser.getAiDoubleSecUid());
        }
        DBIMUserColumn dBIMUserColumn47 = DBIMUserColumn.COLUMN_AI_DOUBLE_ASCRIPTION_SEC_UID;
        if (setLIZIZ.contains(dBIMUserColumn47.key)) {
            contentValues.put(dBIMUserColumn47.key, iMUser.getAiDoubleAscriptionSecUid());
        }
        DBIMUserColumn dBIMUserColumn48 = DBIMUserColumn.COLUMN_IM_ACTIVE_LEVEL;
        if (setLIZIZ.contains(dBIMUserColumn48.key)) {
            contentValues.put(dBIMUserColumn48.key, Integer.valueOf(iMUser.getImActiveLevel()));
        }
        DBIMUserColumn dBIMUserColumn49 = DBIMUserColumn.COLUMN_IM_BOT_EXTRA_INFO;
        if (setLIZIZ.contains(dBIMUserColumn49.key)) {
            contentValues.put(dBIMUserColumn49.key, iMUser.getBotExtraInfoStr());
        }
        DBIMUserColumn dBIMUserColumn50 = DBIMUserColumn.COLUMN_IM_IS_OVERSEA;
        if (setLIZIZ.contains(dBIMUserColumn50.key)) {
            contentValues.put(dBIMUserColumn50.key, Integer.valueOf(iMUser.isOverSeaUser()));
        }
        DBIMUserColumn dBIMUserColumn51 = DBIMUserColumn.COLUMN_AI_ALIAS_NICK_NAME;
        if (setLIZIZ.contains(dBIMUserColumn51.key)) {
            contentValues.put(dBIMUserColumn51.key, iMUser.getAiAliasNickName());
        }
        if (iMUser.getMateStatusError() == 0) {
            DBIMUserColumn dBIMUserColumn52 = DBIMUserColumn.COLUMN_MATE_RELATION;
            if (setLIZIZ.contains(dBIMUserColumn52.key) && iMUser.getMateRelation() != null) {
                GsonUtil.LIZ.getClass();
                contentValues.put(dBIMUserColumn52.key, GsonProtectorUtils.toJson(GsonUtil.LIZJ(), iMUser.getMateRelation()));
            }
            DBIMUserColumn dBIMUserColumn53 = DBIMUserColumn.COLUMN_MATE_ADD_PERMISSION;
            if (setLIZIZ.contains(dBIMUserColumn53.key)) {
                contentValues.put(dBIMUserColumn53.key, Integer.valueOf(iMUser.getMateAddPermission()));
            }
        }
        DBIMUserColumn dBIMUserColumn54 = DBIMUserColumn.COLUMN_BLESS_END_TIME_TYPE;
        if (setLIZIZ.contains(dBIMUserColumn54.key)) {
            contentValues.put(dBIMUserColumn54.key, Long.valueOf(iMUser.getBlessEndTime()));
        }
        return contentValues;
    }

    public static List LJII(String str, List list, List list2) {
        ArrayList arrayList = new ArrayList();
        if ((list == null || list.isEmpty()) && (list2 == null || list2.isEmpty())) {
            return arrayList;
        }
        IMContactAdaptDataLayer.LIZ.getClass();
        InterfaceC1729870v0Y interfaceC1729870v0YLJFF = null;
        try {
            if (IMContactAdaptDataLayer.LJIIJ()) {
                try {
                    List listLIZ = C0G0D.LIZ(list);
                    List listLIZ2 = C0G0D.LIZ(list2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("findWithUidsOrSecUids-");
                    sb.append(str);
                    List list3 = (List) IMContactAdaptDataLayer.LJIIL(C380920Epr.LIZ(listLIZ, null, StringBuilderCache.release(sb), listLIZ2)).LIZ;
                    if (list3 == null) {
                        return new ArrayList();
                    }
                    return list3;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.imu", "finwuid1orsecuid1", "java/lang/Exception", ProfileManager.VERSION);
                    C0FS6.LIZLLL("findWithSecUids ", e);
                    return arrayList;
                }
            }
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("select * from ");
                sb2.append("SIMPLE_USER");
                int i = 0;
                if (list != null && !list.isEmpty()) {
                    sb2.append(" where uid in (");
                    while (i < list.size()) {
                        sb2.append("'");
                        sb2.append((String) list.get(i));
                        if (i != list.size() - 1) {
                            sb2.append("',");
                        } else {
                            sb2.append("'");
                        }
                        i++;
                    }
                    sb2.append(")");
                } else if (list2 != null && !list2.isEmpty()) {
                    sb2.append(" where sec_uid in (");
                    while (i < list2.size()) {
                        sb2.append("'");
                        sb2.append((String) list2.get(i));
                        if (i != list2.size() - 1) {
                            sb2.append("',");
                        } else {
                            sb2.append("'");
                        }
                        i++;
                    }
                    sb2.append(")");
                }
                interfaceC1729870v0YLJFF = C20446214sj.LIZLLL().LJFF(sb2.toString());
                if (interfaceC1729870v0YLJFF != null) {
                    arrayList = LIZIZ(interfaceC1729870v0YLJFF);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.sto1.da.imu", "finwuid1orsecuid1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                if (interfaceC1729870v0YLJFF != null) {
                }
            }
            if (interfaceC1729870v0YLJFF != null) {
                ((CursorImpl) interfaceC1729870v0YLJFF).close();
            }
            return arrayList;
        } catch (Throwable th) {
            if (interfaceC1729870v0YLJFF != null) {
                ((CursorImpl) interfaceC1729870v0YLJFF).close();
            }
            throw th;
        }
    }

    @Deprecated(message = "请使用UCIMUserDao.queryBySortWeightAndUids")
    public static List LJIJ(String str, String str2, List list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        ArrayList arrayList = new ArrayList();
        InterfaceC1729870v0Y interfaceC1729870v0YLJFF = null;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("select * from ");
                sb.append("SIMPLE_USER");
                sb.append(" where ");
                sb.append(str);
                sb.append(" and ");
                sb.append(DBIMUserColumn.COLUMN_SORT_WEIGHT.key);
                sb.append(" is not null ");
                sb.append(" and ");
                sb.append(DBIMUserColumn.COLUMN_INITIAL_LETTER.key);
                sb.append(" is not null ");
                if (list != null && !list.isEmpty()) {
                    sb.append(" and uid in (");
                    for (int i = 0; i < list.size(); i++) {
                        sb.append("'");
                        sb.append((String) list.get(i));
                        if (i != list.size() - 1) {
                            sb.append("',");
                        } else {
                            sb.append("'");
                        }
                    }
                    sb.append(")");
                }
                sb.append(" order by ");
                sb.append(DBIMUserColumn.COLUMN_SORT_WEIGHT.key);
                int iIntValue = ((Number) ImQueryAllUsersLimitSettings.LIZ.getValue()).intValue();
                if (iIntValue > 0) {
                    sb.append(" limit ");
                    sb.append(iIntValue);
                }
                interfaceC1729870v0YLJFF = C20446214sj.LIZLLL().LJFF(sb.toString());
                if (interfaceC1729870v0YLJFF != null) {
                    arrayList = LIZIZ(interfaceC1729870v0YLJFF);
                    z = true;
                } else {
                    z = false;
                }
                if (interfaceC1729870v0YLJFF != null) {
                    ((CursorImpl) interfaceC1729870v0YLJFF).close();
                }
                C1848800y6N.LLIIIZ(z, str2, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis);
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.imu", "qbsorweianduid1", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e(e);
                if (interfaceC1729870v0YLJFF != null) {
                    ((CursorImpl) interfaceC1729870v0YLJFF).close();
                }
                C1848800y6N.LLIIIZ(z, str2, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis);
                return arrayList;
            }
        } catch (Throwable th) {
            if (interfaceC1729870v0YLJFF != null) {
                ((CursorImpl) interfaceC1729870v0YLJFF).close();
            }
            C1848800y6N.LLIIIZ(z, str2, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis);
            throw th;
        }
    }

    @Deprecated(message = "uc 不允许使用sql修改数据库. 请使用UCIMUserDao.findWithCondition")
    public static List LJI(int i, String str, String str2, boolean z, int i2, List list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = false;
        ArrayList arrayList = new ArrayList();
        InterfaceC1729870v0Y interfaceC1729870v0YLJFF = null;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("select * from ");
                sb.append("SIMPLE_USER");
                sb.append(" where ");
                sb.append(str2);
                if (list != null && !list.isEmpty()) {
                    sb.append(" and uid not in (");
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        sb.append((String) list.get(i3));
                        if (i3 != list.size() - 1) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    sb.append(")");
                }
                if (z) {
                    sb.append(" and ");
                    DBIMUserColumn dBIMUserColumn = DBIMUserColumn.COLUMN_SORT_WEIGHT;
                    sb.append(dBIMUserColumn.key);
                    sb.append(" is not null ");
                    sb.append(" and ");
                    sb.append(DBIMUserColumn.COLUMN_INITIAL_LETTER.key);
                    sb.append(" is not null ");
                    sb.append(" order by ");
                    sb.append(DBIMUserColumn.COLUMN_FOLLOW_STATUS.key);
                    sb.append(" desc, ");
                    sb.append(dBIMUserColumn.key);
                    sb.append(" asc ");
                }
                if (i > 0) {
                    sb.append(" limit ");
                    sb.append(i);
                }
                if (i2 > 0) {
                    sb.append(" offset ");
                    sb.append(i2);
                }
                interfaceC1729870v0YLJFF = C20446214sj.LIZLLL().LJFF(sb.toString());
                if (interfaceC1729870v0YLJFF != null) {
                    arrayList = LIZIZ(interfaceC1729870v0YLJFF);
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (interfaceC1729870v0YLJFF != null) {
                    ((CursorImpl) interfaceC1729870v0YLJFF).close();
                }
                C1848800y6N.LLIIIZ(z2, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis);
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.imu", "finwcon18", "java/lang/Exception", ProfileManager.VERSION);
                if (interfaceC1729870v0YLJFF != null) {
                    ((CursorImpl) interfaceC1729870v0YLJFF).close();
                }
                C1848800y6N.LLIIIZ(z2, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis);
                return arrayList;
            }
        } catch (Throwable th) {
            if (interfaceC1729870v0YLJFF != null) {
                ((CursorImpl) interfaceC1729870v0YLJFF).close();
            }
            C1848800y6N.LLIIIZ(z2, str, UserRequestParam.Scene.DB, C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis);
            throw th;
        }
    }
}
